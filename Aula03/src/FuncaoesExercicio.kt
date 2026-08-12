fun soma(a: Int): Int{
    return a + 10

}
fun par(a : IntArray){
    for(numeros in a){
        if(numeros % 2 == 0){
            println("$numeros eh .par")
        }
    }
}
fun quadrado(a : Int): Int{
    return a * a
}

fun main(){
    val nums = IntArray(5)
    for(i in nums.indices){
        print("Digite o numero: ")
        nums[i] = readln().toIntOrNull()?: 0
    }
    par(nums)

    print("Digite o numero: ")
    val nums2 = readln().toIntOrNull()?: 0
    println("Seu numero mais 10 eh "+(soma(nums2)))
    print("Digite um numero: ")
    val nums3 = readln().toIntOrNull()?: 0
    print("O .quadrado do seu numero eh "+(quadrado(nums3)))


}