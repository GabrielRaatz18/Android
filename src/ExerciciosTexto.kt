fun main(){

    println("Digite um texto:")
    var texto = readLine().toString()

    val quantidade = texto.length
    println("Tamanha da string: $quantidade")

    var texto2 = texto.replace(" ", "-")
    println("Texto com hifen : $texto2")

    val textoLimpo = texto.replace(" ", "").lowercase()

    if (textoLimpo.isEmpty()) {
        println("Texto vazio.")
    } else if (textoLimpo == textoLimpo.reversed()) {
        println("\"$texto\" é um palíndromo!")
    } else {
        println("\"$texto\" não é um palíndromo.")
    }

    println("Digite um ponto inicial:")
    val inicio = readLine()?.toIntOrNull() ?: 0
    if(inicio< 0 || inicio > quantidade){
        println("Indice inicial precisa estar entre 0 e $quantidade")
        return
    }

    println("Digite um ponto final:")
    val final = readLine()?.toIntOrNull() ?: 1
    if(final<0  || final > quantidade){
        println("Indice final precisa estar entre 0 e $quantidade")
        return
    }
    if(final< inicio){
        println("Indice final nao pode ser menor que o indice inicial")
        return
    }

    var extraida: String? = texto.substring(inicio, final)
    println("Parte extraida: $extraida")


}