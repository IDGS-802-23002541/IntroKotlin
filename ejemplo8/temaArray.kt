/*
---Tipo---  ---Arreglo---
Int         IntArray
Double      DoubleArray
Float       FloatArray
Boolean     BoobleanArray
*/

fun main(){
    // numero
    val numeros = arrayOf(1, 2, 3, 4, 5)
    println(numeros[0])
    // cadenas
    val nombre = arrayOf("Ana", "Luis", "Carlos")
    println(nombre[1])

    // recorrer arreglos
    val frutas = arrayOf("Manzana", "Pera", "Uva")
    for (fruta in frutas){
        println(fruta)
    }

    // arreglo vacio
    val numero = Array(5) {0}

    // matriz
    val matriz = arrayOf(arrayOf(1,2), arrayOf(3,4))
    println(matriz[1][0])
}