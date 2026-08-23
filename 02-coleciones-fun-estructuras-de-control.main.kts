#!/usr/bin/env kotlin

// ==========================================
// 1. ESTRUCTURAS DE REPETICIÓN (BUCLES)
// ==========================================
println("=== 1. BUCLES ===")

// Bucle FOR: Ideal para recorrer rangos, colecciones o arreglos.
println("\n-- Bucle For (Recorriendo un rango del 1 al 3) --")
for (i in 1 .. 3) {
    println("Iteración número: $i")
}

// Bucle WHILE: Evalúa la condición antes de ejecutar el bloque.
println("\n-- Bucle While --")
var contadorWhile = 1
while (contadorWhile <= 2) {
    println("Contador while en: $contadorWhile")
    contadorWhile++
}

// Bucle DO-WHILE: Ejecuta el bloque al menos una vez antes de evaluar la condición.
println("\n-- Bucle Do-While --")
var contadorDo = 1
do {
    println("Contador do-while en: $contadorDo (se ejecuta al menos una vez)")
    contadorDo++
} while (contadorDo <= 1)


// ==========================================
// 2. FUNCIONES
// ==========================================
println("\n=== 2. FUNCIONES ===")

// A) Función Tradicional
println("\n-- A) Función Tradicional --")
val resultadoTradicional = sumarTradicional(5, 3)
println("Resultado de sumarTradicional(5, 3) = $resultadoTradicional")

// B) Función de una sola expresión (Single-Expression Function)
println("\n-- B) Función de una sola expresión --")
val resultadoExpresion = multiplicarExpresion(4, 5)
println("Resultado de multiplicarExpresion(4, 5) = $resultadoExpresion")

// C) Función Lambda
println("\n-- C) Función Lambda --")
// Una lambda es una función anónima que se puede almacenar en una variable.
// Estructura: val nombre: (TipoParam) -> TipoRetorno = { param -> cuerpo }
val restarLambda: (Int, Int) -> Int = { a, b -> a - b }
val resultadoLambda = restarLambda(10, 4)
println("Resultado de la lambda restarLambda(10, 4) = $resultadoLambda")

// D) Función de Orden Superior (Higher-Order Function)
println("\n-- D) Función de Orden Superior --")
// Una función de orden superior es aquella que recibe otra función como parámetro (o retorna una).

// Usando la función pasarCalculo y enviándole la lambda de suma
val resultadoSumaSuperior = calcular(10, 5) { a, b -> a + b }
println("Cálculo con suma (Orden Superior): 10 + 5 = $resultadoSumaSuperior")

// Usando la misma función de orden superior, pero ahora enviándole la lambda de resta
val resultadoRestaSuperior = calcular(10, 5) { a, b -> a - b }
println("Cálculo con resta (Orden Superior): 10 - 5 = $resultadoRestaSuperior")

// Usando la función pasarCalculo y enviándole la lambda de suma
// Se utiliza '::' para pasar la referencia de la función regular
// El operador :: (Function Reference) le indica a Kotlin:
// "No ejecutes esta función aquí; pásame su referencia para que
// la función de orden superior (calcular) pueda invocarla internamente cuando lo necesite".
val resultadoMultiplicacionSuperior = calcular(10, 5, ::multiplicarExpresion)
println("Cálculo con multiplicación (Orden Superior): 10 * 5 = $resultadoMultiplicacionSuperior")

// ==========================================
// DEFINICIÓN DE FUNCIONES FUERA DEL MAIN
// ==========================================

// 1. Función Tradicional: Bloque de código con llaves y tipo de retorno explícito.
fun sumarTradicional(a: Int, b: Int): Int {
    val suma = a + b
    return suma
}

// 2. Función de una sola expresión: Omite llaves y return, infiriendo el tipo automáticamente.
fun multiplicarExpresion(a: Int, b: Int): Int = a * b

// 3. Función de Orden Superior:
// Recibe dos enteros (a, b) y un parámetro de tipo función `operacion` que acepta dos Int y retorna un Int.
fun calcular(a: Int, b: Int, operacion: (Int, Int) -> Int): Int {
    println("Ejecutando operación personalizada dentro de la función de orden superior...")
    return operacion(a, b) // Ejecuta la función lambda que se le pasó por parámetro
}