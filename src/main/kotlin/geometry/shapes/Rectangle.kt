package geometry.shapes

import org.w3c.dom.css.Rect

class Rectangle(val height: Int, val width: Int) {
    val isSquare: Boolean = height == width
}

fun createUnitSquare(): Rectangle {
    return Rectangle(1,1)
}