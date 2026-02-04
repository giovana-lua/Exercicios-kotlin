fun main() {
    //correção
   val numeros = listOf(1,2,3,3,4,8,10)
//
//    println(numeros.sum())


    var somaNumeros = 0

    for (numero in numeros) {
        somaNumeros += numero

    }
    println(somaNumeros)


}