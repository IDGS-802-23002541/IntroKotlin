/*
Crear un programa que permita calcular el área de 4 figuras, mostrará un menú para elegir la figura a calcular el área,
pedirá los valores necesarios y mostrará el resultado, a continuacion, mostrará nuevamente el menú. Termina el programa al
escoger la opción 5
*/


fun limpiarPantalla(){
    ProcessBuilder("cmd", "/c", "cls")
        .inheritIO()
        .start()
        .waitFor()
}

fun main(){
    println("Bienvenido! Escoge una opción de las siguientes (Ingresa el número)")
    println(" 1. Cuadrado \n 2. Rectangulo \n 3. Triángulo \n 4. Circulo \n 5. Salir ")
    val opcion = readln().toInt()
    
    when (opcion){
        1 -> areaCuadrado()
        2 -> areaRectangulo()
        3 -> areaTriangulo()
        4 -> areaCirculo()
        else -> limpiarPantalla()
    }
}

fun areaCuadrado(){
    println("Ingresa el lado (L): ")
    val lado = readln().toFloat()
    var area = lado * lado
    println("El área del cuadrado es: $area u^2") 
    main()
}

fun areaRectangulo(){
    println("Ingresa la base: ")
    val base = readln().toFloat()
    println("Ingresa la altura: ")
    val altura = readln().toFloat()
    var area = base * altura
    println("El área del rectangulo es: $area u^2") 
    main()
}

fun areaTriangulo(){
    println("Ingresa la base: ")
    val base = readln().toFloat()
    println("Ingresa la altura: ")
    val altura = readln().toFloat()
    var area = (base * altura) / 2
    println("El área del triangulo es: $area u^2") 
    main()
}

fun areaCirculo(){
    println("Ingresa el radio: ")
    val radio = readln().toFloat()
    var area = 3.1416 * radio
    println("El área del circulo es: $area u^2") 
    main()
}