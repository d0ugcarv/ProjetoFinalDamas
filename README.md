# Jogo de Damas

Jogo de damas desenvolvido em Java como projeto final da disciplina **Programação Orientada a Objetos**, ministrada pelo professor Dsc. Gabriel de Carvalho, na Universidade do Estado do Rio de Janeiro (UERJ).

O projeto utiliza a micro-engine **Console Card Game Maker (CCGM)** e tem como objetivo aplicar conceitos de programação orientada a objetos no desenvolvimento de um jogo de tabuleiro, contemplando a representação do tabuleiro, das peças e das regras de movimentação.

## Funcionalidades

- **Gerenciamento de partidas:** iniciar novas partidas e carregar jogos salvos.
- **Salvamento automático:** salvar o estado da partida após cada jogada.
- **Histórico de partidas:** registrar e consultar informações sobre partidas finalizadas.
- **Menus de navegação:** acessar opções de jogo, carregamento, salvamento, configurações, regras e créditos.
- **Personalização da aparência:** configurar as cores das casas do tabuleiro, as cores das peças e os modelos visuais das peças de cada jogador.
- **Execução pelo terminal:** iniciar partidas, carregar jogos salvos, consultar históricos e personalizar a aparência por meio de argumentos de console.

## Tecnologias utilizadas

- **Java** — linguagem de programação.
- **Console Card Game Maker (CCGM)** — micro-engine utilizada no desenvolvimento.
- **Programação Orientada a Objetos (POO)** — paradigma de programação aplicado ao projeto.

## Como executar

### Pré-requisitos

- Java instalado no computador.

Verifique a instalação pelo terminal:

```bash
java -version
```

### Download pela GitHub Releases

1. Acesse a página de [Releases do projeto](https://github.com/d0ugcarv/ProjetoFinalDamas/releases).
2. Baixe o arquivo `ProjetoFinalDamas.jar`.
3. Abra o terminal na pasta onde o arquivo foi baixado.
4. Execute o jogo:

```bash
java -jar ProjetoFinalDamas.jar -jogar
```

## Argumentos do console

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

## Personalização da aparência

O jogo permite personalizar três aspectos visuais: a cor das casas do tabuleiro, a cor das peças e o modelo visual das peças de cada jogador.

### Cores disponíveis

`VERMELHO` · `VERDE` · `ROXO` · `ROSA` · `PRETO` · `CINZA` · `CIANO` · `BRANCO` · `BEGE` · `AZUL` · `AMARELO`

**Restrições:**

- A cor `BRANCO` não pode ser utilizada nas casas do tabuleiro.
- Não é permitido repetir cores entre as casas e as peças dos jogadores.

### Tipos de peças

Os modelos visuais das peças podem ser definidos por valores inteiros de `0` a `2`, conforme a seguinte correspondência:

| Valor | Tipo | Caractere |
|:---:|:---:|:---:|
| `0` | Losango | `✦` |
| `1` | Estrela | `*` |
| `2` | Cruz | `+` |

**Representação visual**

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

## Referências

- [Console Card Game Maker (CCGM)](https://github.com/Clique33/ConsoleCardGameMaker)
- [Releases do projeto](https://github.com/d0ugcarv/ProjetoFinalDamas/releases)
