class Pessoa(val nome: String, val idade: Int) {
    init {
        println(".Pessoa $nome criada com sucesso!")
    }

    constructor(): this(".Pessoa Vazia", 0)

    companion object{
        fun fazAlgo(){
            println("Algo aconteceu com o pessoa")
        }
    }

    fun bomDia(){
        println("Bom dia eu sou $nome")

    }
}

open class Animal(val nome: String) {
   open fun fazSom(){
        println(".Animal fez um som")
    }
}

class Cachorro(nome : String) : Animal(nome){
    override fun fazSom(){
        println("auauauau")
    }
}

fun main(){
    val p1 = Pessoa("Joao", 19)
    println(p1.nome)

    val animal = Animal("Mimosa")
    val dog = Cachorro("Jose")

    dog.fazSom()
}