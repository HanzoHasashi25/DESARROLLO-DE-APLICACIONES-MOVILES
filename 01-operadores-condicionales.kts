// int numero = edad >= 18 ? 1 : 0; // Operador ternario en Java
// ==========================================
// 1. Variables y Operadores Aritméticos
// ==========================================
val numeroEntero: Int = 10
val numeroDecimal: Double = 4.5

val suma = numeroEntero + numeroDecimal
val resta = numeroEntero - numeroDecimal
val multiplicacion = numeroEntero * numeroDecimal
val division = numeroEntero / numeroDecimal

println("--- Operaciones Aritméticas ---")
println("La suma es: $suma")
println("La resta es: $resta")
println("La multiplicación es: $multiplicacion")
println("La división es: $division")
println()

// ==========================================
// 2. Seguridad ante Nulos (Null Safety)
// ==========================================
var textoNullable: String? = "Desarrollo Móvil"

println("--- Null Safety ---")
println("Longitud del texto inicial: ${textoNullable?.length}")

textoNullable = null

println("Longitud después de asignar null: ${textoNullable?.length}")

/*
 * Pregunta de reflexión (Null Safety):
 * En Java, para evitar un NullPointerException (NPE) al intentar acceder a una propiedad
 * o método de un objeto potencialmente nulo, se debe realizar una verificación explícita
 * mediante una estructura condicional tradicional, por ejemplo:
 *
 * if (textoNulcable != null) {
 *     System.out.println(textoNulcable.length());
 * } else {
 *     System.out.println("null");
 * }
 * Kotlin simplifica esto a nivel sintáctico gracias al sistema de tipos y al operador ?..
 */
println()

val codigoPago = 3
val porcentajeDescuento: Int = when (codigoPago) {
    3 -> {
        12
    }
    else -> {
        20
    }
}

println("porcentajeDescuento: $porcentajeDescuento")

// ==========================================
// 3. Lógica Condicional con when (Solicitado por la Guía)
// ==========================================
println("Ingresa un número del 1 al 7 para el día de la semana:")
val diaSemanaString = readln()

// Conversión segura por si ingresan texto vacío o letras
val diaSemana: Int = diaSemanaString.toIntOrNull() ?: 0

println("--- Estructura Condicional when ---")
when (diaSemana) {
    1 -> println("El día es: Lunes")
    2 -> println("El día es: Martes")
    3 -> println("El día es: Miércoles")
    4 -> println("El día es: Jueves")
    5 -> println("El día es: Viernes")
    6 -> println("El día es: Sábado")
    7 -> {
        println("El día es: Domingo")
    }
    else -> println("Número de día inválido. Debe ser un valor entre 1 y 7.")
}
println()

// ==========================================
// 4. Ejemplo adicional con if, else if, else y Operador Ternario
// ==========================================
println("--- Ejemplo Adicional: if, else if, else & Ternario ---")

// Ejemplo de "Operador Ternario" en Kotlin (el if actúa como expresión y devuelve un valor)
val edadPrueba = 18
val mensajeAcceso = if (edadPrueba >= 18) "Acceso permitido" else "Acceso denegado"
println("Resultado ternario: $mensajeAcceso")

// Ejemplo de if, else if, else tradicional
val nota = 85
if (nota >= 90) {
    println("Calificación: Sobresaliente")
} else if (nota >= 70) {
    println("Calificación: Aprobado")
} else {
    println("Calificación: Reprobado")
}