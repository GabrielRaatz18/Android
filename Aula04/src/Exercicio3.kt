data class produtos(val id: Int, val nome: String, val preco: Double){
    companion object{
        const val VALOR_MINIMO = 0.50

        fun criarProdutos(id: Int, nome: String, preco: Double) : produtos?{
            if(preco > VALOR_MINIMO){
                return produtos(id, nome, preco)

            } else{
                return null
            }
        }
    }
}

fun main(){
    val p1 = produtos(1,  "Lapis", 2000.0)
    val p2 = produtos(2,  "Papel", 0.3)

    p1?.let{
        println("Nome: ${p1.nome}")
        println("Preco: ${p1.preco}")
    }

    p2?.let{
        println("Nome: ${p1.nome}")
        println("Preco: ${p1.preco}")
    }
}