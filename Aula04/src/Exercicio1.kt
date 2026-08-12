data class tarefa(var nome: String, var concluida: Boolean){

}

fun main(){
    val t1 = tarefa("Treinar", false)
    val t2 = tarefa("Trabalhar", false)
    val t3 = tarefa("Estudar", true)
    val t4 = tarefa("EstudarANoite", true)

    val minhaLista = listOf(t1,t2,t3,t4)

    val pendentes = minhaLista.filter{ tarefa -> !tarefa.concluida }
    println(pendentes)
}