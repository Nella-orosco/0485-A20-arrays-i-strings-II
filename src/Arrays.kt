import kotlin.random.Random

fun main() {
    // Generar 1000 frecuencias aleatorias entre 60 y 200
    val frecuencias = IntArray(1000) { Random.nextInt(60, 201) }

    var minFreq: Int
    var maxFreq: Int

    //Es un bucle hasta que el usuario digite bien todo
    do {
        print("Introduce la frecuencia mínima (60-200): ")
        minFreq = readln().toInt()
        print("Introduce la frecuencia máxima (60-200): ")
        maxFreq = readln().toInt()
    } while (minFreq < 60 || minFreq > 200 || maxFreq < 60 || maxFreq > 200 || minFreq > maxFreq)

    // Contadores
    var dentro = 0
    var abajo = 0
    var arriba = 0

    for (f in frecuencias) {
        when {
            f < minFreq -> abajo++
            f > maxFreq -> arriba++
            else -> dentro++
        }
    }

    println("Dentro del rango: $dentro (${dentro * 100 / frecuencias.size}%)")
    println("Por debajo: $abajo (${abajo * 100 / frecuencias.size}%)")
    println("Por encima: $arriba (${arriba * 100 / frecuencias.size}%)")
}