# Structura proiectului micro-phone

micro-phone folosește un singur modul Kotlin Multiplatform: aplicația Android
captează microfonul telefonului, iar aplicația desktop primește audio prin
rețeaua locală și îl expune ca sursă audio virtuală. Codul este derivat din
[PhoneInput](https://github.com/Dr-At0mic/Phone-Input); detaliile sursei și
licenței sunt în [UPSTREAM.md](UPSTREAM.md), [LICENSE](LICENSE) și
[TRADEMARKS.md](TRADEMARKS.md).

## Directoarele din rădăcină

| Director / fișier | Rol |
|---|---|
| `.github/workflows/` | Automatizări GitHub Actions pentru verificări și pachete de instalare. |
| `assets/` | Iconul micro-phone. `assets/images/` păstrează local capturi de ecran PhoneInput pentru referință și este exclus din Git. |
| `composeApp/` | Modulul principal Kotlin Multiplatform: cod comun, Android și desktop. |
| `gradle/` | Wrapperul și catalogul de versiuni Gradle pentru dependințe și pluginuri. |
| `README.md` | Prezentarea proiectului, instalarea și utilizarea. |
| `USER_GUIDE.md` | Ghidul pentru conectare și folosirea aplicației. |
| `PRIVACY.md` | Explică datele și permisiunile folosite de aplicație. |
| `PROJECT_STRUCTURE.md` | Harta descrisă în acest document. |
| `UPSTREAM.md` | Repository-ul sursă, commitul importat și proveniența codului. |
| `LICENSE`, `TRADEMARKS.md` | Licența GPL-3.0 și condițiile de atribuire/branding ale sursei. |
| `build.gradle.kts`, `settings.gradle.kts`, `gradle.properties` | Configurația buildului Gradle la nivel de proiect. |
| `gradlew`, `gradlew.bat` | Wrapperul pentru pornirea buildului pe Linux/macOS, respectiv Windows. |
| `CONTRIBUTING.md`, `.gitattributes`, `.gitignore` | Reguli de contribuție, tratarea fișierelor și excluderi din Git. |

`prototype/` conține prototipul separat scris înainte să identificăm PhoneInput.
Este păstrat doar local ca referință și este exclus din Git prin `.gitignore`.

## Modulul `composeApp`

| Director | Rol |
|---|---|
| `composeApp/src/commonMain/` | Logică comună: protocol, audio, componente UI și temă partajate. |
| `composeApp/src/androidMain/` | Aplicația Android: ecrane, serviciul de captură audio, conexiunile Wi-Fi/USB/Bluetooth și permisiunile Android. |
| `composeApp/src/androidMain/res/` | Manifest, icon, culori, teme și resurse Android. `drawable-nodpi/` conține iconul micro-phone. |
| `composeApp/src/androidPlay/` | Manifestul variantei destinate Google Play, cu diferențele de permisiuni față de APK-ul GitHub. |
| `composeApp/src/desktopMain/` | Aplicația desktop: interfață, serverul de rețea, microfonul virtual și integrarea cu sistemul de operare. |
| `composeApp/src/jvmSharedMain/` | Cod JVM comun pentru Android și desktop, inclusiv canalul securizat pentru ecran și actualizări. |
| `composeApp/src/commonFonts/` | Fonturile folosite de ambele aplicații și licențele lor. |
| `composeApp/src/commonTest/` | Verificări pentru codul comun: protocol, împerechere și procesare audio. |
| `composeApp/src/desktopTest/` | Verificări pentru serverul desktop, audio, conexiuni și partajarea ecranului. |
| `composeApp/packaging/` | Iconuri și configurații folosite la împachetarea desktop. `msix/` conține resursele pentru viitorul pachet Windows. |
| `composeApp/build.gradle.kts` | Pluginuri, dependențe, identificatori de aplicație și configurarea pachetelor Android/desktop. |

### Codul Android

- `android/stream/` gestionează captarea microfonului, serviciul persistent,
  descoperirea calculatoarelor și transporturile audio.
- `android/ui/` conține ecranele de conectare, microfon, setări, tastatură,
  touchpad și partajare/control de ecran.
- `android/screen/` implementează partajarea ecranului telefonului și
  interacțiunile autorizate de utilizator.
- `android/update/` verifică și instalează actualizări ale aplicației.

### Codul desktop

- `desktop/net/` primește fluxul telefonului prin Wi-Fi, descoperire locală,
  USB și Bluetooth.
- `desktop/audio/` decodifică fluxul și îl trimite către microfonul virtual;
  pe Linux creează o sursă PipeWire/PulseAudio.
- `desktop/ui/` conține fereastra principală, asocierea telefonului și
  interfața de partajare ecran.
- `desktop/input/` rutează tastatură și mouse, inclusiv integrarea Linux.
- `desktop/screen/` și `desktop/share/` gestionează afișarea și partajarea
  ecranelor.
- `desktop/win/` și fișierele WASAPI păstrează integrarea Windows upstream,
  pe care o vom adapta într-o etapă ulterioară.
- `desktop/update/` gestionează instalarea și actualizarea versiunii desktop.

## Fluxul audio pe scurt

1. Telefonul Android captează sunetul cu permisiunea microfonului.
2. `android/stream/` codifică și transmite cadrele prin Wi-Fi.
3. `desktop/net/` primește cadrele și compensează variațiile de rețea.
4. `desktop/audio/` le redă în microfonul virtual Linux, selectabil în aplicații
   precum Discord, Meet sau OBS.
