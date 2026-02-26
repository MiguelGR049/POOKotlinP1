
class Semaforo{
    private var color: String = " "

    fun cambiarRojo() {
        color = "Rojo"
    }
    fun cambiarAmarillo() {
        color = "Amarillo"
    }
    fun cambiarVerde() {
        color = "Verde"
    }

    fun mostrarColor(): String {
        return color
    }
}

fun main(){
    val semaforo = Semaforo()
    semaforo.cambiarVerde()
    println(semaforo.mostrarColor())
}