
class Reproductor{
    private var reproduccion: Boolean = false
    private var cancion: String = " "

    fun reproducir(nombre: String){
        cancion = nombre
        reproduccion = true
    }

    fun pausar(){
        reproduccion = false
    }

    fun estado(): String {
        return if (reproduccion) {
            "Reproduciondo $cancion"
        } else {
            "Pausado"
        }
    }
}

fun main(){
    val rep = Reproductor()
    rep.reproducir("Imagine")
    println(rep.estado())
    rep.pausar()
    println(rep.estado())
}