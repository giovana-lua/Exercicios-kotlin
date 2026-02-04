fun main() {
    val numeros = -8

    val result = if (numeros < 0){
        "negativo!"

    }else if (numeros  > 0)
        "positivo!"
    else
        "zero!"

    println("O número $numeros é $result")
}

