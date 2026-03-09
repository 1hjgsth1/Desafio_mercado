fun main() {

    val produtos = mutableListOf<String>()
    val precos = mutableMapOf<String, Double>()

    var opcao: Int

    do {

        println("\n===== MENU =====")
        println("1 - Adicionar produto")
        println("2 - Remover produto")
        println("3 - Alterar preço")
        println("4 - Mostrar lista")
        println("5 - Sair")

        opcao = readln().toInt()

        when (opcao) {

            1 -> {
                println("Digite o nome do produto:")
                val nome = readln()

                println("Digite o preço:")
                val preco = readln().toDouble()

                produtos.add(nome) //Adiciona o nome ao mapa 'produtos'

                precos[nome] = preco //Adiciona um valor ao nome dentro do mapa de produtos

                println("Produto adicionado!")
            }

            2 -> {
                println("Digite o produto para remover:")
                val nome = readln()

                if (produtos.contains(nome)) { //Procura o nome dento do mapa(diferencia caixa alta e baixa)
                    produtos.remove(nome) //Remove o nome do mapa
                    precos.remove(nome) //Remove o valor do mapa

                    println("Produto removido!")
                } else {
                    println("Produto não encontrado.") //Nome precisa ser exato, ou não vai encontrar
                }
            }

            3 -> {
                println("Digite o produto para alterar o preço:")
                val nome = readln()

                if (produtos.contains(nome)) { // Procura o nome no mapa

                    println("Digite o novo preço:")
                    val novoPreco = readln().toDouble()

                    precos[nome] = novoPreco //Salva o novo valor vinculado ao nome

                    println("Preço alterado!")

                } else {
                    println("Produto não encontrado.")
                }
            }

            4 -> {

                println("\n===== LISTA DE PRODUTOS =====")

                produtos.forEach { produto -> // Para cada nome no mapa, ele puxa seu nome e seu valor vinculado
                    println("$produto - R$ ${precos[produto]}")
                }

            }

            5 -> println("Encerrando programa...") //Só serve para encerrar o programa

            else -> println("Opção inválida.")

        }

    } while (opcao != 5)
}