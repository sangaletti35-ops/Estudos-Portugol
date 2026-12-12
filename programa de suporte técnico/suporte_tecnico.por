

programa
{
	
	funcao inicio()
	{
		cadeia codigo_acesso
		cadeia nome
		cadeia problema_descricao
		inteiro prioridade_baixa = 0
		inteiro prioridade_media = 0
		inteiro prioridade_alta = 0
		inteiro total_chamados = 0
		inteiro chamada_hardware = 0
		inteiro chamada_software = 0
		inteiro chamada_rede = 0
		cadeia pausa
		// o login libera o menu só com usuário E senha corretos, em até 3 tentativas
		logico acesso_liberado = falso
		inteiro tentativas = 0
		inteiro maximo_tentativas = 3
		
		faca {
			escreva("Insira o usuário: ")
			leia(nome)

			limpa()

			escreva("Insira a senha: ")
			leia(codigo_acesso)

			// limpa antes da mensagem, para ela continuar visível
			limpa()

			tentativas++

			// antes era "ou": o usuário admin entrava com qualquer senha,
			// e a senha suporte123 entrava com qualquer usuário
			se (nome == "admin" e codigo_acesso == "suporte123") {
				acesso_liberado = verdadeiro
				escreva("Acesso permitido \n")
			} senao {
				escreva("Usuário ou Senha inválida. Acesso negado. \n")
				se (tentativas < maximo_tentativas) {
					escreva("Tente novamente. Tentativas restantes: ", maximo_tentativas - tentativas, "\n")
				} senao {
					escreva("Limite de ", maximo_tentativas, " tentativas atingido. Sistema encerrado. \n")
				}
			}
		} enquanto (nao acesso_liberado e tentativas < maximo_tentativas)

		inteiro opcao_desejada = 0

		// sem login válido, o menu não aparece
		enquanto (acesso_liberado e opcao_desejada != 3) {

			escreva("Menu principal \n")
			escreva("Opções disponíveis: \n")
			escreva("[1] Registrar novo chamado \n")
			escreva("[2] Visualizar resumo dos chamados \n")
			escreva("[3] Encerrar sistema \n")
			escreva("Digite a opção desejada \n")
			leia(opcao_desejada)

			limpa()

			inteiro tipo_chamada
			inteiro nivel_prioridade
			cadeia chamado = "s"

			escolha (opcao_desejada) {
				caso 1:

				faca {

					escreva("Faça uma breve descrição do problema ")
					leia(problema_descricao)

					limpa()

					// repete a pergunta até o tipo ser 1, 2 ou 3
					// (antes qualquer outro número era contado como Rede)
					faca {
						escreva("Tipos de chamadas \n")
						escreva("[1] Hardware \n")
						escreva("[2] Software \n")
						escreva("[3] Rede \n")
						escreva("Qual o tipo de chamada desejada? ")
						leia(tipo_chamada)

						limpa()

						se (tipo_chamada < 1 ou tipo_chamada > 3) {
							escreva("Tipo inválido! Digite 1, 2 ou 3. \n")
						}
					} enquanto (tipo_chamada < 1 ou tipo_chamada > 3)

					// o mesmo para a prioridade (antes o número inválido virava Alta)
					faca {
						escreva("Níveis de prioridade \n")
						escreva("[1] Baixa \n")
						escreva("[2] Média \n")
						escreva("[3] Alta \n")
						escreva("Qual o nível de prioridade? ")
						leia(nivel_prioridade)

						limpa()

						se (nivel_prioridade < 1 ou nivel_prioridade > 3) {
							escreva("Prioridade inválida! Digite 1, 2 ou 3. \n")
						}
					} enquanto (nivel_prioridade < 1 ou nivel_prioridade > 3)

					total_chamados++

					se (tipo_chamada == 1) {
						chamada_hardware++
					} senao se (tipo_chamada == 2) {
						chamada_software++
					} senao {
						chamada_rede++
					}

					se (nivel_prioridade == 1) {
						prioridade_baixa++
					} senao se (nivel_prioridade == 2) {
						prioridade_media++
					} senao {
						prioridade_alta++
					}

					// a descrição aparece na confirmação (antes era lida e descartada)
					escreva("Chamado nº ", total_chamados, " registrado: ", problema_descricao, "\n")

					escreva("Deseja registrar outro chamado? (s/n) ")
					leia(chamado)

					limpa()

				} enquanto (chamado == "s" ou chamado == "S")
				pare

				caso 2:
					escreva("Houve um total de : ", total_chamados, " chamada(s). \n")
					escreva("Houve um total de : ", prioridade_baixa, " prioridade baixa. \n")
					escreva("Houve um total de : ", prioridade_media, " prioridade média. \n")
					escreva("Houve um total de : ", prioridade_alta, " prioridade alta. \n")
					escreva("Houve um total de : ", chamada_hardware, " chamada de hardware. \n")
					escreva("Houve um total de : ", chamada_software, " chamada de software. \n")
					escreva("Houve um total de : ", chamada_rede, " chamada de rede. \n")

					// sem chamados, antes aparecia "Somente chamados de baixa prioridade"
					se (total_chamados == 0) {
						escreva("Nenhum chamado registrado até agora. \n")
					} senao se (prioridade_alta >= 1) {
						escreva("Existem chamados críticos que exigem atenção imediata! \n")
					} senao se (prioridade_media >= 1) {
						escreva("Existem chamados de prioridade média em andamento! \n")
					} senao {
						escreva("Somente chamados de baixa prioridade registrados. \n")
					}

					escreva("Digite qualquer tecla e pressione ENTER para voltar ao menu...! \n")
					leia(pausa)

					limpa()

					pare

				caso 3:
					escreva("Encerrando o sistema! \n")
					pare

				caso contrario:
					escreva("Opção inválida! \n")
					escreva("Digite uma opção válida...! \n")
					escreva("Digite qualquer tecla e pressione ENTER para voltar ao menu...! \n")
					leia(pausa)

					limpa()
			}
		}
	}
}
/* $$$ Portugol Studio $$$ 
 * 
 * Esta seção do arquivo guarda informações do Portugol Studio.
 * Você pode apagá-la se estiver utilizando outro editor.
 * 
 * @POSICAO-CURSOR = 0; 
 * @PONTOS-DE-PARADA = ;
 * @SIMBOLOS-INSPECIONADOS = ;
 * @FILTRO-ARVORE-TIPOS-DE-DADO = inteiro, real, logico, cadeia, caracter, vazio;
 * @FILTRO-ARVORE-TIPOS-DE-SIMBOLO = variavel, vetor, matriz, funcao;
 */
