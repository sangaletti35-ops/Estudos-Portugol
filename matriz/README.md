<div align="center">

```
███╗   ███╗ █████╗ ████████╗██████╗ ██╗███████╗    ██╗  ██╗██╗  ██╗
████╗ ████║██╔══██╗╚══██╔══╝██╔══██╗██║╚══███╔╝    ██║  ██║╚██╗██╔╝
██╔████╔██║███████║   ██║   ██████╔╝██║  ███╔╝     ███████║ ╚███╔╝ 
██║╚██╔╝██║██╔══██║   ██║   ██╔══██╗██║ ███╔╝      ╚════██║ ██╔██╗ 
██║ ╚═╝ ██║██║  ██║   ██║   ██║  ██║██║███████╗         ██║██╔╝ ██╗
╚═╝     ╚═╝╚═╝  ╚═╝   ╚═╝   ╚═╝  ╚═╝╚═╝╚══════╝         ╚═╝╚═╝  ╚═╝
```

# 🧮 Matriz 4x4 — Menu Interativo

**Programa em Portugol desenvolvido como parte do curso Técnico em Desenvolvimento de Sistemas**  
**SESI SENAI — Concórdia/SC · 2025**

---

![Portugol](https://img.shields.io/badge/Linguagem-Portugol-6C5CE7?style=for-the-badge&logo=code&logoColor=white)
![SENAI](https://img.shields.io/badge/Instituição-SESI_SENAI-E17055?style=for-the-badge&logo=graduation-cap&logoColor=white)
![Status](https://img.shields.io/badge/Status-Concluído-00B894?style=for-the-badge&logo=checkmark&logoColor=white)
![Tema](https://img.shields.io/badge/Tema_Novo-Matrizes-0984E3?style=for-the-badge&logo=grid&logoColor=white)

</div>

---

## 📌 Sobre o Projeto

Este programa simula uma matriz 4×4 interativa, onde o usuário preenche 16 valores inteiros e depois interage com um menu de 6 operações distintas. O objetivo é praticar o uso de **vetores bidimensionais (matrizes)** em Portugol, estruturas de repetição aninhadas, estrutura `escolha/caso` e manipulação lógica de dados.

O programa foi desenvolvido como exercício da disciplina de Lógica de Programação e representa um marco importante na evolução técnica: a **primeira implementação completa com matrizes**, conceito novo introduzido nesta etapa do curso.

---

## 🧠 Novidade Aprendida: **Matrizes**

> *"Um vetor de vetores — ou como organizar dados em linhas e colunas, como uma planilha dentro do código."*

Matrizes (ou arrays bidimensionais) são estruturas de dados que armazenam valores organizados em **linhas** e **colunas**. Diferente de um vetor simples (`vetor[n]`), uma matriz usa **dois índices** para acessar cada elemento: `matriz[linha][coluna]`.

```portugol
// Declaração de uma matriz 4x4 de inteiros
inteiro numeros[4][4]

// Acesso ao elemento da 2ª linha e 3ª coluna (os índices começam em 0)
numeros[1][2] = 42
```

Trabalhar com matrizes exige laços de repetição **aninhados** — um `para` dentro de outro — o que exercita o raciocínio sobre fluxo de execução em dois eixos simultâneos.

---

## ⚙️ Funcionalidades do Menu

| Opção | Descrição |
|:---:|---|
| `1` | 📋 Imprime todos os elementos da matriz formatados em grade |
| `2` | ² Soma os quadrados (potência) de todos os elementos da **1ª coluna** |
| `3` | ➕ Soma todos os valores da **3ª linha** |
| `4` | 🔢 Conta quantos valores **ímpares** existem na matriz inteira |
| `5` | ➗ Soma os valores de **índice par** (linha e coluna pares) |
| `6` | 🔄 Substitui todos os valores **negativos** por `0` |
| `7` | 🚪 Encerra o programa |

---

## 🖼️ Capturas de Tela

> As capturas são da versão original, de junho de 2026, anterior às correções descritas mais abaixo em **🛠️ O que foi corrigido**. Na opção 2, por exemplo, a versão atual mostra a soma total uma única vez.

**Imagem 1 — Preenchimento da matriz**

<img width="1366" height="768" alt="Programa pedindo os 16 números da matriz" src="https://github.com/user-attachments/assets/be5a5efa-1b9c-4039-b30f-c7cd40603e43" />

> 💬 *("Programa em execução! A primeira ação é fornecer ao programa 16 números para completar a matriz 4x4.")*

---

**Imagem 2 — Menu de opções**

<img width="1366" height="768" alt="Menu com as 7 opções do programa" src="https://github.com/user-attachments/assets/7a4262a3-6dd3-48bf-b3fc-d7c115dd386e" />

> 💬 *("Menu de opções, onde o usuário poderá interagir com o programa e manipular a matriz.")*

---

**Imagem 3 — Opção 2 em execução**

<img width="1366" height="768" alt="Resultado da opção 2: soma dos quadrados da primeira coluna" src="https://github.com/user-attachments/assets/5a1903db-0a7b-4ebc-988a-c59047ac81fc" />

> 💬 *("Interação com a opção 2 do menu do programa.")*

---

**Imagem 4 — Substituição de negativos**

<img width="1366" height="768" alt="Resultado da opção 6: negativos substituídos por zero" src="https://github.com/user-attachments/assets/d06c4871-2589-4d05-9df6-091a02ec8e1d" />

> 💬 *("Substituição de números negativos por zero na matriz.")*

---

## 🗂️ Estrutura do Código

```
📄 matriz4x4.por
│
├── 🔷 Preenchimento da Matriz
│   └── Laços aninhados para (linha × coluna) com contador visual
│
├── 🔷 Loop Principal do Menu
│   └── faca { ... } enquanto (opcao != 7)
│
└── 🔷 Casos do Menu (escolha/caso)
    ├── caso 1 → Impressão em grade
    ├── caso 2 → Soma dos quadrados da col. 0 (total exibido uma vez)
    ├── caso 3 → Soma da linha 2 (parcial a cada passo + total no fim)
    ├── caso 4 → Contagem de ímpares (módulo 2 != 0)
    ├── caso 5 → Soma das posições de índice par (linha e coluna pares)
    ├── caso 6 → Substituição de negativos + flag booleana
    └── caso 7 → Saída controlada
```

---

## 💡 Decisões Técnicas Notáveis

- **Flag booleana na opção 6:** uso de `logico houve_substituicao` para diferenciar entre "encontrou e substituiu" e "não havia negativos" — feedback preciso ao usuário.
- **Laço assimétrico na opção 2:** `coluna < 1` restringe o percurso apenas à primeira coluna sem hardcodar o índice nos cálculos.
- **Impressão incremental na opção 3:** exibe cada elemento e a soma parcial a cada iteração, tornando o raciocínio do loop visível, e mostra a soma total uma única vez, depois do laço.
- **Filtro pela posição na opção 5:** a condição `linha % 2 == 0 e coluna % 2 == 0` testa os índices, e não o valor guardado na posição.
- **`limpa()` estratégico:** usado após cada valor inserido e ao retornar ao menu, mantendo o terminal legível durante toda a execução.

---

## 🛠️ O que foi corrigido

Uma revisão do código encontrou diferenças entre o que o programa mostrava e o que o enunciado pede. A versão original continua disponível [neste link](https://github.com/sangaletti35-ops/Estudos-Portugol/blob/c738d07d950983d72e997fb6f8a6ac18f4cf5b5d/matriz/%20matriz.por).

| Onde | Antes | Agora |
|---|---|---|
| Opção 2 | `SOMA TOTAL` aparecia 4 vezes, uma por linha, com valores parciais | `SOMA TOTAL` aparece uma vez, depois do laço, com o valor final |
| Opção 3 | Cada elemento vinha seguido de `SOMA TOTAL` com um valor parcial | Cada elemento vem seguido da `Soma parcial`, e o total aparece uma vez no fim |
| Opção 5 | Somava os **valores** pares (com os números de 1 a 16, dava 72), mas o enunciado pede os valores das **posições** de índice par | Soma as posições com linha e coluna pares (`[0][0]`, `[0][2]`, `[2][0]` e `[2][2]`) e mostra cada uma (com os números de 1 a 16, dá 24) |
| Textos | "Informe o1º número para preencher a matriz matriz", acento solto (`´`) nos títulos das opções 5 e 6, espaço sobrando no começo das linhas da opção 4 e aviso de opção inválida sem quebra de linha | Textos revisados |
| Arquivo | Nome com espaço no começo (` matriz.por`) | `matriz4x4.por`, o nome que este README já usava |

> ⚠️ As correções foram revisadas linha a linha, mas é bom executar o programa no Portugol Studio para confirmar: o arquivo não foi executado depois da revisão.

---

## 🚀 Como Executar

1. Baixe e instale o [Portugol Studio](https://univali-lite.github.io/Portugol-Studio/)
2. Clone ou baixe este repositório
3. Abra o arquivo `matriz4x4.por` no Portugol Studio
4. Pressione **▶ Executar** e preencha os 16 valores solicitados
5. Explore as opções do menu!

### ✅ Teste rápido

Preencha a matriz com os números de 1 a 16, na ordem em que o programa pede. A opção 1 deve mostrar:

```
[1] [2] [3] [4]
[5] [6] [7] [8]
[9] [10] [11] [12]
[13] [14] [15] [16]
```

| Opção | Resultado esperado | Conta |
|:---:|---|---|
| `2` | `SOMA TOTAL: [ 276 ]` | 1² + 5² + 9² + 13² = 1 + 25 + 81 + 169 |
| `3` | `SOMA TOTAL: [ 42 ]` | 9 + 10 + 11 + 12 |
| `4` | `O total de números ímpares encontrados: [ 8 ]` | 1, 3, 5, 7, 9, 11, 13 e 15 |
| `5` | `SOMA TOTAL: [ 24 ]` | `[0][0]` + `[0][2]` + `[2][0]` + `[2][2]` = 1 + 3 + 9 + 11 |
| `6` | Aviso de que não há negativos | Repita o teste digitando alguns números negativos para ver a substituição |

---

## 📚 Contexto de Aprendizado


Este exercício faz parte da progressão curricular do curso:

```
Variáveis → Condicionais → Laços → Vetores → [ MATRIZES ] → Funções → ...
```

Matrizes introduzem pela primeira vez a necessidade de **pensar em duas dimensões simultaneamente**, o que prepara para estruturas mais complexas como listas de objetos, tabelas de banco de dados e grids de interface.


## 👨‍💻 Autor

**Maurício Sangaletti**  
Técnico em Desenvolvimento de Sistemas — SESI SENAI Concórdia/SC  
📍 Lindóia do Sul, Santa Catarina, Brasil  
[![GitHub](https://img.shields.io/badge/GitHub-sangaletti35--ops-181717?style=flat-square&logo=github)](https://github.com/sangaletti35-ops)

---

<div align="center">

*"O código não mente. Se compilou e rodou correto — funcionou."*

</div>
