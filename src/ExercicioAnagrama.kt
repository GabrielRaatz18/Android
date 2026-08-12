fun main(){

    println("Digite palavra um: ")
    var palavra1 = readLine().toString() ?: ""

    println("Digite palavra dois: ")
    var palavra2 = readLine().toString() ?: ""

    val p1limpa = palavra1.replace(" ", "").lowercase()
    val p2limpa = palavra2.replace(" ", "").lowercase()

    var palavra10 = p1limpa.toCharArray().sorted()
    val palavra20 = p2limpa.toCharArray().sorted()

    if (palavra10== palavra20) {
        println("\"$palavra1\" e \"$palavra2\" são anagramas!")
    } else {
        println("\"$palavra1\" e \"$palavra2\" não são anagramas.")
    }
}
