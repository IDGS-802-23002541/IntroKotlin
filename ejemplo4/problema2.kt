/*
Problema2: Una batería comienza con \(0\%\) de carga. Un cargador añade 15% cada minuto. Se debe detener el ciclo 
cuando la carga llegue o supere el 100%
*/

fun main(){
    var carga = 0
    var contador = 0
    do{
        println("La carga es de: $carga%")
        carga += 15
        contador++
        println("(minuto $contador)")
    }while(carga < 100)
}