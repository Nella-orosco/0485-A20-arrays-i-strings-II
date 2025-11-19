fun main() {
    print("Número de alumnos: ")
    val n = readln().toInt()
    val alumnos = Array(n) { "" }

    // Convertimos en array lo de arriba 
    for (i in alumnos.indices) {
        print("Nombre del alumno ${i+1}: ")
        alumnos[i] = readln()
    }

    // Nombres que empiezan por la "A"
    val empiezaA = alumnos.count { it.startsWith('A', ignoreCase = true) }
    println("Nombres que empiezan con A: $empiezaA")

    // Nombres que contienen la "s"
    val contieneS = alumnos.count { 's' in it.lowercase() }
    println("Nombres que contienen 's': $contieneS")

    // Encontrar el nom por letra
    print("Introduce una letra a buscar: ")
    val letra = readln().lowercase()[0]

    // Contador para ver cuantas veces aparece la letra introducida
    val veces = alumnos.sumOf { it.lowercase().count { c -> c == letra } }
    println("La letra '$letra' aparece $veces veces")

    // Nombres que contienen la letra
    val nombresConLetra = alumnos.filter { letra in it.lowercase() }
    println("Nombres que contienen '$letra': ${nombresConLetra.joinToString(", ")}")

    // Vector nuevo con esos nombres
    val vectorNuevo = nombresConLetra.toTypedArray()
}