class AlphabetRunnable : Runnable {
    override fun run() {
        for (c in 'A'..'Z') {
            println("Lettre : $c")
            Thread.sleep(500)
        }
    }
}
fun main() {
    val alphabetRunnable = AlphabetRunnable()
    val thread = Thread(alphabetRunnable)
    thread.start()
    thread.join()
    println("Fin de l'affichage des lettres")
}
