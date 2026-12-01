package griyasakha

import kotlin.math.cos
import kotlin.math.tan

/** Proposed envelope for the repo's 6 × 10.3 m grid. Dimensions are in metres. */
object ExteriorConcept {
    const val OVERHANG_M = 0.25
    const val PITCH_DEG = 15.0
    private val pitch = Math.toRadians(PITCH_DEG)
    val slopeAreaFactor = 1.0 / cos(pitch)

    data class Opening(val width: Double, val height: Double, val sill: Double) {
        val area get() = width * height
    }

    /** Centred in their bays. The high window faces qibla, in the meridian room. */
    fun opening(grid: Grid, leftX: Double, y: Double): Opening? = when {
        y == grid.yLines.first() && leftX == grid.xLines.first() -> Opening(0.9, 2.1, 0.0)
        y == grid.yLines.first() && leftX == grid.xLines[1] -> Opening(1.2, 1.0, 1.0)
        y == grid.yLines.last() && leftX == grid.xLines.first() -> Opening(1.2, 0.6, 2.0)
        else -> null
    }

    fun roofZ(x: Double, xMin: Double, xMax: Double, eaveZ: Double): Double =
        eaveZ + minOf(x - xMin, xMax - x) * tan(pitch)

    fun roofArea(grid: Grid): Double =
        (grid.xLines.last() - grid.xLines.first() + 2 * OVERHANG_M) *
            (grid.yLines.last() - grid.yLines.first() + 2 * OVERHANG_M) * slopeAreaFactor
}
