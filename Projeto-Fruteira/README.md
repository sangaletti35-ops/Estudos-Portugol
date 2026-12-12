<div align="center">

<!-- BANNER -->
<img src="https://capsule-render.vercel.app/api?type=waving&color=gradient&customColorList=6,11,20&height=200&section=header&text=🍎%20Sistema%20de%20Caixa%20–%20Fruteira&fontSize=36&fontColor=fff&animation=fadeIn&fontAlignY=38&desc=Projeto%20em%20Portugol%20|%20Lógica%20de%20Programação%20|%20SESI%20SENAI%20Concórdia&descAlignY=58&descSize=16" width="100%"/>

<br/>

<!-- BADGES -->
![Linguagem](https://img.shields.io/badge/Linguagem-Portugol-brightgreen?style=for-the-badge&logo=code&logoColor=white)
![Status](https://img.shields.io/badge/Status-Concluído-success?style=for-the-badge)
![Nível](https://img.shields.io/badge/Nível-Iniciante-blue?style=for-the-badge)
![Curso](https://img.shields.io/badge/SESI%20SENAI-Concórdia-red?style=for-the-badge)

<br/>

> *"Todo especialista já foi um dia um iniciante."*
> — Helen Hayes

</div>

---

## 📋 Sobre o Projeto

Este é o **Projeto Fruteira** — um sistema simples de caixa desenvolvido em **Portugol** durante o curso de **Técnico em Desenvolvimento de Sistemas** no **SESI SENAI de Concórdia/SC**.

O programa simula o atendimento no caixa de uma fruteira: registra o produto comprado, calcula o valor total da compra e devolve o troco ao cliente de forma automática.

> ⚠️ **Aviso honesto:** este é um projeto simples e introdutório. Ele não tem a pretensão de ser sofisticado — tem a pretensão de ser **real**. Cada linha deste código representa um passo concreto na construção de uma nova trajetória profissional, partindo do zero na lógica de programação.

---

## 🎯 Objetivos de Aprendizagem

Com este projeto, foram praticados os seguintes conceitos fundamentais:

| Conceito | Aplicação no código |
|---|---|
| 📥 Entrada de dados | `leia()` para capturar produto, quantidade, preço unitário e valor pago |
| 📤 Saída de dados | `escreva()` para exibir total e troco |
| 🔢 Tipos de variáveis | `real`, `inteiro`, `cadeia` |
| ➗ Operações aritméticas | Multiplicação e subtração para cálculo |
| 📚 Biblioteca padrão | `Matematica.arredondar()` para casas decimais |
| 🔁 Laço de repetição | `enquanto` para perguntar de novo quando a quantidade, o preço ou o valor pago não fazem sentido |
| ⚖️ Operadores relacionais | `<` e `<=` nas validações |
| 🧩 Estrutura de funções | `funcao inicio()` como ponto de entrada |

---

## 🖥️ Demonstração

Veja abaixo o programa em execução:

<div align="center">
  <img src="https://raw.githubusercontent.com/sangaletti35-ops/Estudos-Portugol/main/Projeto-Fruteira/demontracao.png" alt="Demonstração do Sistema de Caixa" width="700"/>
  <br/>
  <sub><i>Sistema de Caixa em execução no Portugol Studio</i></sub>
</div>

> A captura mostra uma versão com as variáveis `precoUnitario` e `valorPago`, mas o arquivo do repositório ainda usava a mesma variável `valor` para o preço e para o valor pago. O código agora segue a versão da captura e ganhou as validações descritas em **🛠️ O que foi corrigido**.

---

## 🗂️ Estrutura do Projeto

```
📁 Projeto-Fruteira/
├── 📄 sistema_caixa.por     # Código-fonte principal
└── 🖼️  demontracao.png      # Captura de tela do programa em execução
```

---

## ⚙️ Como Baixar e Executar

### Pré-requisito: instalar o Portugol Studio

O Portugol Studio é o ambiente oficial para executar arquivos `.por`. É gratuito e leve.

1. Acesse **[portugolstudio.sourceforge.io](https://portugolstudio.sourceforge.io/)**
2. Clique em **Download** e baixe a versão para o seu sistema operacional (Windows, Linux ou macOS)
3. Instale normalmente seguindo o assistente

---

### Passo a passo para executar o projeto

**Opção A — Baixar apenas este arquivo**

1. Acesse o arquivo diretamente no GitHub:
   ```
   https://github.com/sangaletti35-ops/Estudos-Portugol/blob/main/Projeto-Fruteira/sistema_caixa.por
   ```
2. Clique no botão **Raw**
3. Use `Ctrl + S` para salvar o arquivo como `sistema_caixa.por`
4. Abra o **Portugol Studio**
5. Vá em **Arquivo → Abrir** e selecione o arquivo salvo
6. Clique no botão ▶ **Executar**, o triângulo verde na barra à esquerda

---

**Opção B — Clonar o repositório completo**

> Requer o [Git](https://git-scm.com/) instalado na máquina.

Abra o terminal e execute:

```bash
# Clonar o repositório
git clone https://github.com/sangaletti35-ops/Estudos-Portugol.git

# Entrar na pasta do projeto
cd Estudos-Portugol/Projeto-Fruteira
```

Depois abra o arquivo `sistema_caixa.por` no Portugol Studio e clique no botão ▶ **Executar**.

---

### O que esperar ao executar

O programa pede o produto, a quantidade, o preço por unidade e o valor entregue pelo cliente. No exemplo abaixo, o que vem depois de cada pergunta foi digitado; o primeiro pagamento não cobre a compra, e o programa pede outro valor:

```
Qual produto o cliente adquiriu? pastel
Quantas unidades o cliente comprou? 2
Qual o preço pago por unidade? R$ 7.54
O valor total das compras será de: R$ 15.08
Qual o valor entregue pelo cliente? R$ 10
Valor insuficiente: faltam R$ 5.08. Qual o valor entregue pelo cliente? R$ 20
O troco do cliente deverá ser de: R$ 4.92
Volte sempre e deguste nossas delícias!
```

> Use ponto como separador decimal (`7.54`), como na captura de tela.

---

## 🛠️ O que foi corrigido

Uma revisão do código encontrou um caso em que o troco saía negativo. A versão original continua disponível [neste link](https://github.com/sangaletti35-ops/Estudos-Portugol/blob/c738d07d950983d72e997fb6f8a6ac18f4cf5b5d/Projeto-Fruteira/sistema_caixa.por).

| Onde | Antes | Agora |
|---|---|---|
| Troco | Um pagamento menor que o total gerava troco negativo: R$ 10 numa compra de R$ 15.08 dava `R$-5.08` | O programa avisa quanto falta e pergunta o valor de novo. O total é arredondado para centavos antes da comparação, então pagar o valor exato dá troco zero |
| Quantidade e preço | Zero e números negativos eram aceitos | A pergunta se repete até a resposta fazer sentido |
| Variáveis | A mesma variável `valor` guardava o preço e depois o valor pago | `precoUnitario` e `valorPago`, como na captura de tela |
| Texto | Faltava o espaço depois de "R$" na linha do troco | Corrigido |

> ⚠️ As correções foram revisadas linha a linha, mas é bom executar o programa no Portugol Studio para confirmar: o arquivo não foi executado depois da revisão.

---

## 📈 Contexto e Trajetória

Este repositório documenta minha evolução no **Curso Técnico em Desenvolvimento de Sistemas** oferecido pelo **SESI SENAI Concórdia/SC**. Os projetos aqui presentes foram desenvolvidos progressivamente, do mais simples ao mais elaborado, com o objetivo de consolidar os fundamentos da lógica de programação antes de avançar para linguagens de mercado como Python e JavaScript.

O portfólio é público e reflete um processo real de aprendizagem — com erros, ajustes e evolução constante.

---

## 👤 Autor

<div align="center">

**Maurício Sangaletti**
<br/>
Estudante de Técnico em Desenvolvimento de Sistemas
<br/>
SESI SENAI – Concórdia/SC

<br/>

[![GitHub](https://img.shields.io/badge/GitHub-sangaletti35--ops-181717?style=for-the-badge&logo=github)](https://github.com/sangaletti35-ops)

</div>

---

<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=gradient&customColorList=6,11,20&height=100&section=footer" width="100%"/>

<sub>Feito com 💚 e muito `escreva("Olá, Mundo!")` | SESI SENAI Concórdia · 2026</sub>

</div>
