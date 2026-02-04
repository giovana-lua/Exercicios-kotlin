fun main() {
   val idade = -110

    val categoria = when (idade) {
        in 1..11 -> "Criança"
        in 12..17 -> "Adolescente"
        in 18..59 -> "Adulto"

        else -> if (idade >= 60) "idoso" else "Erro: A idade não corresponde, digite um numero valido!"
    }
println("$idade anos, $categoria!")




}