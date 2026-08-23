println("=== 1. LISTAS (List) ===")
// - Ordenadas: Sí (mantienen el orden de inserción).
// - Duplicados: Sí (permiten elementos repetidos).
// - Inmutable por defecto (listOf): No se pueden agregar, quitar o modificar elementos.
val notasInmutables = listOf(6.0, 4.5, 5.5, 6.0)
println("Lista inmutable de notas: $notasInmutables")
println("Primera nota (índice 0): ${notasInmutables[0]}")

// - Mutable (mutableListOf): Permite modificar la colección (añadir, eliminar).
val listaAsistencia = mutableListOf("Ana", "Carlos", "Beatriz")
println("Asistencia inicial: $listaAsistencia")
listaAsistencia.add("Daniel") // Agregamos un elemento
listaAsistencia.remove("Carlos") // Quitamos un elemento
println("Asistencia modificada: $listaAsistencia\n")


println("=== 2. CONJUNTOS (Set) ===")
// - Ordenados: No (no garantizan un orden específico).
// - Duplicados: No (los elementos repetidos se eliminan automáticamente).
// - Inmutable por defecto (setOf):
val codigosInmutables = setOf(101, 102, 103, 101) // El 101 repetido se ignora
println("Set inmutable (sin duplicados): $codigosInmutables")

// - Mutable (mutableSetOf):
val permisosUsuario = mutableSetOf("LEER", "ESCRIBIR")
permisosUsuario.add("EJECUTAR")
permisosUsuario.add("LEER") // Intentar agregar un duplicado no hace nada
println("Permisos finales del usuario: $permisosUsuario\n")


println("=== 3. MAPAS (Map) ===")
// - Estructura Clave-Valor (Key-Value).
// - Ordenados por claves: Sí.
// - Duplicados: Las claves NO se pueden repetir, pero los valores SÍ.
// - Inmutable por defecto (mapOf): Se usa la palabra 'to' para asociar clave y valor.
val stockProductos = mapOf("Manzana" to 50, "Pan" to 20, "Leche" to 15)
println("Stock inicial (Mapa): $stockProductos")
println("Stock de Pan: ${stockProductos["Pan"]}") // Consultar por clave

// - Mutable (mutableMapOf): Permite modificar, agregar o eliminar parejas clave-valor.
val calificacionesCurso = mutableMapOf("Juan" to 5.5, "Sofía" to 6.8)
println("Calificaciones iniciales: $calificacionesCurso")

// Agregar o actualizar un valor usando corchetes
calificacionesCurso["Pedro"] = 4.0 
calificacionesCurso["Juan"] = 6.0 // Actualiza la nota de Juan
println("Calificaciones actualizadas: $calificacionesCurso")

// ==========================================
// 1. REPASO RÁPIDO: TIPOS DE COLECCIONES
// ==========================================
val numeros = listOf(1, 2, 3, 4, 5, 6)
println("Lista original de números: $numeros\n")

// ==========================================
// 2. OPERACIONES COMUNES EN COLECCIONES
// ==========================================
println("=== OPERACIONES FUNCIONALES ===")

// A) FILTRADO DE COLECCIONES (filter)
// Crea una nueva colección con solo los elementos que cumplen la condición (el 'it' representa cada elemento).
val pares = numeros.filter { it % 2 == 0 }
println("1. Filtrar pares (filter): $pares") // [2, 4, 6]

// B) MAPEO DE COLECCIONES (map)
// Transforma cada elemento de la colección, devolviendo otra colección del mismo tamaño.
val duplicados = numeros.map { it * 2 }
val duplicados = numeros.map(fun(n: Int): Int {
    return n * 2
})
println("2. Multiplicar cada elemento por 2 (map): $duplicados") // [2, 4, 6, 8, 10, 12]

// C) REDUCCIÓN DE COLECCIONES (reduce)
// Combina todos los elementos en un solo valor acumulado (acc = acumulador, numero = elemento actual).
val sumaTotal = numeros.reduce { acc, numero -> acc + numero }
println("3. Sumar todos los elementos (reduce): $sumaTotal") // 21

// D) BÚSQUEDA EN COLECCIONES (find)
// Busca y retorna el *primer* elemento que cumpla con la condición (o null si no lo encuentra).
val primerPar = numeros.find { it % 2 == 0 }
println("4. Buscar el primer número par (find): $primerPar") // 2



val numeros = listOf(1, 2, 3, 4, 5, 6)

// ==========================================
// 1. ITERACIÓN SOBRE LISTAS
// ==========================================
println("=== A) Bucle for tradicional ===")
// Recorre cada elemento de la lista de forma clásica
for (n in numeros) {
    println("Número actual (for): $n")
}

println("\n=== B) Función de orden superior forEach en Listas ===")
// Utiliza la función forEach. Como recibe un solo parámetro, podemos usar el implícito 'it'
numeros.forEach { println("Número actual (forEach): $it") }


// ==========================================
// 2. ITERACIÓN SOBRE MAPAS
// ==========================================
println("\n=== C) Iteración sobre Mapas con forEach ===")
// Creamos un mapa inmutable de ejemplo (Clave -> Valor)
val numerosMap = mapOf(
    "uno" to 1,
    "dos" to 2,
    "tres" to 3
)

// Al iterar un mapa con forEach, recibimos una dupla (key, value). 
// Aquí sí se nombran explícitamente entre paréntesis porque son dos parámetros.
numerosMap.forEach { (key, value) -> 
    println("Clave: $key -> Valor: $value") 
}

val numeros = listOf(3, 1, 4, 1, 5, 9, 2, 6)
println("Lista original: $numeros\n")

// ==========================================
// 3. AGRUPACIÓN DE COLECCIONES (groupBy)
// ==========================================
println("=== AGRUPACIÓN ===")
// Agrupa los elementos en un Mapa basándose en una condición (clave true/false)
val grupoPares = numeros.groupBy { it % 2 == 0 }
println("Agrupar por par (true) o impar (false): $grupoPares") 
// Salida esperada: {false=[3, 1, 1, 5, 9], true=[4, 2, 6]}


// ==========================================
// 4. ORDENACIÓN DE COLECCIONES (sortedBy / sortedDescending)
// ==========================================
println("\n=== ORDENACIÓN ===")

// Orden ascendente natural (de menor a mayor)
val ordenAscendente = numeros.sorted()
println("Orden ascendente (sorted): $ordenAscendente")

// Orden descendente (de mayor a menor)
val ordenDescendente = numeros.sortedDescending()
println("Orden descendente (sortedDescending): $ordenDescendente")

// Ordenar basándose en una regla personalizada (por ejemplo, el resto al dividir por 3)
val ordenPersonalizado = numeros.sortedBy { it % 3 }
println("Ordenado por el residuo de dividir entre 3 (sortedBy): $ordenPersonalizado")
