//---------------Ejercicio-------------------

//-----1. Manejo de Datos y Null Safety-----

var nombreCliente: String? = "Camilo"
println("Hola ${nombreCliente?.let { it } ?: "Cliente Generico"}")

nombreCliente = null
println("Hola ${nombreCliente?.let { it } ?: "Cliente Genérico"}")

//-----2. Condicionales con when-----

val codigoPago = 1
val porcentajeDescuento: Int = when (codigoPago) {
    1 -> 15
    2 -> 5
    3 -> 0
    else -> {
        println("Codigo Invalido")
        0
    }
}

println("porcentaje de descuento: $porcentajeDescuento %")

//-----3. Bucles-----

var totalCompra = 0.0

for (i in 1..5) {
    val precioProducto = i * 2500.0
    totalCompra += precioProducto
    println("Producto $i escaneado ($precioProducto) | Total: $totalCompra")
}

do {
    if (totalCompra < 0) {
        println("Error: El monto es negativo")
        totalCompra = 0.0
    }
} while (totalCompra < 0)

println("Monto Total: $totalCompra")

//-----4. Funciones, Expresiones y Orden Superior-----


