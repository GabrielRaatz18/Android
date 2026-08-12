fun main(){
    println("Digite uma Nota")
    var nota: Double = readLine()?.toDoubleOrNull() ?: 0.0

    println("Digite uma Nota")
    var nota2: Double= readLine()?.toDoubleOrNull() ?: 0.0

    println("Digite uma Nota")
    var nota3: Double = readLine()?.toDoubleOrNull() ?: 0.0

    var media = (nota + nota2 + nota3) / 3
    println("Media: $media")
}