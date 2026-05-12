/*
SUMA DE DOS MATRICES 3X3 EN KOTLIN
Crear un programa que permita al usuario ingresar por teclado los valores de dos matrices de tamaño 3x3 
y porteriormente realiza la suma de ambas matrices, mostrando el resultado en pantalla.

Se crean tres matrices:
    * matriz1 para almacenar la primera matriz
    * matriz2 para almacenar la segunda matriz
    * resultado para guardar la suma
*/
fun limpiarPantalla(){
    ProcessBuilder("cmd", "/c", "cls")
        .inheritIO()
        .start()
        .waitFor()
}

fun main(){
    println("Bienvenido! \n Ingresa los datos de la primera matriz")
    val matriz1 = matriz()
    println("Bienvenido! \n Ingresa los datos de la segunda matriz")
    val matriz2 = matriz()
    val resultado = sumaMatriz(matriz1, matriz2)
    println("Resultado: ")
    imprimirMatriz(resultado)
}

fun matriz(): Array<IntArray>{
    val matriz = Array(3) {IntArray(3)}
    for (i in 0 until 3){
        for (j in 0 until 3){
            println("Ingrese el valor para la posicion [${i + 1}] [${j + 1}]")
            matriz[i][j] = readln().toInt()
        }
    }
    return matriz
}

fun sumaMatriz(matriz1: Array<IntArray>, matriz2: Array<IntArray>): Array<IntArray>{
    val resultado = Array(3) {IntArray(3)}
    for (i in 0 until 3){
        for (j in 0 until 3){
            resultado[i][j] = matriz1[i][j] + matriz2[i][j]
        }
    }
    return resultado
}

fun imprimirMatriz(matriz: Array<IntArray>) {
    for (i in 0 until 3){
        for (j in 0 until 3){
            print(matriz[i][j])
        }
        println("\n")
    }
    return 
}