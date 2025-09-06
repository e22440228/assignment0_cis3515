import kotlin.math.sqrt

class EquilateralTriangle(_name: String) : Triangle(_name) {
    var side = 0.0

    fun setDimensions(side: Double) {
        this.side = side
        super.setDimensions(side, side, side)
    }

    override fun printDimensions() {
        println("Equilateral Triangle Side: $side")
    }

    override fun getArea(): Double {
        return (sqrt(3.0) / 4) * side * side
    }
}