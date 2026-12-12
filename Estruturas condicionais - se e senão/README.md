
<div align="center">

<!-- BANNER -->
<img src="https://capsule-render.vercel.app/api?type=waving&color=gradient&customColorList=0,2,8&height=200&section=header&text=🏦%20Sistema%20de%20Saque%20Bancário&fontSize=36&fontColor=fff&animation=fadeIn&fontAlignY=38&desc=Estruturas%20Condicionais%20se%2Fsenão%20|%20Portugol%20|%20SESI%20SENAI%20Concórdia&descAlignY=58&descSize=16" width="100%"/>

<br/>

<!-- BADGES -->
![Linguagem](https://img.shields.io/badge/Linguagem-Portugol-blue?style=for-the-badge&logo=code&logoColor=white)
![Conceito](https://img.shields.io/badge/Conceito-se%20%2F%20senão-orange?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Concluído-success?style=for-the-badge)
![Curso](https://img.shields.io/badge/SESI%20SENAI-Concórdia-red?style=for-the-badge)

<br/>

> *"A programação não é sobre digitar código — é sobre tomar decisões."*

</div>

---

## 📋 Sobre o Projeto

Este projeto faz parte da série de estudos em **Lógica de Programação** do curso **Técnico em Desenvolvimento de Sistemas** no **SESI SENAI de Concórdia/SC**, e explora o conceito de **estruturas condicionais `se` / `senão`** — um dos pilares fundamentais de qualquer linguagem de programação.

O programa simula o sistema de **liberação de saque bancário**: informa o saldo disponível na conta do cliente, verifica se o valor solicitado pode ser sacado e exibe o saldo atualizado em caso de saque autorizado.

> ⚠️ **Contexto honesto:** este é um projeto introdutório desenvolvido nas primeiras semanas do curso. O objetivo não é impressionar com complexidade, mas demonstrar a compreensão e aplicação correta da tomada de decisão na programação — habilidade que está na base de todo sistema real.

---

## 🧠 Conceito Central: `se` / `senão`

A estrutura condicional é o mecanismo que permite ao programa **tomar decisões** conforme os dados recebidos. Em Portugol:

```portugol
se (condição) {
    // executa se a condição for verdadeira
} senao {
    // executa se a condição for falsa
}
```

Neste projeto, as condições verificadas são:

```portugol
se (valor_saque <= 0) {
    escreva("Saque não liberado: o valor do saque precisa ser maior que zero. ")
} senao se (valor_conta < valor_saque) {
    escreva("Saque não liberado: valor da conta insuficiente. ")
} senao {
    escreva("Valor do saque liberado " + "\n")
    valor_atual = valor_conta - valor_saque
    escreva("Valor atual da conta do cliente é: R$ " + Matematica.arredondar(valor_atual, 2))
}
```

O `senao se` só é avaliado quando o `se` anterior é falso: primeiro o programa recusa saques zerados ou negativos, depois confere o saldo.

---

## 🎯 Objetivos de Aprendizagem

| Conceito | Aplicação no código |
|---|---|
| 🔀 Estrutura `se / senão` | Decisão sobre liberação do saque |
| 🪜 `senao se` | O saldo só é comparado depois de o valor do saque ser validado |
| 📥 Entrada de dados | `leia()` para saldo e valor do saque |
| 📤 Saída de dados | `escreva()` para mensagens ao usuário |
| 🔢 Variáveis do tipo `real` | `valor_conta`, `valor_saque`, `valor_atual` |
| ➖ Operação aritmética | Subtração para calcular saldo pós-saque |
| ⚖️ Operadores relacionais | `<=` para recusar saque zerado ou negativo e `<` para comparar saldo e saque |
| 📚 Biblioteca `Matematica` | `arredondar()` para mostrar o saldo com até duas casas decimais |

---

## 🖥️ Demonstração

O programa apresenta três comportamentos distintos, conforme o valor do saque e o saldo disponível. As capturas são da versão anterior às correções, em que o saldo aparecia sem espaço depois de "R$" (`R$107.0`).

### ✅ Cenário A — Saque liberado

<div align="center">
  <img src="imagemB.png" alt="Cenário A: Saque Liberado" width="680"/>
  <br/>
  <sub><i>Saldo suficiente — saque autorizado e novo saldo exibido</i></sub>
</div>

<br/>

### ❌ Cenário B — Saque negado

<div align="center">
  <img src="imagemA.png" alt="Cenário B: Saque Negado" width="680"/>
  <br/>
  <sub><i>Saldo insuficiente — operação bloqueada com mensagem ao usuário</i></sub>
</div>

<br/>

### 🚫 Cenário C — Valor de saque inválido

```
Informe o valor disponível na conta do cliente: 1000
Qual o valor que o cliente quer sacar? -200
Saque não liberado: o valor do saque precisa ser maior que zero.
```

Antes da correção, esse saque era liberado e o saldo exibido subia para `R$1200.0`.

---

## 🗂️ Estrutura do Projeto

```
📁 Estruturas condicionais - se e senão/
├── 📄 valor da conta, liberação de saque, saldo atual.por   # Código-fonte
├── 🖼️  imagemA.png    # Demonstração: saque negado
└── 🖼️  imagemB.png    # Demonstração: saque liberado
```

---

## ⚙️ Como Baixar e Executar

### Pré-requisito: instalar o Portugol Studio

1. Acesse **[portugolstudio.sourceforge.io](https://portugolstudio.sourceforge.io/)**
2. Baixe e instale a versão para o seu sistema operacional

---

### Passo a passo

**Opção A — Baixar apenas este arquivo**

1. Navegue até o arquivo no GitHub:
   ```
   Estudos-Portugol → Estruturas condicionais - se e senão
   → valor da conta, liberação de saque, saldo atual.por
   ```
2. Clique em **Raw**
3. Salve com `Ctrl + S` mantendo a extensão `.por`
4. Abra no **Portugol Studio → Arquivo → Abrir**
5. Execute com o botão ▶, o triângulo verde na barra à esquerda

---

**Opção B — Clonar o repositório completo**

```bash
git clone https://github.com/sangaletti35-ops/Estudos-Portugol.git
cd "Estudos-Portugol/Estruturas condicionais - se e senão"
```

Abra o arquivo `.por` no Portugol Studio e clique no botão ▶ para executar.

---

### Exemplo de execução

**Saque autorizado:**
```
Informe o valor disponível na conta do cliente: 1500.00
Qual o valor que o cliente quer sacar? 300.00
Valor do saque liberado
Valor atual da conta do cliente é: R$ 1200.0
```

**Saque negado:**
```
Informe o valor disponível na conta do cliente: 200.00
Qual o valor que o cliente quer sacar? 500.00
Saque não liberado: valor da conta insuficiente.
```

---

## 🛠️ O que foi corrigido

Uma revisão do código encontrou um saque que aumentava o saldo. A versão original continua disponível [neste link](https://github.com/sangaletti35-ops/Estudos-Portugol/blob/c738d07d950983d72e997fb6f8a6ac18f4cf5b5d/Estruturas%20condicionais%3A%20se%20e%20sen%C3%A3o/valor%20da%20conta%2C%20libera%C3%A7%C3%A3o%20de%20saque%2C%20saldo%20atual.por).

| Onde | Antes | Agora |
|---|---|---|
| Saque negativo | Com saldo de R$ 1000 e saque de -200, o saque era liberado e o saldo ia para `R$1200.0` | Saque zerado ou negativo não é liberado |
| Saldo exibido | Contas como 1000 - 999.9 apareciam como `R$0.10000000000002274` | O saldo é arredondado para duas casas: `R$ 0.1` |
| Textos | Faltava o espaço depois de "R$", e sobrava um espaço antes do "?" na pergunta do saque | Corrigidos |
| README | As legendas das capturas estavam trocadas: a imagem do saque liberado mostrava o saque negado | Cada captura está no cenário certo |

> ⚠️ As correções foram revisadas linha a linha, mas é bom executar o programa no Portugol Studio para confirmar: o arquivo não foi executado depois da revisão.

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

<img src="https://capsule-render.vercel.app/api?type=waving&color=gradient&customColorList=0,2,8&height=100&section=footer" width="100%"/>

<sub>Feito com 💙 e muito <code>se (dedicação > 0) { evolução() }</code> | SESI SENAI Concórdia · 2026</sub>

</div>
