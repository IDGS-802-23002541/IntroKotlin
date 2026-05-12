/*
Problema1: Un programa solicita al usuario ingresar el diámetro de una tubería.
No se permiten valores negativos o cero. El programa debe pedir el dato repetidamente
hasta que el usuario ingrese un valor válido
*/

fun main(){
    do {
        println("Ingrea el diámetro de una tubería (No se permiten valores negativos ni 0)")
        val diametro = readln().toFloat()
        if (diametro > 0){
            println("Gracias! Bye :D")
        }
    }while (diametro <= 0)
    
}