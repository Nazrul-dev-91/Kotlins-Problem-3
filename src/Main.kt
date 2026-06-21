//Problem_3
class Rectangle(val length: Double, val width: Double) {

    fun area(): Double {
        return length * width
    }

    fun perimeter(): Double {
        return 2 * (length + width)
    }
}

fun main() {


    print("Enter length: ")
    val length = readln().toDouble()

    print("Enter width: ")
    val width = readln().toDouble()

    val myRectangle = Rectangle(length, width)

    println("Area: ${myRectangle.area()}")
    println("Perimeter: ${myRectangle.perimeter()}")
}







