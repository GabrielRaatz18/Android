fun Executa(a:Int, b:Int, operacao: (Int, Int) -> Int) :Int{
   return  operacao(a,b)
}

fun main(){
    Executa(2,3){ x,y -> x + y }
}