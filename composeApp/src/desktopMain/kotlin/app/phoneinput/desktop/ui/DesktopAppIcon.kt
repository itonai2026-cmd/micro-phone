package app.phoneinput.desktop.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.toComposeImageBitmap
import java.awt.image.BufferedImage
import javax.imageio.ImageIO

private object DesktopIconResource

@Composable
fun rememberMicroPhoneIconPainter(): Painter = remember {
    val stream = requireNotNull(DesktopIconResource::class.java.getResourceAsStream("/micro-phone-icon.png")) {
        "Missing desktop icon resource: micro-phone-icon.png"
    }
    val image: BufferedImage = stream.use { ImageIO.read(it) }
    BitmapPainter(image.toComposeImageBitmap())
}
