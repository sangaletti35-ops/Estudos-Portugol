//Você trabalha no caixa de uma padaria e precisa de um programa rápido para calcular 
//o valor total da compra de um cliente e quanto de troco você deve devolver a ele.
  // valor total de compras
  // troco 
programa
{
	inclua biblioteca Matematica

	funcao inicio()
	{
		real valorPago
		real precoUnitario
		inteiro unidade
		real troco
		real valorT
		cadeia produto

		escreva("Qual produto o cliente adquiriu? ")
		leia(produto)

		escreva("Quantas unidades o cliente comprou? ")
		leia(unidade)
		enquanto (unidade < 1) {
			escreva("A quantidade precisa ser de pelo menos 1. Quantas unidades o cliente comprou? ")
			leia(unidade)
		}

		escreva("Qual o preço pago por unidade? R$ ")
		leia(precoUnitario)
		enquanto (precoUnitario <= 0) {
			escreva("O preço precisa ser maior que zero. Qual o preço pago por unidade? R$ ")
			leia(precoUnitario)
		}

		// arredonda para centavos antes de comparar com o valor pago: no computador,
		// 2.1 * 3 dá 6.300000000000001, e quem pagasse 6.30 pareceria ter pago menos
		valorT = Matematica.arredondar(precoUnitario * unidade, 2)

		escreva("O valor total das compras será de: R$ " + valorT)

		escreva("\nQual o valor entregue pelo cliente? R$ ")
		leia(valorPago)
		// sem esta verificação, um pagamento menor que o total dava troco negativo
		enquanto (valorPago < valorT) {
			escreva("Valor insuficiente: faltam R$ ", Matematica.arredondar(valorT - valorPago, 2), ". Qual o valor entregue pelo cliente? R$ ")
			leia(valorPago)
		}

		troco = valorPago - valorT

		escreva("O troco do cliente deverá ser de: R$ " + Matematica.arredondar(troco, 2))
		escreva("\nVolte sempre e deguste nossas delícias! \n")
	}
}
/* $$$ Portugol Studio $$$ 
 * 
 * Esta seção do arquivo guarda informações do Portugol Studio.
 * Você pode apagá-la se estiver utilizando outro editor.
 * 
 * @POSICAO-CURSOR = 912; 
 * @PONTOS-DE-PARADA = ;
 * @SIMBOLOS-INSPECIONADOS = ;
 * @FILTRO-ARVORE-TIPOS-DE-DADO = inteiro, real, logico, cadeia, caracter, vazio;
 * @FILTRO-ARVORE-TIPOS-DE-SIMBOLO = variavel, vetor, matriz, funcao;
 */
