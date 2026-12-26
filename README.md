
# 🎲 Jogo de Damas

♟️ Prepare o tabuleiro, escolha suas peças e desafie seu adversário!

Jogo de damas desenvolvido em Java como projeto final da disciplina **Programação Orientada a Objetos**, ministrada pelo professor Dsc. Gabriel de Carvalho, na Universidade do Estado do Rio de Janeiro (UERJ).

O projeto utiliza a micro-engine **Console Card Game Maker (CCGM)** e tem como objetivo aplicar conceitos de programação orientada a objetos no desenvolvimento de um jogo de tabuleiro, contemplando a representação do tabuleiro, das peças e das regras de movimentação.

## ✨ Funcionalidades

- 🎮 **Gerenciamento de partidas:** iniciar novas partidas e carregar jogos salvos.
- 💾 **Salvamento automático:** salvar o estado da partida após cada jogada.
- 📜 **Histórico de partidas:** registrar e consultar informações sobre partidas finalizadas.
- 📋 **Menus de navegação:** acessar opções de jogo, carregamento, salvamento, configurações, regras e créditos.
- 🎨 **Personalização da aparência:** configurar as cores das casas do tabuleiro, as cores das peças e os modelos visuais de cada jogador.
- ⌨️ **Execução pelo terminal:** iniciar partidas, carregar jogos salvos, consultar históricos e personalizar a aparência por meio de argumentos de console.

## 🛠️ Tecnologias utilizadas

- **Java** — linguagem de programação.
- **Console Card Game Maker (CCGM)** — micro-engine utilizada no desenvolvimento.
- **Programação Orientada a Objetos (POO)** — paradigma de programação aplicado ao projeto.

## 🚀 Como executar

### 📋 Pré-requisitos

- Java instalado no computador.

Para verificar a instalação, execute no terminal:

```bash
java -version
```

### 📥 Download e execução

1. Acesse a página de [Releases do projeto](https://github.com/d0ugcarv/ProjetoFinalDamas/releases).
2. Selecione a versão desejada e baixe o arquivo `ProjetoFinalDamas.zip`.
3. Após o download, extraia o conteúdo do arquivo ZIP.
4. Abra a pasta extraída e localize o arquivo `ProjetoFinalDamas.jar`.
5. Abra um terminal no diretório onde está localizado o arquivo JAR.
6. Execute o seguinte comando para iniciar o jogo:

```bash
java -jar ./ProjetoFinalDamas.jar
```

**Observação:** o arquivo ZIP já contém a versão compilada do jogo, não sendo necessário compilar o código-fonte.

## ⌨️ Argumentos do console

O programa permite controlar a execução e personalizar a aparência do jogo por meio de argumentos passados pelo terminal.

| Argumento | Descrição |
|---|---|
| `-jogar` | Inicia uma nova partida. |
| `-carregar <nome>` | Carrega uma partida salva, informando o nome do arquivo sem a extensão. |
| `-gui` | Argumento reservado para uma futura implementação da interface gráfica. |
| `-histórico <nome>` | Carrega o histórico de partidas informado, sem a extensão do arquivo. O arquivo deve estar no mesmo diretório da pasta `save`. |
| `-cordacasa <cor>` | Define a cor das casas do tabuleiro. |
| `-cordojogador <cor>` | Define a cor das peças do jogador 1. |
| `-cordoadversario <cor>` | Define a cor das peças do jogador 2. |
| `-tipodojogador <int>` | Define o modelo visual das peças do jogador 1. Aceita valores de 0 a 2. |
| `-tipodoadversario <int>` | Define o modelo visual das peças do jogador 2. Aceita valores de 0 a 2. |

## 🎨 Personalização da aparência

Personalize o visual da partida escolhendo as cores do tabuleiro e das peças, além dos modelos utilizados por cada jogador.

### 🌈 Cores disponíveis

`VERMELHO` · `VERDE` · `ROXO` · `ROSA` · `PRETO` · `CINZA` · `CIANO` · `BRANCO` · `BEGE` · `AZUL` · `AMARELO`

**Restrições:**

- A cor `BRANCO` não pode ser utilizada nas casas do tabuleiro.
- Não é permitido repetir cores entre as casas e as peças dos jogadores.

### ♟️ Tipos de peças

Escolha entre três modelos visuais diferentes! Cada tipo é identificado por um valor inteiro de `0` a `2`.

| Valor | Tipo | Caractere |
|:---:|:---:|:---:|
| `0` | Losango | `✦` |
| `1` | Estrela | `*` |
| `2` | Cruz | `+` |

**Conheça os modelos disponíveis:**

**Losango — Tipo 0**
```text
   ✦✦✦
 ✦✦✦✦✦✦✦
 ✦✦✦✦✦✦✦
   ✦✦✦
```

**Estrela — Tipo 1**
```text
   ***
 *******
 *******
   ***
```

**Cruz — Tipo 2**
```text
   +++
 +++++++
 +++++++
   +++
```

## 🔗 Referências

- [Console Card Game Maker (CCGM)](https://github.com/Clique33/ConsoleCardGameMaker)
- [Releases do projeto](https://github.com/d0ugcarv/ProjetoFinalDamas/releases)

---

**Desenvolvido como projeto acadêmico na UERJ.**

