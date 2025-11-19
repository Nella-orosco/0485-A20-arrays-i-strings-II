fun main() {
    print("Introduce el texto: ")
    val texto = readln()
    print("Introduce la palabra a buscar: ")
    val palabra = readln()

    // Contar cuantas veces aparece la palabra
    var contador = 0
    var index = texto.indexOf(palabra)
    while (index != -1) {
        contador++
        index = texto.indexOf(palabra, index + 1)
    }

    println("La palabra '$palabra' aparece $contador veces")
}