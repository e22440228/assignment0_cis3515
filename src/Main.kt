fun main() {
    val shapes = listOf<Shape>(
        Square("Suqare"),
        Triangle("Triangle"),
        Circle("Circle"),
        EquilateralTriangle("EquilateralTriangle")
    )

    for (shape in shapes){
        when(shape){
            is Square -> {
                print("Enter length for Square:")
                val length = readLine()?.toDoubleOrNull() ?:0.0
                print("Enter height for Square:")
                val height = readLine()?.toDoubleOrNull() ?:0.0
                shape.setDimensions(length,height)
            }
            is Circle -> {
                print("Enter radius for Circle: ")
                val radius = readLine()?.toDoubleOrNull() ?: 0.0
                shape.setDimensions(radius)
            }

            is Triangle -> {
                if (shape is EquilateralTriangle) {
                    print("Enter side for Equilateral Triangle: ")
                    val side = readLine()?.toDoubleOrNull() ?: 0.0
                    shape.setDimensions(side)
                } else {
                    print("Enter side A for Triangle: ")
                    val a = readLine()?.toDoubleOrNull() ?: 0.0
                    print("Enter side B for Triangle: ")
                    val b = readLine()?.toDoubleOrNull() ?: 0.0
                    print("Enter side C for Triangle: ")
                    val c = readLine()?.toDoubleOrNull() ?: 0.0
                    shape.setDimensions(a, b, c)
                }
            }
        }
    }
    println("All Shapes:\n")
    for (shape in shapes) {
        println("Shape: ${shape.name}")
        shape.printDimensions()
        println("Area: ${"%.2f".format(shape.getArea())}\n")
    }

}