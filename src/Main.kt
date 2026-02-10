//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val nombres = arrayOf("Ana", "Luis", "Carlos")
    val numeros = arrayOf(10,20,30)
    ejercicioUno(4)
    ejercicioDos(7)
    ejercicioTres("rojo")
    ejercicioCuatro("admin")
    ejercicioCinco()
    ejercicioSeis()
    ejercicioSiete(nombres)
    ejercicioOcho(numeros)
}

fun ejercicioUno(numero: Int){
    when(numero){
        1 -> println("Lunes")
        2 -> println("Martes")
        3 -> println("Miércoles")
        else -> println("Día inválido")
    }
}

fun ejercicioDos(calificacion: Int){
    when(calificacion){
        10 -> println("Excelente")
        9 -> println("Muy bien")
        8 -> println("Bien")
        else -> println("Reprobado")
    }
}

fun ejercicioTres(color:String){
    when(color){
        "rojo" -> println("Alto")
        "amarillo" -> println("Precaución")
        "verde" -> println("Avanza")
        else -> println("Color inválido")
    }
}

fun ejercicioCuatro(tipoUsuario:String){
    when(tipoUsuario){
        "admin" -> println("Acceso total")
        "user" -> println("Acceso limitado")
        "invitado" -> println("Solo lectura")
        else -> println("Rol desconocido")
    }
}

fun ejercicioCinco(){
    for (i in 1..5){
        println(i)
    }
}

fun ejercicioSeis(){
    for (i in 1..3){
        println("Hola Kotlin")
    }
}

fun ejercicioSiete(nombres:Array<String>){
    for (i in nombres.indices){
        println("${nombres[i]}")
    }
}

fun ejercicioOcho(arreglo:Array<Int>){
    for (i in 0 until arreglo.size){
        println("Índice $i")
    }
}