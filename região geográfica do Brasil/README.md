# 🗺️ Localizador de Regiões Geográficas do Brasil

![Capa do Projeto](https://static.vecteezy.com/system/resources/previews/020/040/700/original/map-of-brazil-with-surrounding-borders-free-vector.jpg)

> *Um sistema interativo desenvolvido para identificar rapidamente a região geográfica de qualquer estado brasileiro.*

---

## 📸 Demonstração do Programa em Ação

> As capturas são da versão original, anterior às correções descritas em **🛠️ O que foi corrigido**.

<img width="1366" height="768" alt="exemplo1" src="https://github.com/user-attachments/assets/c8eb03b6-5a4d-42cc-8346-902526fff0df" />
<img width="1095" height="212" alt="exemplo2" src="https://github.com/user-attachments/assets/0edab343-5da0-446c-bd6e-b53514f0f8f9" />
<img width="1353" height="206" alt="exemplo3" src="https://github.com/user-attachments/assets/bcd3588a-2386-400e-9ab5-62ea5ed5b5a2" />
<img width="1365" height="214" alt="exemplo4" src="https://github.com/user-attachments/assets/c5b794d4-7eeb-433b-bc86-0eb82402a0fc" />
<img width="1359" height="218" alt="exemplo5" src="https://github.com/user-attachments/assets/07a0849d-ed3e-436b-b028-5d8fcd4958a0" />

---

## 📝 Sobre o Projeto

  O objetivo do algoritmo é atuar como um assistente geográfico: ele solicita ao usuário a sigla de um estado brasileiro (ex: "RS", "BA", "SP") ou o seu nome por extenso. A partir dessa entrada, o programa processa a informação e exibe na tela exatamente a qual região do país aquele estado pertence (Sul, Sudeste, Centro-Oeste, Nordeste ou Norte), e trata o Distrito Federal à parte: informa a região Centro-Oeste e explica que ali fica Brasília, a capital do país.

## 🚀 O que foi aplicado neste código

Para fazer este programa funcionar com precisão, utilizei diversos conceitos fundamentais da programação:

* **Variáveis de Texto (`cadeia`):** Utilizadas para armazenar a entrada do usuário (`Estado_Brasil`), permitindo a leitura de siglas ou palavras completas.
* **Biblioteca `Texto` (`caixa_alta`):** converte a entrada para maiúsculas antes das comparações, então "sc", "Sc" e "SC" dão o mesmo resultado.
* **Estruturas Condicionais Complexas (`se`, `senao se`, `senao`):** O coração do sistema. Criei uma árvore de condições extensa e detalhada para validar e categorizar todos os 26 estados brasileiros mais o Distrito Federal.
* **Operadores Lógicos Relacionais (`==` e `ou`):** Essenciais para otimizar o código. Graças ao operador `ou`, o programa aceita múltiplas formas de escrita na mesma linha de código (por exemplo, aceitando tanto "SC" quanto "Santa Catarina" para devolver a região Sul).
* **Interação com o Usuário (`escreva`, `leia`):** Criação de uma interface via console clara e objetiva, com um exemplo de sigla e outro de nome por extenso na própria pergunta.
* **Tratamento de Erros Básicos:** Implementação de uma condição final (`senao`) para alertar o usuário caso a sigla digitada não exista ou a grafia esteja incorreta.

## 🛠️ O que foi corrigido

Uma revisão do código encontrou estados que não eram reconhecidos e uma resposta incompleta para o Distrito Federal. A versão original continua disponível [neste link](https://github.com/sangaletti35-ops/Estudos-Portugol/blob/c738d07d950983d72e997fb6f8a6ac18f4cf5b5d/regi%C3%A3o%20geogr%C3%A1fica%20do%20Brasil%20.por/Regi%C3%B5es%20do%20Brasil%20e%20localiza%C3%A7%C3%A3o%20geogr%C3%A1fica).

| Onde | Antes | Agora |
|---|---|---|
| Pernambuco e Roraima | O código comparava com `" Pernambuco"` e `" Roraima"`, com um espaço no começo, então esses nomes digitados normalmente nunca eram reconhecidos | Reconhecidos |
| Distrito Federal | Não informava a região: dizia só que era a capital do país | Informa a região Centro-Oeste, da qual o DF faz parte, e mantém a explicação sobre Brasília |
| Maiúsculas e minúsculas | Era preciso digitar exatamente "SC" ou "Santa Catarina"; "sc" ou "santa catarina" davam erro | `txt.caixa_alta` aceita qualquer combinação, e os nomes com acento também valem sem acento |
| Textos | "Suldeste" e mensagens sem quebra de linha no fim | "Sudeste", e todas as mensagens terminam com `\n` |
| Arquivo | Sem a extensão `.por`, numa pasta chamada "região geográfica do Brasil .por" | `região geográfica.por`, na pasta "região geográfica do Brasil" |

> ⚠️ As correções foram revisadas linha a linha, mas é bom executar o programa no Portugol Studio para confirmar: o arquivo não foi executado depois da revisão.

## 💻 Como executar

1. Faça o download do arquivo [`região geográfica.por`](regi%C3%A3o%20geogr%C3%A1fica.por).
2. Abra o arquivo utilizando a IDE **Portugol Studio**.
3. Execute o código clicando no botão "Play", o triângulo verde ▶ na barra à esquerda.
4. No console, digite a sigla do seu estado ou o nome por extenso, em maiúsculas ou minúsculas, com ou sem acento (ex: "PR", "pr", "Paraná" ou "parana"), e pressione Enter.

### ✅ Teste rápido

| Digite | Resultado esperado |
|---|---|
| `sc` | Sul |
| `Pernambuco` | Nordeste (antes da correção, não era reconhecido) |
| `roraima` | Norte (antes da correção, não era reconhecido) |
| `sao paulo` | Sudeste |
| `DF` | Centro-Oeste, com a explicação sobre Brasília |
| `XX` | Aviso de que a sigla ou o nome não corresponde a nenhum estado |

---
*Desenvolvido com muita dedicação durante os estudos de Lógica de Programação (Senai, 02/04/2026).* 🚀
