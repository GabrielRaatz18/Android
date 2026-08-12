fun soma(a: Int, b: Int): Int {
    return a+b
}
fun bemvindo(nome: String){
    println("Bem vindo $nome")
}
fun sub(a: Int, b: Int) = a - b

fun main(){
    println(soma(2,3))
    bemvindo(".soma")
    println(sub(2,3))
}