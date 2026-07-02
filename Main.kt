class Produto(
    var nome: String,
    private var preco: Double,
    var quantidadeEstoque: Int
) {

    fun getPreco(): Double {
        return preco
    }

    fun setPreco(valor: Double) {
        if (valor >= 0) {
            preco = valor
        } else {
            println("Erro: preço não pode ser negativo.")
        }
    }
}

fun main() {


    println("EXERCÍCIO 1")

    val numero = 8

    if (numero % 2 == 0) {
        println("$numero é par")
    } else {
        println("$numero é ímpar")
    }

    println()


    println("EXERCÍCIO 2")

    val numeros = listOf(10, 5, 25, 18, 12)

    var maior = numeros[0]

    for (n in numeros) {
        if (n > maior) {
            maior = n
        }
    }

    println("Maior valor: $maior")

    println()


    println("EXERCÍCIO 3")

    val lista = listOf(5, 12, 8, 20, 15, 3)

    var soma = 0

    for (n in lista) {
        if (n > 10) {
            soma += n
        }
    }

    println("Soma dos números maiores que 10: $soma")

    println()



    println("EXERCÍCIO 4")

    val precos = listOf(10.0, 15.0, 30.0)

    var total = 0.0

    for (preco in precos) {
        total += preco
    }

    if (total > 50) {
        total = total * 0.90
        println("Desconto de 10% aplicado.")
    }

    println("Total da compra: R$ $total")

    println()



    println("EXERCÍCIO 5")

    val produto = Produto("Arroz", 8.50, 100)

    println("Produto: ${produto.nome} | Preço: R$ ${produto.getPreco()} | Estoque: ${produto.quantidadeEstoque}")

    println()



    println("EXERCÍCIO 6")

    val produtos = listOf(
        Produto("Arroz", 8.50, 100),
        Produto("Feijão", 7.20, 80),
        Produto("Macarrão", 5.90, 50)
    )

    for (p in produtos) {
        println("Produto: ${p.nome} | Preço: R$ ${p.getPreco()} | Estoque: ${p.quantidadeEstoque}")
    }

    println()



    println("EXERCÍCIO 7")

    val produto2 = Produto("Arroz", 8.50, 100)

    produto2.setPreco(-5.0)
    produto2.setPreco(10.50)

    println("Preço final: R$ ${produto2.getPreco()}")
}