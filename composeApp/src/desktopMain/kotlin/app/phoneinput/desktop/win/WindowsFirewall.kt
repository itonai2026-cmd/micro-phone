package app.phoneinput.desktop.win

import java.io.File
import java.util.concurrent.TimeUnit

/** Adds only the local-network ports micro-phone needs; Windows asks for admin approval via UAC. */
object WindowsFirewall {
    enum class Result { Checking, AlreadyAllowed, Allowed, PermissionDenied, Failed }

    private val ruleNames = listOf("micro-phone UDP 5823", "micro-phone UDP 5824", "micro-phone TCP 5826")

    fun ensureRules(): Result {
        val names = ruleNames.joinToString(",") { "'${it.replace("'", "''")}'" }
        val checkScript = "\$names = @($names); \$missing = @(); foreach (\$name in \$names) { if (-not (Get-NetFirewallRule -DisplayName \$name -ErrorAction SilentlyContinue)) { \$missing += \$name } }; if (\$missing.Count -eq 0) { exit 0 } else { exit 2 }"
        val check = runCatching {
            ProcessBuilder("powershell.exe", "-NoProfile", "-NonInteractive", "-Command", checkScript)
                .redirectErrorStream(true).start().also { it.waitFor(10, TimeUnit.SECONDS) }
        }.getOrNull()
        if (check?.isAlive == true) {
            check.destroyForcibly()
            return Result.Failed
        }
        if (check?.exitValue() == 0) return Result.AlreadyAllowed

        val script = File.createTempFile("micro-phone-firewall-", ".ps1")
        return try {
            script.writeText(
                """
                ${'$'}ErrorActionPreference = 'Stop'
                ${'$'}rules = @(
                    @{ Name = 'micro-phone UDP 5823'; Protocol = 'UDP'; Port = '5823' },
                    @{ Name = 'micro-phone UDP 5824'; Protocol = 'UDP'; Port = '5824' },
                    @{ Name = 'micro-phone TCP 5826'; Protocol = 'TCP'; Port = '5826' }
                )
                foreach (${ '$' }rule in ${ '$' }rules) {
                    if (-not (Get-NetFirewallRule -DisplayName ${ '$' }rule.Name -ErrorAction SilentlyContinue)) {
                        New-NetFirewallRule -DisplayName ${ '$' }rule.Name -Group 'micro-phone' -Direction Inbound -Action Allow -Protocol ${ '$' }rule.Protocol -LocalPort ${ '$' }rule.Port -Profile Any -RemoteAddress LocalSubnet | Out-Null
                    }
                }
                """.trimIndent(),
            )
            val quotedPath = script.absolutePath.replace("'", "''")
            val elevate = "try { \$p = Start-Process -FilePath 'powershell.exe' -ArgumentList ('-NoProfile -ExecutionPolicy Bypass -File \"$quotedPath\"') -Verb RunAs -Wait -PassThru; exit \$p.ExitCode } catch { exit 1223 }"
            val process = ProcessBuilder("powershell.exe", "-NoProfile", "-NonInteractive", "-Command", elevate)
                .redirectErrorStream(true).start()
            if (!process.waitFor(90, TimeUnit.SECONDS)) {
                process.destroyForcibly()
                Result.Failed
            } else when (process.exitValue()) {
                0 -> Result.Allowed
                1223 -> Result.PermissionDenied
                else -> Result.Failed
            }
        } catch (_: Exception) {
            Result.Failed
        } finally {
            script.delete()
        }
    }
}
