
class Termometro{
    private var temperatura: Double = 0.0

    fun subir(suba: Double) {
        temperatura = temperatura + suba
    }

    fun bajar(baja: Double) {
        temperatura = temperatura - baja
    }

    fun mostrarTemperatura(): String {
        return temperatura.toString()
    }
}

fun main(){
    var t = Termometro()
    t.subir(5.0)
    t.bajar(2.0)
    println(t.mostrarTemperatura())
}