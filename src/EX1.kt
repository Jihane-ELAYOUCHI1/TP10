fun main() {
    val monThread = Thread {
        for (i in 1..10) {
            println("Nombre : $i")
            Thread.sleep(1000)
        }
    }
    monThread.start()
    monThread.join()
    println("Fin du programme")
}

