/*
Problema3: Un controlador PLC bloquea el acceso tras 3 intentos fallidos de ingresar una clave de seguridad
*/

fun main(){
    var clave = "123"
    var intentos = 0
    do{
        println("Bienvenido, ingresa tus credenciales :D")
        val contra = readln()
        if (contra != clave){
            intentos += 1
            println(intentos)
        }else{
            println("Bienvenido :D")
        }
        

        if (intentos == 3){
            println("Demasiados intentos, adiós :c")
        }
    }while(intentos >= 3 && contra != clave)
}