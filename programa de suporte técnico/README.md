# 🖥️ Sistema de Controle de Chamados de Suporte Técnico

> 🚀 **Esta é a versão 1, em Portugol.** Ela foi revisada para corrigir o login (que aceitava usuário **ou** senha), validar tipo e prioridade e não descartar a descrição — veja [o que mudou](#-o-que-foi-corrigido). A [versão 2, em Java](../helpdesk-java/), vai além: arquitetura em camadas e testes automatizados que garantem cada regra.

<div align="center">

<!-- BANNER PLACEHOLDER -->
<img src="https://placehold.co/900x200/1a1a2e/00d4ff?text=Help+Desk+System+%7C+Portugol" alt="Banner do Projeto" width="100%"/>

<br/><br/>

![Status](https://img.shields.io/badge/Status-Concluído-brightgreen?style=for-the-badge)
![Linguagem](https://img.shields.io/badge/Linguagem-Portugol-blue?style=for-the-badge&logo=code)
![Nível](https://img.shields.io/badge/Nível-Iniciante%20→%20Intermediário-orange?style=for-the-badge)
![Paradigma](https://img.shields.io/badge/Paradigma-Estruturado-purple?style=for-the-badge)
![Licença](https://img.shields.io/badge/Licença-MIT-yellow?style=for-the-badge)

**Um sistema de Help Desk completo, desenvolvido em Portugol, demonstrando domínio das estruturas fundamentais da lógica de programação.**

</div>

---

## 📋 Índice

- [O Desafio de Negócio](#-o-desafio-de-negócio)
- [Demonstração Visual](#-demonstração-visual)
- [Síntese Técnica](#-síntese-técnica)
- [O que foi corrigido](#-o-que-foi-corrigido)
- [Como Testar o Projeto](#-como-testar-o-projeto--guia-para-leigos)

---

## 🏢 O Desafio de Negócio

> *"Como uma empresa de tecnologia pode organizar, priorizar e acompanhar os seus chamados de suporte sem perder o controle?"*

Numa empresa de tecnologia com dezenas de colaboradores, os problemas técnicos são inevitáveis: computadores que travam, softwares que falham, redes que caem. Sem um sistema estruturado, esses chamados se perdem em e-mails, anotações em papel e mensagens de WhatsApp — resultando em caos, retrabalho e clientes insatisfeitos.

Este projeto nasce para resolver exatamente esse problema. O **Sistema de Controle de Chamados de Suporte Técnico** oferece:

| Funcionalidade | Descrição |
|---|---|
| 🔐 **Segurança de Acesso** | Entrada só com usuário **e** senha corretos, com no máximo 3 tentativas |
| 📋 **Triagem de Incidentes** | Descrição do problema e classificação por categoria, com opções validadas |
| 🚨 **Gestão de Criticidade** | Atribuição de níveis de prioridade (Baixa, Média ou Alta) |
| 📊 **Relatórios em Tempo Real** | Consolidação estatística de todos os chamados registrados |
| ⚠️ **Monitoramento de Alertas** | Aviso automático ao gestor quando há chamados críticos pendentes |

---

## 🎬 Demonstração Visual

> As capturas de tela abaixo documentam o fluxo completo da aplicação em execução.

<br/>

### Visualização 1: Tela de Login e Autenticação

<img width="1366" height="768" alt="Captura de tela 2026-05-14 090945" src="https://github.com/user-attachments/assets/a148dd48-f9ff-4db7-ad01-216dab110b55" />

*O sistema exige usuário **e** senha válidos (`admin` / `suporte123`) antes de conceder acesso. Cada tentativa errada mostra quantas restam; depois da terceira, o sistema é encerrado.*

---

### Visualização 2: Menu Principal e Navegação

<img width="1366" height="768" alt="Captura de tela 2026-05-14 091123" src="https://github.com/user-attachments/assets/e1c32570-4781-4ec4-ab75-49123250029d" />

*O menu principal apresenta todas as opções disponíveis ao gestor: registrar novo chamado, consultar estatísticas ou encerrar a sessão. A navegação é mantida ativa por um laço `enquanto`.*

---

### Visualização 3: Fluxo de Registro de Chamado

<img width="1366" height="768" alt="Captura de tela 2026-05-14 091210" src="https://github.com/user-attachments/assets/1cd75e49-3102-46fa-acbe-92e8d2232603" />

*O operador descreve o problema, seleciona a categoria (Hardware, Software ou Rede) e define o nível de prioridade — uma opção fora da lista é recusada e a pergunta se repete. O sistema confirma o registro com o número do chamado e a descrição.*

---

### Visualização 4: Resumo Estatístico e Alertas de Prioridade

<img width="1366" height="768" alt="Captura de tela 2026-05-14 091315" src="https://github.com/user-attachments/assets/09d74009-dc3e-4837-95bc-e00ea427cd16" />

*O relatório final exibe os totais por tipo e prioridade. Se existirem chamados de Alta Prioridade pendentes, o sistema emite um alerta automático ao gestor; sem nenhum chamado, avisa que ainda não há registros.*

---

## 🧠 Síntese Técnica

Este projeto é uma **vitrine das estruturas fundamentais da programação estruturada**. Cada funcionalidade foi construída com uma estrutura específica, tornando o código claro e didático. Os trechos abaixo são do próprio [`suporte_tecnico.por`](suporte_tecnico.por).

### 📦 Variáveis e Tipos de Dados

```portugol
cadeia codigo_acesso
cadeia nome
cadeia problema_descricao
inteiro chamada_hardware = 0
inteiro prioridade_alta = 0
logico acesso_liberado = falso
inteiro tentativas = 0
```

- **`cadeia`** → armazena textos: usuário, senha e a descrição do chamado
- **`inteiro`** → armazena os contadores do relatório e o número de tentativas de login
- **`logico`** → guarda se o login foi liberado (`verdadeiro` ou `falso`)

---

### 🔄 Laços de Repetição — `faca...enquanto` e `enquanto`

```portugol
// 1. Login — repete até acertar, no máximo 3 vezes
faca {
    // lê usuário e senha...
    tentativas++
    se (nome == "admin" e codigo_acesso == "suporte123") {
        acesso_liberado = verdadeiro
    }
} enquanto (nao acesso_liberado e tentativas < maximo_tentativas)

// 2. Menu principal — só aparece com login liberado
enquanto (acesso_liberado e opcao_desejada != 3) {
    // mostra o menu e lê a opção...
}

// 3. Validação — repete a pergunta até a resposta ser 1, 2 ou 3
faca {
    escreva("Qual o tipo de chamada desejada? ")
    leia(tipo_chamada)
} enquanto (tipo_chamada < 1 ou tipo_chamada > 3)

// 4. Cadastro em série — permite registrar vários chamados seguidos
faca {
    // registro do chamado...
    escreva("Deseja registrar outro chamado? (s/n) ")
    leia(chamado)
} enquanto (chamado == "s" ou chamado == "S")
```

---

### 🗺️ Estrutura de Decisão — `escolha...caso`

Permite a navegação entre as opções do menu:

```portugol
escolha (opcao_desejada) {
    caso 1:
        // registrar novo chamado
        pare
    caso 2:
        // visualizar o resumo
        pare
    caso 3:
        escreva("Encerrando o sistema! \n")
        pare
    caso contrario:
        escreva("Opção inválida! \n")
}
```

---

### ✅ Condicionais Compostas — `se...senao se...senao`

Aplicadas na classificação e no sistema de alertas:

```portugol
// Classificação por prioridade (o valor já foi validado: 1, 2 ou 3)
se (nivel_prioridade == 1) {
    prioridade_baixa++
} senao se (nivel_prioridade == 2) {
    prioridade_media++
} senao {
    prioridade_alta++
}

// Sistema de alerta
se (total_chamados == 0) {
    escreva("Nenhum chamado registrado até agora. \n")
} senao se (prioridade_alta >= 1) {
    escreva("Existem chamados críticos que exigem atenção imediata! \n")
} senao se (prioridade_media >= 1) {
    escreva("Existem chamados de prioridade média em andamento! \n")
} senao {
    escreva("Somente chamados de baixa prioridade registrados. \n")
}
```

---

### ⚙️ Operadores Utilizados

| Operador | Tipo | Aplicação no Projeto |
|---|---|---|
| `++` | Aritmético (incremento) | Contagem de chamados, de categorias e de tentativas de login |
| `e` | Lógico | Login: usuário **e** senha precisam estar corretos |
| `ou` | Lógico | Validação: a opção é inválida se for menor que 1 **ou** maior que 3 |
| `nao` | Lógico | Repetir o login enquanto o acesso **não** foi liberado |
| `==` / `!=` / `<` / `>` | Comparação | Controle de laços e validações |

---

## 🛠️ O que foi corrigido

Revisão feita depois da primeira versão. O código original continua no histórico do Git ([versão antes da revisão](https://github.com/sangaletti35-ops/Estudos-Portugol/blob/c738d07d950983d72e997fb6f8a6ac18f4cf5b5d/programa%20de%20suporte%20t%C3%A9cnico/suporte_tecnico.por)).

| Antes | Agora |
|---|---|
| O login usava **`ou`**: o usuário `admin` entrava com qualquer senha, e a senha `suporte123` com qualquer usuário | Exige usuário **e** senha, com no máximo 3 tentativas |
| A mensagem de acesso negado era apagada pelo `limpa()` logo em seguida | A tela é limpa antes, e a mensagem continua visível |
| Tipo inválido (ex.: `9`) era contado como **Rede**; prioridade inválida, como **Alta** | A pergunta se repete até a resposta ser 1, 2 ou 3 |
| A descrição do problema era lida e **descartada** | Aparece na confirmação: *"Chamado nº 1 registrado: ..."* |
| Com **zero** chamados, o resumo dizia *"Somente chamados de baixa prioridade registrados."* | *"Nenhum chamado registrado até agora."* |
| O alerta do resumo não pulava linha antes do *"Digite qualquer tecla..."* | Cada mensagem termina com `\n` |
| Variáveis sem uso (`opcao`, `teste1`) | Removidas |

> ⚠️ As correções foram revisadas linha a linha, mas é bom executar o programa no Portugol Studio para confirmar: o arquivo não foi executado depois da revisão.

---

## 🚀 Como Testar o Projeto — Guia para Leigos

> Nunca programou? Sem problema. Siga este guia passo a passo e terá o sistema funcionando em menos de 5 minutos.

### Passo 1 — Instalar o Portugol Studio

1. Acesse o site oficial: **[portugol.dev](https://portugol.dev)**
2. Clique no botão de **Download** para o seu sistema operacional (Windows, Mac ou Linux)
3. Execute o instalador e siga as instruções (é como instalar qualquer programa)
4. Abra o **Portugol Studio** — verá um editor de código colorido

---

### Passo 2 — Obter o Código do Projeto

**Opção A — Download direto (mais fácil):**
1. No topo desta página do GitHub, clique no botão verde **`<> Code`**
2. Selecione **`Download ZIP`**
3. Extraia a pasta no seu computador (clique com o botão direito → Extrair aqui)

**Opção B — Copiar o código:**
1. Abra o arquivo [`suporte_tecnico.por`](suporte_tecnico.por) neste repositório e clique em **Raw**
2. Selecione todo o texto (`Ctrl + A`) e copie (`Ctrl + C`)

---

### Passo 3 — Carregar o Código no Portugol Studio

**Se fez Download:**
1. No Portugol Studio, clique em **Arquivo → Abrir**
2. Navegue até a pasta extraída e abra o arquivo `suporte_tecnico.por`

**Se copiou o código:**
1. No Portugol Studio, clique em **Arquivo → Novo**
2. Apague o código de exemplo que aparece
3. Cole o código copiado (`Ctrl + V`)

---

### Passo 4 — Executar o Programa

1. Clique no botão **▶ Executar**, o triângulo verde ao lado do código
2. O programa iniciará no painel inferior do Portugol Studio
3. Use as credenciais de acesso:
   - **Usuário:** `admin`
   - **Senha:** `suporte123`
4. Explore o menu, registre chamados e gere o relatório!

> 💡 **Dica:** Se aparecer algum erro em vermelho, confira se copiou o código completo, da primeira até a última linha.

---

**Desenvolvido com 💙 e lógica por Maurício Sangaletti**

*Parte do portfólio de evolução em Desenvolvimento de Sistemas — SENAI Concórdia/SC*

[![GitHub](https://img.shields.io/badge/GitHub-sangaletti35--ops-181717?style=for-the-badge&logo=github)](https://github.com/sangaletti35-ops)


