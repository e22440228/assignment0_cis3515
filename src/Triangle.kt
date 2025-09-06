import kotlin.math.sqrt

open class Triangle(_name: String):Shape(_name) {
    var sideA = 0.0
    var sideB = 0.0
    var sideC = 0.0
    fun setDimensions(sideA: Double, sideB: Double,sideC: Double){
        this.sideA = sideA
        this.sideB = sideB
        this.sideC = sideC
    }

    override fun printDimensions() {
        println("Sides : ${sideA},${sideB},${sideC}")
    }

    override fun getArea() : Double{
        val s = (sideA + sideB + sideC)/2
        return sqrt(s * (s-sideA) * (s-sideB) * (s-sideC))
    }
}