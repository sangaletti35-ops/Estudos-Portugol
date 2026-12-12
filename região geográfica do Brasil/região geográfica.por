//Faça um programa que recebe a sigla correspondente ao estado que a pessoa mora (ex: RS, SC, PR etc.) e exibe na tela qual é a região geográfica (sul, sudeste e etc.)
//estado
//região geográfica

programa
{
	inclua biblioteca Texto --> txt

	funcao inicio()
	{
		cadeia Estado_Brasil

		escreva("Digite a sigla do seu estado (ex: SC) ou o nome por extenso (ex: Santa Catarina): ")
		leia(Estado_Brasil)

		// caixa_alta passa o texto para maiúsculas: "sc", "Sc" e "SC" viram "SC".
		// Assim a pessoa pode digitar como quiser, e as comparações usam maiúsculas
		Estado_Brasil = txt.caixa_alta(Estado_Brasil)

		// os nomes com acento também são aceitos sem acento (ex: "SAO PAULO")
		se (Estado_Brasil == "PR" ou Estado_Brasil == "PARANÁ" ou Estado_Brasil == "PARANA" ou
				Estado_Brasil == "RS" ou Estado_Brasil == "RIO GRANDE DO SUL" ou
				Estado_Brasil == "SC" ou Estado_Brasil == "SANTA CATARINA") {
			escreva("A sua região geográfica é o Sul do Brasil.\n")

		} senao se (Estado_Brasil == "ES" ou Estado_Brasil == "ESPÍRITO SANTO" ou Estado_Brasil == "ESPIRITO SANTO" ou
				Estado_Brasil == "MG" ou Estado_Brasil == "MINAS GERAIS" ou
				Estado_Brasil == "RJ" ou Estado_Brasil == "RIO DE JANEIRO" ou
				Estado_Brasil == "SP" ou Estado_Brasil == "SÃO PAULO" ou Estado_Brasil == "SAO PAULO") {
			escreva("A sua região geográfica é o Sudeste do Brasil.\n")

		} senao se (Estado_Brasil == "MS" ou Estado_Brasil == "MATO GROSSO DO SUL" ou
				Estado_Brasil == "MT" ou Estado_Brasil == "MATO GROSSO" ou
				Estado_Brasil == "GO" ou Estado_Brasil == "GOIÁS" ou Estado_Brasil == "GOIAS") {
			escreva("A sua região geográfica é o Centro-Oeste do Brasil.\n")

		} senao se (Estado_Brasil == "AL" ou Estado_Brasil == "ALAGOAS" ou
				Estado_Brasil == "BA" ou Estado_Brasil == "BAHIA" ou
				Estado_Brasil == "CE" ou Estado_Brasil == "CEARÁ" ou Estado_Brasil == "CEARA" ou
				Estado_Brasil == "MA" ou Estado_Brasil == "MARANHÃO" ou Estado_Brasil == "MARANHAO" ou
				Estado_Brasil == "PB" ou Estado_Brasil == "PARAÍBA" ou Estado_Brasil == "PARAIBA" ou
				Estado_Brasil == "PE" ou Estado_Brasil == "PERNAMBUCO" ou
				Estado_Brasil == "PI" ou Estado_Brasil == "PIAUÍ" ou Estado_Brasil == "PIAUI" ou
				Estado_Brasil == "RN" ou Estado_Brasil == "RIO GRANDE DO NORTE" ou
				Estado_Brasil == "SE" ou Estado_Brasil == "SERGIPE") {
			escreva("A sua região geográfica é o Nordeste do Brasil.\n")

		} senao se (Estado_Brasil == "AC" ou Estado_Brasil == "ACRE" ou
				Estado_Brasil == "AP" ou Estado_Brasil == "AMAPÁ" ou Estado_Brasil == "AMAPA" ou
				Estado_Brasil == "AM" ou Estado_Brasil == "AMAZONAS" ou
				Estado_Brasil == "PA" ou Estado_Brasil == "PARÁ" ou Estado_Brasil == "PARA" ou
				Estado_Brasil == "RO" ou Estado_Brasil == "RONDÔNIA" ou Estado_Brasil == "RONDONIA" ou
				Estado_Brasil == "RR" ou Estado_Brasil == "RORAIMA" ou
				Estado_Brasil == "TO" ou Estado_Brasil == "TOCANTINS") {
			escreva("A sua região geográfica é o Norte do Brasil.\n")

		} senao se (Estado_Brasil == "DF" ou Estado_Brasil == "DISTRITO FEDERAL") {
			// o Distrito Federal não é um estado, mas faz parte da região Centro-Oeste
			escreva("A sua região geográfica é o Centro-Oeste do Brasil.\n")
			escreva("O Distrito Federal é a unidade federativa onde fica Brasília, a capital do país.\n")

		} senao {
			escreva("A sigla ou o nome digitado não corresponde a nenhum estado do Brasil.\n")
		}
	}
}
/* $$$ Portugol Studio $$$ 
 * 
 * Esta seção do arquivo guarda informações do Portugol Studio.
 * Você pode apagá-la se estiver utilizando outro editor.
 * 
 * @POSICAO-CURSOR = 376; 
 * @PONTOS-DE-PARADA = ;
 * @SIMBOLOS-INSPECIONADOS = ;
 * @FILTRO-ARVORE-TIPOS-DE-DADO = inteiro, real, logico, cadeia, caracter, vazio;
 * @FILTRO-ARVORE-TIPOS-DE-SIMBOLO = variavel, vetor, matriz, funcao;
 */
