
class Lampara{
    private var encendida: Boolean = false

    fun encender() {
        encendida = true
    }

    fun apagar() {
        encendida = false
    }

    fun estado(): String {
        return if (encendida) {
            "La lámpara está encendida"
        } else {
            "La lámpara está apagada"
        }
    }
}

fun main(){
    val lampara = Lampara()
    println(lampara.estado())
    lampara.encender()
    println(lampara.estado())
}
