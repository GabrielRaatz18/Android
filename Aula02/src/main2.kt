fun main(){
    println("Ano de nascimento:")
    val ano = readLine()?.toIntOrNull() ?: 0
    val idade = 2026 - ano
    println("idade: $idade")
}