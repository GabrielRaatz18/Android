data class Produto(val nome: String, val preco: Double)

fun dobro(a: IntArray) {
    a.map { it * 2 }.forEach { print("$it ") }
}

fun processarProdutos(lista: List<Produto>) {
    val nomes = lista.filter { it.preco > 50.0 }.map { it.nome }

    println(nomes)
}

fun executarVariasVezes(quantidade: Int, acao: () -> Unit) {
    for (i in 1..quantidade) {
        acao()
    }
}

fun main() {

    val numeros = intArrayOf(10, 25, 40, 5, 80)
    dobro(numeros)

    val produtos = listOf(
        Produto("Celular", 800.0),
        Produto("Cadeira", 45.0),
        Produto("Fone", 120.0),
        Produto("Caneta", 2.5),
        Produto("Monitor", 350.0)
    )

    processarProdutos(produtos)

    executarVariasVezes(3) {
        println("Executando ação 1")
    }

    executarVariasVezes(5) {
        println("Executando ação 2")
    }
    }
