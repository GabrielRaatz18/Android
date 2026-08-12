open class funcionario(val nome:String, val salario: Double){
    open fun calcularBonus(): Double{
        return salario * 0.10
    }


}
class gerente(nome: String, salario: Double):funcionario(nome, salario){
    override fun calcularBonus(): Double {
        return salario * 0.15
    }
}

fun main(){
    val f1 = funcionario("Fulano", 2000.0)
    val f2 = funcionario("Fulano2", 2000.0)
    val g1 = gerente("Clodoaldo", 3000.0)

    val lista = listOf(f1, f2, g1)


    lista.forEach { funcionario ->println(funcionario.nome + " "+ funcionario.calcularBonus()) }
}