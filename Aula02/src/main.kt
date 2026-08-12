fun main(){
    println("oi")
    val nome = "Jao"
    var sobrenome : String? = null

    println("nome: $nome, sobrenome: $sobrenome")
    val ano = "2000"
    val anoInt = ano.toIntOrNull() ?: 22
    val idade = 2026 - anoInt
    println("idade: $idade")


}