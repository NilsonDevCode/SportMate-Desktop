package com.sportmate.desktop.ui.mfa

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter

private const val QR_RESOLUTION = 256
private val qrSize = 216.dp

@Composable
internal fun MfaQrCode(uri: String) {
    val matrix = remember(uri) { QRCodeWriter().encode(uri, BarcodeFormat.QR_CODE, QR_RESOLUTION, QR_RESOLUTION) }
    Canvas(Modifier.size(qrSize)) {
        drawRect(Color.White)
        val unit = size.width / matrix.width
        for (y in 0 until matrix.height) {
            for (x in 0 until matrix.width) {
                if (matrix[x, y]) drawRect(Color.Black, Offset(x * unit, y * unit), Size(unit, unit))
            }
        }
    }
}
