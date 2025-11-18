import kotlin.random.Random

fun main() {
    //thiago kovalski e Samuel Braz

    var campoViado = GerarCampo()
    var matrizExemplo = gerarMatriz()
    var pontos = 0
    var jogarNovamente = 1
    var tentativas = 1

    // Começa o jogo
    while (tentativas <= 15 && jogarNovamente != 0) {

        var linha: Int
        var coluna: Int

        while (true) {
            print("\n$tentativas» tentativa\n")
            print("Digite a linha na qual deseja (0 até 9): ")
            linha = readln().toIntOrNull() ?: -1

            print("Digite a coluna na qual deseja (0 até 9): ")
            coluna = readln().toIntOrNull() ?: -1

            if (linha in 0..9 && coluna in 0..9) {
                break // valores válidos
            } else {
                println("Posição inválida! Tente novamente.")
            }
        }

        // Evitar jogadas repetidas
        if (matrizExemplo[linha][coluna] == "❌") {
            println("Você já tentou essa posição, escolha outra!")
            continue // não gasta tentativa
        }

        tentativas++
        matrizExemplo[linha][coluna] = "❌"
        println("")
        imprimirMatriz(matrizExemplo)
        println("")

        // Verificar acertos
        when (campoViado[linha][coluna]) {
            "✈️" -> {
                campoViado[linha][coluna] = "🔥"
                pontos += 5
                println("Alvo atingido! Porta-aviões abatido!")
            }
            "🚢" -> {
                campoViado[linha][coluna] = "🔥"
                pontos += 10
                println("Alvo atingido! Rebocador abatido!")
            }
            "🤞" -> {
                campoViado[linha][coluna] = "🔥"
                pontos += 15
                println("Alvo atingido! Cruzador abatido")
            }
            else -> {
                verificar(campoViado, linha, coluna)
            }
        }

        println("DIGITE ENTER PARA CONTINUAR")
        readln()
        limparConsole()

        // Condição de fim de jogo
        if (tentativas == 15) {
            imprimirMatriz(campoViado)
            println("\nSEUS PONTOS FORAM $pontos\n")
            print("Gostaria de Jogar Novamente? ( 1 - JOGAR NOVAMENTE | 0 - ENCERRAR ): ")
            jogarNovamente = readln().toInt()
            tentativas = 1
            pontos = 0 // resetar pontos
            campoViado = GerarCampo()
            matrizExemplo = gerarMatriz()
        }
    }
}

fun verificar(matriz: Array<Array<String>>, i: Int, j: Int) {
    for (raio in 1..3) {
        var achou = false

        for (n in i - raio..i + raio) {
            for (z in j - raio..j + raio) {
                if (n in matriz.indices && z in matriz[n].indices) {
                    if (n == i && z == j) continue

                    if (matriz[n][z] != "➖" && matriz[n][z] != "🔥") {
                        println("Inimigo próximo encontrado a distância $raio")
                        achou = true
                        break
                    }
                }
            }
            if (achou) break
        }
        if (achou) return
    }
    println("Nenhum inimigo vivo encontrado até 3 quadrados de distância")
}

fun gerarNumAleatorio(): Int {
    return (0..9).random()
}

fun imprimirMatriz(matriz: Array<Array<String>>) {
    val linhas = matriz.size
    val colunas = matriz[0].size

    for (i in 0 until linhas) {
        println(" " + "-".repeat(colunas * 4))
        for (j in 0 until colunas) {
            val valor = matriz[i][j]
            print("|$valor ")
        }
        println("|$i")
    }
    println(" " + "-".repeat(colunas * 4))

    for (j in 0 until colunas) {
        print("  $j ")
    }
    println()
}

fun limparConsole() {
    repeat(10) { println() }
}

fun GerarCampo(): Array<Array<String>> {
    val campoViado = Array(10) { Array(10) { "➖" } }

    // 10 porta-aviões
    var contador = 0
    while (contador < 10) {
        val num1 = gerarNumAleatorio()
        val num2 = gerarNumAleatorio()

        if (campoViado[num1][num2] == "➖") {
            campoViado[num1][num2] = "✈️"
            contador++
        }
    }

    // 2 rebocadores
    contador = 0
    while (contador < 2) {
        val num1 = gerarNumAleatorio()
        val num2 = gerarNumAleatorio()

        if (campoViado[num1][num2] == "➖") {
            campoViado[num1][num2] = "🚢"
            contador++
        }
    }

    // 1 cruzador
    contador = 0
    while (contador < 1) {
        val num1 = gerarNumAleatorio()
        val num2 = gerarNumAleatorio()

        if (campoViado[num1][num2] == "➖") {
            campoViado[num1][num2] = "🤞"
            contador++
        }
    }

    return campoViado
}

fun gerarMatriz(): Array<Array<String>> {
    return Array(10) { Array(10) { "➖" } }
}