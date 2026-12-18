package dev.wortzeit.demo

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.withTransform

private val porcelain = Color(0xFFFFF6DD)
private val gold = Color(0xFFFFC14B)
private val apricot = Color(0xFFFF9143)
private val coral = Color(0xFFFA6C55)
private val ink = Color(0xFF21245A)
private val shadow = Color(0x55201F67)

@Composable
fun Illustration(cafe: Boolean, modifier: Modifier) {
    Canvas(modifier) {
        val unit = minOf(size.width / 144f, size.height / 156f)
        withTransform({
            translate((size.width - 144f * unit) / 2f, (size.height - 156f * unit) / 2f)
            scale(unit, unit, Offset.Zero)
        }) {
            if (cafe) coffee() else street()
        }
    }
}

private fun DrawScope.ellipse(color: Color, x: Float, y: Float, rx: Float, ry: Float) =
    drawOval(color, Offset(x - rx, y - ry), Size(rx * 2, ry * 2))

private fun DrawScope.tile(color: Color, x: Float, y: Float, w: Float, h: Float, r: Float = 0f) =
    drawRoundRect(color, Offset(x, y), Size(w, h), CornerRadius(r, r))

private fun DrawScope.shape(color: Color, path: Path.() -> Unit) =
    drawPath(Path().apply(path), color)

private fun DrawScope.line(color: Color, width: Float, path: Path.() -> Unit) =
    drawPath(Path().apply(path), color, style = Stroke(width, cap = StrokeCap.Round))

private fun DrawScope.spark(x: Float, y: Float, radius: Float, color: Color = porcelain) {
    shape(color) {
        moveTo(x, y - radius)
        quadraticTo(x, y, x + radius * .75f, y)
        quadraticTo(x, y, x, y + radius)
        quadraticTo(x, y, x - radius * .75f, y)
        quadraticTo(x, y, x, y - radius)
    }
}

private fun DrawScope.bean(x: Float, y: Float, angle: Float) {
    rotate(angle, Offset(x, y)) {
        ellipse(shadow, x, y + 2f, 9f, 6f)
        ellipse(Color(0xFF552C31), x, y, 9f, 6f)
        ellipse(Color(0xFF9C4B2D), x - .5f, y - 1f, 8.5f, 5f)
        line(Color(0xFFFFBF76), 1.3f) {
            moveTo(x - 7f, y - 1f)
            cubicTo(x, y + 3f, x, y - 4f, x + 7f, y)
        }
    }
}

private fun DrawScope.coffee() {
    spark(18f, 35f, 8f, gold)
    spark(121f, 41f, 5f)
    spark(106f, 18f, 8f, gold)
    drawCircle(porcelain, 1.7f, Offset(30f, 18f))
    drawCircle(gold, 1.7f, Offset(132f, 99f))
    drawCircle(porcelain, 1.3f, Offset(9f, 86f))
    line(Color(0xBBFFF6DD), 3f) {
        moveTo(46f, 40f)
        cubicTo(36f, 30f, 54f, 28f, 47f, 20f)
        moveTo(81f, 37f)
        cubicTo(72f, 28f, 91f, 25f, 83f, 16f)
    }
    line(porcelain, 3.8f) {
        moveTo(64f, 34f)
        cubicTo(52f, 23f, 73f, 20f, 64f, 8f)
    }

    // The porcelain lip catches light above the saucer's shaded underside.
    ellipse(shadow, 72f, 128f, 63f, 15f)
    ellipse(Color(0xFFFFA466), 70f, 119f, 62f, 19f)
    ellipse(porcelain, 70f, 115f, 63f, 19f)
    ellipse(Color(0xFFFFD6A0), 70f, 114f, 54f, 14f)
    ellipse(porcelain, 70f, 116f, 51f, 12f)
    ellipse(Color(0xFFE59352), 71f, 115f, 37f, 8f)
    rotate(-5f, Offset(66f, 87f)) {
        val handle = Path().apply {
            moveTo(104f, 72f)
            cubicTo(143f, 51f, 139f, 101f, 92f, 100f)
        }
        drawPath(handle, apricot, style = Stroke(12f))
        drawPath(handle, porcelain, style = Stroke(7f))
        val body = Path().apply {
            moveTo(20f, 60f)
            cubicTo(20f, 96f, 33f, 116f, 65f, 116f)
            cubicTo(97f, 116f, 110f, 96f, 110f, 60f)
            close()
        }
        drawPath(body, gold)
        clipPath(body) {
            shape(apricot) {
                moveTo(91f, 69f)
                cubicTo(92f, 91f, 77f, 112f, 40f, 111f)
                lineTo(40f, 120f)
                lineTo(112f, 120f)
                lineTo(112f, 64f)
            }
            ellipse(Color(0xFFFFDA91), 65f, 62f, 47f, 19f)
            ellipse(porcelain, 65f, 59f, 47f, 18f)
            line(Color(0xFFFFE9A3), 4f) {
                moveTo(31f, 81f)
                quadraticTo(33f, 92f, 39f, 97f)
            }
        }
        ellipse(porcelain, 65f, 60f, 45f, 16f)
        ellipse(Color(0xFF652D24), 65f, 60f, 40f, 12.5f)
        ellipse(Color(0xFFBC632F), 65f, 61.5f, 38f, 10.8f)
        ellipse(Color(0xFF8F4228), 65f, 62f, 33f, 9f)
        shape(porcelain) {
            moveTo(65f, 69f)
            cubicTo(31f, 59f, 56f, 52f, 65f, 59f)
            cubicTo(74f, 52f, 99f, 59f, 65f, 69f)
        }
        line(Color(0xFFFFD193), 1.5f) {
            moveTo(43f, 57f)
            quadraticTo(31f, 63f, 54f, 67f)
            moveTo(87f, 57f)
            quadraticTo(99f, 63f, 76f, 67f)
        }
    }
    bean(112f, 123f, -32f)
    bean(127f, 132f, 27f)
    bean(33f, 139f, 21f)
}

private fun DrawScope.window(x: Float, y: Float) {
    tile(porcelain, x, y, 10f, 15f, 1f)
    tile(ink, x + 1.5f, y + 1.5f, 7f, 12f)
    tile(Color(0xFF6677BB), x + 2f, y + 2f, 5f, 4f)
    tile(porcelain, x + 1f, y + 6f, 8f, 1f)
    tile(porcelain, x - 1f, y + 14f, 12f, 2f)
}

private fun DrawScope.street() {
    drawCircle(gold, 14f, Offset(32f, 32f))
    tile(porcelain, 10f, 37f, 30f, 5f, 3f)
    drawCircle(porcelain, 6f, Offset(22f, 36f))
    drawCircle(porcelain, 4f, Offset(30f, 38f))
    spark(106f, 20f, 7f)
    spark(130f, 43f, 6f, gold)
    spark(53f, 15f, 4f)
    ellipse(shadow, 72f, 133f, 68f, 9f)
    tile(Color(0xFFEBAD77), 6f, 124f, 132f, 8f, 4f)
    tile(porcelain, 5f, 123f, 134f, 5f, 2.5f)

    // A sunny corner bakery with a striped awning.
    tile(gold, 13f, 67f, 41f, 57f)
    tile(apricot, 41f, 67f, 13f, 57f)
    shape(Color(0xFF852F53)) {
        moveTo(9f, 68f)
        lineTo(20f, 51f)
        lineTo(53f, 51f)
        lineTo(53f, 68f)
    }
    tile(porcelain, 10f, 66f, 43f, 3f)
    window(18f, 74f)
    window(33f, 74f)
    tile(ink, 17f, 99f, 26f, 25f)
    tile(porcelain, 29f, 99f, 2f, 25f)
    repeat(7) { i -> tile(if (i % 2 == 0) coral else porcelain, 12f + i * 5f, 94f, 5f, 10f, 2f) }

    // The mint house is set back behind the central gable.
    val mint = Color(0xFF78DCC9)
    tile(mint, 86f, 60f, 40f, 64f)
    tile(Color(0xFF299B94), 86f, 60f, 9f, 64f)
    tile(coral, 110f, 35f, 7f, 18f)
    tile(porcelain, 109f, 34f, 9f, 3f)
    shape(ink) {
        moveTo(85f, 42f)
        lineTo(117f, 42f)
        lineTo(130f, 61f)
        lineTo(85f, 61f)
    }
    tile(porcelain, 85f, 59f, 45f, 3f)
    window(96f, 68f)
    window(111f, 68f)
    window(96f, 90f)
    window(111f, 90f)
    tile(ink, 96f, 111f, 10f, 13f)

    tile(coral, 79f, 26f, 7f, 25f)
    tile(porcelain, 78f, 25f, 9f, 3f)
    shape(coral) {
        moveTo(46f, 124f)
        lineTo(46f, 51f)
        lineTo(68f, 25f)
        lineTo(90f, 51f)
        lineTo(90f, 124f)
    }
    line(porcelain, 4f) {
        moveTo(42f, 54f)
        lineTo(68f, 23f)
        lineTo(94f, 54f)
    }
    drawCircle(porcelain, 7f, Offset(68f, 46f))
    drawCircle(ink, 4.5f, Offset(68f, 46f))
    tile(porcelain, 44f, 56f, 48f, 3f)
    for (x in listOf(53f, 73f)) {
        window(x, 64f)
        window(x, 85f)
    }
    tile(ink, 61f, 105f, 14f, 19f, 7f)
    tile(ink, 61f, 114f, 14f, 10f)
    drawCircle(gold, 1.3f, Offset(71f, 116f))
    tile(porcelain, 58f, 122f, 20f, 3f)

    // One foreground tree breaks the roofline's symmetry.
    val foliage = Color(0xFF087F77)
    ellipse(shadow, 118f, 126f, 15f, 2f)
    ellipse(foliage, 121f, 93f, 16f, 21f)
    ellipse(Color(0xFF31BF90), 117f, 89f, 12f, 17f)
    ellipse(Color(0xFF95E5AB), 113f, 85f, 4f, 7f)
    line(ink, 3f) {
        moveTo(121f, 125f)
        lineTo(121f, 91f)
        moveTo(121f, 104f)
        lineTo(114f, 97f)
        moveTo(121f, 100f)
        lineTo(128f, 94f)
    }
}
