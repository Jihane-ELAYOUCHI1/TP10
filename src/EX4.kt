fun additionner(a: Int, b: Int, callback: (Int) -> Unit) {
    val resultat = a + b
    callback(resultat)
}

fun main() {
    additionner(5, 10) { resultat ->
        println("Le résultat de l'addition est : $resultat")
    }
}
