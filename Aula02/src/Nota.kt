fun main(){
    println("Digite sua nota:")
    val nota:Int = readLine()?.toInt() ?: 0

    when (nota) {
        in 9..10 -> println("Nota: A ")
        in 7..8 -> println("Nota: B")
        in 5..6-> println("Nota: C")
        in 3..4 -> println("Nota: D")
        in 0..2 -> println("Nota: Desiste")
    }

}