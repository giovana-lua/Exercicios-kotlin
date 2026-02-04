fun main() {
    //Correção
    val numeros = listOf( 5, 4, 8, 24)

    var maiorNumero = numeros [0]

    for (numero in numeros) {
        // quando o numero for maior que o maiorNumero, ele atribui o maiorNumero ao numero
        if ( numero > maiorNumero) {
            maiorNumero = numero
        }
    }



    // maiorNumero = numeros.max()

    println(maiorNumero)
}