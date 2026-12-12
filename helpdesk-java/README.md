<div align="center">

# 🖥️ Help Desk v2 — Controle de Chamados em Java

**A evolução do [Sistema de Chamados em Portugol](../programa%20de%20suporte%20t%C3%A9cnico/) para um projeto com arquitetura em camadas, segurança de verdade e testes automatizados.**

[![Build e testes](https://github.com/sangaletti35-ops/Estudos-Portugol/actions/workflows/helpdesk-java.yml/badge.svg)](https://github.com/sangaletti35-ops/Estudos-Portugol/actions/workflows/helpdesk-java.yml)
![Java](https://img.shields.io/badge/Java-21-f89820?logo=openjdk&logoColor=white)
![JUnit](https://img.shields.io/badge/testes-JUnit%206-25a162?logo=junit5&logoColor=white)
![Cobertura](https://img.shields.io/badge/cobertura-%E2%89%A590%25%20exigida%20no%20build-brightgreen)
![Dependências](https://img.shields.io/badge/depend%C3%AAncias%20em%20produ%C3%A7%C3%A3o-zero-blue)

</div>

---

## 🎯 Por que este projeto existe

A **versão 1** deste sistema foi escrita em Portugol, no 1º semestre do curso técnico. Ela funcionava no caminho feliz, mas não tinha como **provar** que funcionava: não havia testes, e as regras de negócio estavam misturadas com o `leia`/`escreva` dentro de `inicio()`.

Revisitando o código, foram encontrados problemas reais — inclusive um de segurança. A **versão 2** resolve cada um deles e, para cada correção, existe um **teste automatizado** que impede o erro de voltar.

> Depois, a v1 também recebeu as correções que cabiam no Portugol (login com `e` e limite de tentativas, validação de tipo e prioridade, resumo sem chamados). Os links da tabela abaixo apontam para o código **original**, antes dessa revisão.

---

## 🔍 Do Portugol ao Java: o que foi corrigido

| Problema na v1 original ([`suporte_tecnico.por`](https://github.com/sangaletti35-ops/Estudos-Portugol/blob/c738d07d950983d72e997fb6f8a6ac18f4cf5b5d/programa%20de%20suporte%20t%C3%A9cnico/suporte_tecnico.por)) | Como a v2 resolve | Teste que garante |
|---|---|---|
| 🔴 O login usava **`ou`**: o usuário `admin` entrava com **qualquer** senha ([linha 31](https://github.com/sangaletti35-ops/Estudos-Portugol/blob/c738d07d950983d72e997fb6f8a6ac18f4cf5b5d/programa%20de%20suporte%20t%C3%A9cnico/suporte_tecnico.por#L31)) | Exige usuário **e** senha | `AutenticadorTest` › *usuário certo com senha errada NÃO entra* |
| Tentativas de login infinitas (convite a "chutar" senhas) | A conta é bloqueada na 3ª falha seguida | `AutenticadorTest` › *bloqueia na 3ª falha seguida* |
| A senha `suporte123` ficava escrita no código-fonte | Só o **hash PBKDF2 com salt** é guardado; a senha vem de variável de ambiente ou é sorteada | `HashDeSenhaTest`, `GeradorDeSenhaTest` |
| Tipo inválido (ex.: `9`) era contado como **Rede**; prioridade inválida, como **Alta** ([linhas 85](https://github.com/sangaletti35-ops/Estudos-Portugol/blob/c738d07d950983d72e997fb6f8a6ac18f4cf5b5d/programa%20de%20suporte%20t%C3%A9cnico/suporte_tecnico.por#L85) e [102](https://github.com/sangaletti35-ops/Estudos-Portugol/blob/c738d07d950983d72e997fb6f8a6ac18f4cf5b5d/programa%20de%20suporte%20t%C3%A9cnico/suporte_tecnico.por#L102)) | O menu recusa e pergunta de novo | `ConsoleAppTest` › *tipo de chamado inválido é recusado* |
| A descrição do problema era lida e **descartada** ([linha 68](https://github.com/sangaletti35-ops/Estudos-Portugol/blob/c738d07d950983d72e997fb6f8a6ac18f4cf5b5d/programa%20de%20suporte%20t%C3%A9cnico/suporte_tecnico.por#L68)) | Cada chamado guarda descrição, categoria, prioridade e datas | `ServicoDeChamadosTest` › *guarda descrição, categoria...* |
| Com **zero** chamados, o resumo dizia *"Somente chamados de baixa prioridade"* ([linha 130](https://github.com/sangaletti35-ops/Estudos-Portugol/blob/c738d07d950983d72e997fb6f8a6ac18f4cf5b5d/programa%20de%20suporte%20t%C3%A9cnico/suporte_tecnico.por#L130)) | Caso próprio: *"Nenhum chamado pendente"* | `ResumoTest` › *sem chamados* |
| Alertava sobre chamados "pendentes", mas não havia como resolvê-los | Fila de atendimento por prioridade + opção de resolver | `ServicoDeChamadosTest` › *prioridade mais alta vem primeiro* |

---

## ✨ Funcionalidades

- 🔐 **Login seguro** — senha guardada como hash (PBKDF2-HMAC-SHA256, 600 mil iterações, salt aleatório), bloqueio após 3 erros seguidos e mensagem que não revela se o usuário existe.
- 📋 **Registro de chamados** — descrição, categoria (Hardware, Software, Rede) e prioridade (Baixa, Média, Alta), com validação imediata de cada campo.
- 🚦 **Fila de atendimento** — prioridade mais alta primeiro; na mesma prioridade, quem chegou antes.
- ✅ **Resolução de chamados** — com data e hora, no fuso horário local.
- 📊 **Resumo gerencial** — totais por categoria, pendências por prioridade e nível de alerta (OK, ATENÇÃO, CRÍTICO).

---

## 🎬 Demonstração

Sessão real, executada com `HELPDESK_SENHA_ADMIN='Suporte@2026' java -jar target/helpdesk.jar`:

```text
==============================================
   HELP DESK · Controle de Chamados (v2.0)
==============================================
Usuário: admin
Senha: Suporte@2026
Acesso permitido. Bem-vindo(a), admin!

--------------- MENU PRINCIPAL ---------------
[1] Registrar novo chamado
[2] Ver fila de atendimento
[3] Resolver chamado
[4] Resumo gerencial
[0] Sair
Escolha uma opção: 1

--- Novo chamado ---
Descreva o problema: Impressora do RH sem toner
Categoria:
  [1] Hardware
  [2] Software
  [3] Rede
Opção: 1
Prioridade:
  [1] Baixa
  [2] Média
  [3] Alta
Opção: 1
Chamado #1 registrado: Hardware, prioridade Baixa.
Deseja registrar outro chamado? (s/n): s

(... mais dois chamados registrados: #2 de Rede com prioridade Alta, #3 de Software com prioridade Baixa ...)

Escolha uma opção: 2

--- Fila de atendimento: 3 chamado(s) aberto(s) ---
#2    ALTA   Rede      10/12/2026 07:30  Servidor de arquivos fora do ar
#1    BAIXA  Hardware  10/12/2026 07:30  Impressora do RH sem toner
#3    BAIXA  Software  10/12/2026 07:30  Instalar leitor de PDF no financeiro

Escolha uma opção: 3
(... a fila é exibida de novo ...)
Número do chamado a resolver (0 para voltar): 2
Chamado #2 resolvido em 10/12/2026 07:30.

Escolha uma opção: 4

--- Resumo gerencial ---
Chamados registrados: 3 (abertos: 2 | resolvidos: 1)
Por categoria:
  Hardware  1
  Software  1
  Rede      1
Abertos por prioridade:
  Alta      0
  Média     0
  Baixa     2
[OK] Somente chamados de baixa prioridade pendentes.

Escolha uma opção: 0
Sessão encerrada. Até logo!
```

Repare que o chamado **#2** aparece na frente do #1 na fila: ele foi registrado depois, mas é de prioridade **Alta**.

---

## 🏗️ Arquitetura

Cada pacote tem uma única responsabilidade. A regra mais importante: **só o `ConsoleApp` conversa com o usuário** — todo o resto pode ser testado sem teclado nem tela.

```mermaid
flowchart TD
    U(["Usuário"]) <--> C["console · ConsoleApp<br/>único ponto que lê o teclado e escreve na tela"]
    C --> A["seguranca · Autenticador<br/>hash de senha e bloqueio de conta"]
    C --> S["servico · ServicoDeChamados<br/>regras de negócio"]
    S --> D["dominio · Chamado, Resumo, Prioridade<br/>objetos imutáveis e sempre válidos"]
    S --> R[("repositorio · RepositorioDeChamados<br/>interface: memória hoje, banco de dados amanhã")]
```

```text
helpdesk-java/
├── pom.xml                           ← build, dependências e cobertura mínima
├── mvnw / mvnw.cmd                   ← Maven Wrapper: roda o projeto só com o JDK instalado
└── src/
    ├── main/java/io/github/sangaletti35ops/helpdesk/
    │   ├── App.java                  ← ponto de entrada: cria e conecta as peças
    │   ├── console/ConsoleApp.java   ← interface de texto (menus, leitura, exibição)
    │   ├── dominio/                  ← Chamado, Categoria, Prioridade, Resumo, NivelDeAlerta
    │   ├── repositorio/              ← interface + implementação em memória
    │   ├── seguranca/                ← Autenticador, HashDeSenha, GeradorDeSenha
    │   └── servico/                  ← ServicoDeChamados (regras de negócio)
    └── test/java/...                 ← 85 testes, espelhando os mesmos pacotes
```

---

## 🧪 Qualidade

| | |
|---|---|
| **Testes automatizados** | 85 (unitários, de regressão e de ponta a ponta) |
| **Cobertura** | ~99% das linhas e ~96% dos desvios (`if`/`else`, `switch`) |
| **Cobertura mínima** | 90% das linhas e 85% dos desvios — abaixo disso o **build falha** |
| **Integração contínua** | GitHub Actions roda tudo a cada `push` e publica a cobertura |
| **Avisos do compilador** | zero, com `-Xlint:all` |

Os testes do `ConsoleAppTest` são de **ponta a ponta**: eles "digitam" uma sessão inteira (login, registro, fila, resolução, resumo) e conferem o que apareceu na tela — sem nenhuma pessoa operando o teclado.

---

## ▶️ Como executar

**Pré-requisito:** JDK 21 ou mais novo. Não é preciso instalar o Maven: o *wrapper* (`mvnw`) baixa a versão certa sozinho.

```bash
git clone https://github.com/sangaletti35-ops/Estudos-Portugol.git
cd Estudos-Portugol/helpdesk-java

./mvnw verify                   # compila, roda os 85 testes e confere a cobertura
java -jar target/helpdesk.jar   # inicia o sistema
```

No **Windows**, use `mvnw.cmd verify` e `java -jar target\helpdesk.jar`.

**Senha do administrador:** ao iniciar, o sistema mostra uma senha temporária para o usuário `admin`. Para escolher a sua, defina a variável de ambiente `HELPDESK_SENHA_ADMIN` (mínimo de 8 caracteres):

```bash
HELPDESK_SENHA_ADMIN='minha-senha-forte' java -jar target/helpdesk.jar     # Linux/macOS
```
```powershell
$env:HELPDESK_SENHA_ADMIN = "minha-senha-forte"; java -jar target\helpdesk.jar   # Windows (PowerShell)
```

**Na IDE:** abra a pasta `helpdesk-java` no IntelliJ IDEA ou no NetBeans (os dois reconhecem projetos Maven) e execute a classe `App`.

**Relatório de cobertura:** depois do `verify`, abra `target/site/jacoco/index.html` no navegador.

---

## 🧠 Decisões técnicas (e por quê)

Perguntas que um entrevistador pode fazer sobre este código — e as respostas.

<details>
<summary><b>Por que só o <code>ConsoleApp</code> usa <code>Scanner</code> e <code>System.out</code>?</b></summary>

Separação de responsabilidades. Se a regra de negócio depende da tela, ela só pode ser testada por uma pessoa digitando. Com a tela isolada, o `ServicoDeChamados` é testado direto, e o mesmo serviço poderia ser usado por uma interface Swing ou por uma API web sem mudar uma linha. O próprio `ConsoleApp` recebe a entrada e a saída no construtor, o que permite testá-lo com texto simulado.
</details>

<details>
<summary><b>Por que o serviço recebe um <code>Clock</code> em vez de chamar <code>Instant.now()</code>?</b></summary>

Código que lê o relógio do sistema dá um resultado diferente a cada execução, e isso é difícil de testar. Recebendo o relógio de fora, os testes usam um relógio controlado (`RelogioDeTeste`) e conseguem verificar, por exemplo, que o chamado mais antigo vem primeiro na fila — sem `Thread.sleep`.
</details>

<details>
<summary><b>Por que <code>Chamado</code> é um <code>record</code> imutável?</b></summary>

O construtor valida tudo, então é impossível existir um chamado inválido no sistema. E, como ele não muda, `resolver()` devolve uma cópia nova em vez de alterar o objeto: nenhuma outra parte do código é surpreendida por uma mudança "por baixo dos panos".
</details>

<details>
<summary><b>Por que guardar o hash da senha, e não a senha?</b></summary>

Se os dados vazarem, o atacante não fica com as senhas. O **hash** é de mão única; o **salt** aleatório faz senhas iguais terem hashes diferentes; as **600 mil iterações** (valor recomendado pela OWASP para PBKDF2-HMAC-SHA256) tornam caro testar milhões de senhas; e a comparação com `MessageDigest.isEqual` leva sempre o mesmo tempo, para não dar pistas.
</details>

<details>
<summary><b>Por que calcular o hash mesmo quando o usuário não existe?</b></summary>

Se o sistema respondesse mais rápido para usuários inexistentes, um atacante poderia descobrir, cronometrando, quais usuários existem (*enumeração de usuários*). Calculando sempre, o tempo de resposta é o mesmo — e a mensagem também: "usuário ou senha inválidos".
</details>

<details>
<summary><b>Por que <code>RepositorioDeChamados</code> é uma interface com uma única implementação?</b></summary>

Para o serviço depender de um **contrato**, não de um detalhe (*inversão de dependência*). Hoje os dados ficam em memória; para usar um banco de dados, basta criar uma classe `RepositorioJdbc` que implemente a interface e trocá-la no `App`. O serviço e os testes dele não mudam.
</details>

<details>
<summary><b>Por que existem dois tipos de exceção?</b></summary>

`RegraDeNegocioException` é erro **do usuário** (descrição vazia, chamado inexistente): a mensagem é amigável e o console a exibe. `IllegalArgumentException` e `NullPointerException` são erros **do programador** (passar `null`, id negativo): não devem ser "tratados" com uma mensagem bonita, e sim corrigidos no código.
</details>

<details>
<summary><b>Por que o build falha se a cobertura cair abaixo de 90%?</b></summary>

Para que todo código novo venha acompanhado de teste. A regra não depende de disciplina individual: o próprio build (e o GitHub Actions) bloqueia a entrega.
</details>

---

## 🗺️ Próximos passos

- [ ] Persistir os chamados em banco de dados (implementar `RepositorioDeChamados` com JDBC)
- [ ] Interface gráfica com Swing, reaproveitando o mesmo `ServicoDeChamados`
- [ ] Atribuir chamados a técnicos e medir o tempo de atendimento (SLA)
- [ ] Expor o serviço como API REST

---

<div align="center">

**Maurício Sangaletti** · Técnico em Desenvolvimento de Sistemas — SESI SENAI Concórdia/SC

[![GitHub](https://img.shields.io/badge/GitHub-sangaletti35--ops-181717?style=for-the-badge&logo=github)](https://github.com/sangaletti35-ops)

<sub>Versão 2 desenvolvida com apoio de IA (Claude) como par de programação, a partir da v1 em Portugol.</sub>

</div>
