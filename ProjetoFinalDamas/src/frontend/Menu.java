/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package frontend;

import backend.JogoDeDamas;
import backend.Memoria;
import backend.Movimentador;
import console.Console;
import java.io.File;
import java.util.Arrays;
import java.util.EmptyStackException;
import java.util.LinkedList;
import java.util.Stack;

/**
 *
 * @author douglas
 */
public class Menu {
    private String corDaCasa;
    
    private String corDoJogador;
    private String[] tipoDoJogador;
    
    private String corDoAdversario;
    private String[] tipoDoAdversario;
    
    private Memoria memoria;
    private int novoJogo;
    
    public Menu() {
        this.corDaCasa = "PRETO";
        
        this.corDoJogador = "AMARELO";
        this.tipoDoJogador = Elemento.tipoDeElemento(0);
        
        this.corDoAdversario = "VERMELHO";
        this.tipoDoAdversario = Elemento.tipoDeElemento(0);;
        
        this.novoJogo = -1;
        
        // inicia memória para indicar local da pasta save
        this.memoria = new Memoria();
    }
    
    public void menuPrincipal() {
        String entrada;
        
        while (true) {
            Console.limpaTela();
            
            titulo(0);
            
            Console.println(
                    "\n\n" +
                    "\t\t\tDigite:\n\n" +
                    "\t\t\t1 - Iniciar Novo Jogo\n" +
                    "\t\t\t2 - Carregar Jogo\n" +
                    "\t\t\t3 - Histórico de Partidas\n" +
                    "\t\t\t4 - Configurações\n" +
                    "\t\t\t5 - Ver Regras\n" +
                    "\t\t\t6 - Créditos\n" +
                    "\t\t\t7 - Sair do jogo\n\n\n" +
                    "\t\t\tENTER - para confirmar escolha."
            );

            entrada = Console.input();
            
            Console.limpaTela();
            
            switch (entrada) {
                case "1":
                    // novo jogo
                    reiniciaMenu();
                    
                    menuIniciarJogo();
                    
                    break;
                case "2":
                    menuCarregarJogo();
                            
                    break;
                case "3":
                    menuHistoricoDePartidas();
                    
                    break;
                case "4":
                    menuConfiguracoes();
                            
                    break;
                case "5":
                    menuVerRegras();
                    
                    break;
                case "6":
                    menuCreditos();
                    
                    break;
                case "7":
                    Console.saiDoPrograma();
                    
                    break;
            }
        }
    }
    
    private void menuDePausa(int[] posicaoAtual) {
        String entrada;
        
        while (true) {
            Console.limpaTela();
            
            titulo(7);
            
            Console.println(
                    "\n\n" +
                    "\t\t\tDigite:\n\n" +
                    "\t\t\t1 - Iniciar Novo Jogo\n" +
                    "\t\t\t2 - Carregar Partida\n" +
                    "\t\t\t3 - Salvar Partida\n" +
                    "\t\t\t4 - Voltar ao jogo\n" +
                    "\t\t\t5 - Voltar ao Menu Principal\n" +
                    "\t\t\t6 - Sair do jogo\n\n\n" +
                    "\t\t\tENTER - para confirmar escolha."
            );

            entrada = Console.input();
            
            Console.limpaTela();
            
            switch (entrada) {
                case "1":
                    // novo jogo
                    reiniciaMenu();
                    
                    menuIniciarJogo();
                    
                    // sai do jogo que pausado
                    posicaoAtual[2] = 0;
                    
                    return;
                case "2":
                    pausaCarregarPartida(posicaoAtual);
                            
                    break;
                case "3":
                    pausaSalvarPartida();
                    
                    break;
                case "4":
                    // volta para o jogo
                    posicaoAtual[2] = -1;
                    
                    return;
                case "5":
                    // volta para o menu
                    posicaoAtual[2] = 0;
                    
                    return;
                case "6":
                    // sai do programa
                    Console.saiDoPrograma();
                    
                    break;
            }
        }
    }
    
    private void pausaCarregarPartida(int[] posicaoAtual) {
        // usado no menu de pausa
        String espacos = "\t\t  ";
        
        String entrada;
        
        while (true) {
            Console.limpaTela();
        
            titulo(3);
            
            Console.println(
                    "\t     Digite o nome do save que deseja carregar sem extensão:\n\n\n\n" +
                    espacos + "\t  v   - para voltar ao menu de pausa.\n" +
                    espacos + "\tENTER - para confirmar escolha."
            );
            
            entrada = Console.input();
            
            if ("v".equals(entrada))
                break;
            
            if (this.memoria.carregaPartida(entrada)) {
                // indica partida carregada
                this.novoJogo = 1;
                
                menuIniciarJogo();
                
                // volta para o menu
                posicaoAtual[2] = 0;
            }
        }
    }
    
    private void pausaSalvarPartida() {
    // usado no menu de pausa
        String espacos = "\t\t  ";
        
        String entrada;
        
        int[][] tabuleiroDoJogo;
        
        while (true) {
            Console.limpaTela();
        
            titulo(8);
            
            Console.println(
                    espacos + "  Digite o nome do novo save sem extensão:\n\n\n\n" +
                    espacos + "\t  v   - para voltar ao menu de pausa.\n" +
                    espacos + "\tENTER - para confirmar escolha."
            );
            
            entrada = Console.input();
            
            if ("v".equals(entrada))
                break;
            
            try {
                tabuleiroDoJogo = memoria.getJogoSalvo().peek();
                
                // limpa o stack que armazena os tabuleiros do save
                this.memoria.limpaJogoSalvo();
                
                this.memoria.setNomeDoArquivo(entrada);
                
                if(this.memoria.salvaPartida(tabuleiroDoJogo)) {
                    Console.println(
                            espacos + "\t    Arquivo salvo.\n\n" +
                            espacos + "\tENTER - para continua.");

                    entrada = Console.input();

                    break;
                } 
            } catch (EmptyStackException ex) {
                Console.println(
                            "\t      Para salvar pelo menos uma jogada precisa ser feita.\n\n" +
                            espacos + "\tENTER - para continua.");

                    entrada = Console.input();
            }
        }
    }
    
    private void titulo(int arte) {
        // arte dos títulos
        // arte retirada do site: https://patorjk.com/software/taag/#p=display&f=Graffiti&t=Type%20Something%20
        
        String espacos = "\t     ";
        
        switch (arte) {
            case 0:
                Console.println("\n\n" +
                        espacos + "░███████                                                    \n" +
                        espacos + "░██   ░██                                                   \n" +
                        espacos + "░██    ░██  ░██████   ░█████████████   ░██████    ░███████  \n" +
                        espacos + "░██    ░██       ░██  ░██   ░██   ░██       ░██  ░██        \n" +
                        espacos + "░██    ░██  ░███████  ░██   ░██   ░██  ░███████   ░███████  \n" +
                        espacos + "░██   ░██  ░██   ░██  ░██   ░██   ░██ ░██   ░██         ░██ \n" +
                        espacos + "░███████    ░█████░██ ░██   ░██   ░██  ░█████░██  ░███████ \n"
                );
                
                break;
            case 1:
                Console.println("\n\n" +
                        espacos + "\t\t  ▗▄▄▖ ▗▄▄▄▖ ▗▄▄▖▗▄▄▖  ▗▄▖  ▗▄▄▖\n" +
                        espacos + "\t\t  ▐▌ ▐▌▐▌   ▐▌   ▐▌ ▐▌▐▌ ▐▌▐▌   \n" +
                        espacos + "\t\t  ▐▛▀▚▖▐▛▀▀▘▐▌▝▜▌▐▛▀▚▖▐▛▀▜▌ ▝▀▚▖\n" +
                        espacos + "\t\t  ▐▌ ▐▌▐▙▄▄▖▝▚▄▞▘▐▌ ▐▌▐▌ ▐▌▗▄▄▞▘\n"
                );
                
                break;
            case 2:
                Console.println("\n\n" +
                        espacos + "\t      ▗▄▄▖▗▄▄▖ ▗▄▄▄▖▗▄▄▄ ▗▄▄▄▖▗▄▄▄▖ ▗▄▖  ▗▄▄▖\n" +
                        espacos + "\t     ▐▌   ▐▌ ▐▌▐▌   ▐▌  █  █    █  ▐▌ ▐▌▐▌   \n" +
                        espacos + "\t     ▐▌   ▐▛▀▚▖▐▛▀▀▘▐▌  █  █    █  ▐▌ ▐▌ ▝▀▚▖\n" +
                        espacos + "\t     ▝▚▄▄▖▐▌ ▐▌▐▙▄▄▖▐▙▄▄▀▗▄█▄▖  █  ▝▚▄▞▘▗▄▄▞▘"
                );
                
                break;
            case 3:
                Console.println("\n\n" +
                        espacos + "\t     ▗▄▄▖ ▗▄▖ ▗▄▄▖ ▗▄▄▖ ▗▄▄▄▖ ▗▄▄▖ ▗▄▖ ▗▄▄▖ \n" +
                        espacos + "\t    ▐▌   ▐▌ ▐▌▐▌ ▐▌▐▌ ▐▌▐▌   ▐▌   ▐▌ ▐▌▐▌ ▐▌\n" +
                        espacos + "\t    ▐▌   ▐▛▀▜▌▐▛▀▚▖▐▛▀▚▖▐▛▀▀▘▐▌▝▜▌▐▛▀▜▌▐▛▀▚▖\n" +
                        espacos + "\t    ▝▚▄▄▖▐▌ ▐▌▐▌ ▐▌▐▌ ▐▌▐▙▄▄▖▝▚▄▞▘▐▌ ▐▌▐▌ ▐▌\n\n\n"
                );
                
                break;
            case 4:
                Console.println("\n\n" +
                        "        ▗▄▄▖ ▗▄▖ ▗▖  ▗▖▗▄▄▄▖▗▄▄▄▖ ▗▄▄▖▗▖ ▗▖▗▄▄▖  ▗▄▖  ▗▄▄▖ ▗▄▖ ▗▄▄▄▖ ▗▄▄▖\n" +
                        "       ▐▌   ▐▌ ▐▌▐▛▚▖▐▌▐▌     █  ▐▌   ▐▌ ▐▌▐▌ ▐▌▐▌ ▐▌▐▌   ▐▌ ▐▌▐▌   ▐▌   \n" +
                        "       ▐▌   ▐▌ ▐▌▐▌ ▝▜▌▐▛▀▀▘  █  ▐▌▝▜▌▐▌ ▐▌▐▛▀▚▖▐▛▀▜▌▐▌   ▐▌ ▐▌▐▛▀▀▘ ▝▀▚▖\n" +
                        "       ▝▚▄▄▖▝▚▄▞▘▐▌  ▐▌▐▌   ▗▄█▄▖▝▚▄▞▘▝▚▄▞▘▐▌ ▐▌▐▌ ▐▌▝▚▄▄▖▝▚▄▞▘▐▙▄▄▖▗▄▄▞▘\n\n\n"
                );
                
                break; 
            case 5:
                Console.println("\n\n" +
                        espacos + "\t  ▗▖ ▗▖▗▄▄▄▖ ▗▄▄▖▗▄▄▄▖ ▗▄▖ ▗▄▄▖ ▗▄▄▄▖ ▗▄▄▖ ▗▄▖ \n" +
                        espacos + "\t  ▐▌ ▐▌  █  ▐▌     █  ▐▌ ▐▌▐▌ ▐▌  █  ▐▌   ▐▌ ▐▌\n" +
                        espacos + "\t  ▐▛▀▜▌  █   ▝▀▚▖  █  ▐▌ ▐▌▐▛▀▚▖  █  ▐▌   ▐▌ ▐▌\n" +
                        espacos + "\t  ▐▌ ▐▌▗▄█▄▖▗▄▄▞▘  █  ▝▚▄▞▘▐▌ ▐▌▗▄█▄▖▝▚▄▄▖▝▚▄▞▘\n\n\n"
                );
                
                break;
            case 6:
                Console.println("\n\n" +
                        espacos + "░██    ░██ ░██   ░██                        ░██           \n" +
                        espacos + "░██    ░██       ░██                                      \n" +
                        espacos + "░██    ░██ ░██░████████  ░███████  ░██░████ ░██ ░██████   \n" +
                        espacos + "░██    ░██ ░██   ░██    ░██    ░██ ░███     ░██      ░██  \n" +
                        espacos + " ░██  ░██  ░██   ░██    ░██    ░██ ░██      ░██ ░███████  \n" +
                        espacos + "  ░██░██   ░██   ░██    ░██    ░██ ░██      ░██░██   ░██  \n" +
                        espacos + "   ░███    ░██    ░████  ░███████  ░██      ░██ ░█████░██ \n\n\n"
                );
                
                break;
            case 7:
                Console.println("\n\n" +
                        espacos + "\t\t   ▗▄▄▖  ▗▄▖ ▗▖ ▗▖ ▗▄▄▖ ▗▄▖ \n" +
                        espacos + "\t\t   ▐▌ ▐▌▐▌ ▐▌▐▌ ▐▌▐▌   ▐▌ ▐▌\n" +
                        espacos + "\t\t   ▐▛▀▘ ▐▛▀▜▌▐▌ ▐▌ ▝▀▚▖▐▛▀▜▌\n" +
                        espacos + "\t\t   ▐▌   ▐▌ ▐▌▝▚▄▞▘▗▄▄▞▘▐▌ ▐▌\n"
                );
                
                break;
            case 8:
                Console.println("\n\n" +
                        espacos + "\t\t  ▗▄▄▖ ▗▄▖ ▗▖  ▗▖  ▗▖ ▗▄▖ ▗▄▄▖ \n" +
                        espacos + "\t\t ▐▌   ▐▌ ▐▌▐▌  ▐▌  ▐▌▐▌ ▐▌▐▌ ▐▌\n" +
                        espacos + "\t\t  ▝▀▚▖▐▛▀▜▌▐▌  ▐▌  ▐▌▐▛▀▜▌▐▛▀▚▖\n" +
                        espacos + "\t\t ▗▄▄▞▘▐▌ ▐▌▐▙▄▄▖▝▚▞▘ ▐▌ ▐▌▐▌ ▐▌\n\n\n"
                );
                
                break;
        }
    }
    
    public void menuIniciarJogo() {
        int jogadorVez = 1;
        
        String cor = this.corDoJogador;        
        
        JogoDeDamas partida;
        
        if (this.novoJogo == -1) {
            // inicia partida
            partida = new JogoDeDamas();
        } else {
            // inicia partida salva
            Stack<int[][]> jogoSalvos = this.memoria.getJogoSalvo();
            
            if (jogoSalvos.size() % 2 == 1) { 
                jogadorVez = 2;
                
                cor = this.corDoAdversario;
            }
            partida = new JogoDeDamas(jogoSalvos.peek());
        }
        
        // cria peças do menuIniciarJogo
        Elemento jogador = new Elemento(this.corDoJogador, this.corDaCasa, this.tipoDoJogador);
        Elemento adversario = new Elemento(this.corDoAdversario, this.corDaCasa, this.tipoDoAdversario);
        
        // cria tabuleiro da partida
        TabuleiroDeDamas tabuleiroDoJogo = new TabuleiroDeDamas(this.corDaCasa, jogador, adversario);
        
        // coloca peças no tabuleiro
        tabuleiroDoJogo.preencheTabuleiro(partida.getTabuleiroJogo());
        
        int vencedor = -1;
        
        int[] posicaoInicial = {0, 0, -1};
        int[] posicaoAtual = posicaoInicial.clone();
        int[] posicaoDestino = posicaoInicial.clone();
        int elemento;
        
        //loop do menuIniciarJogo    
        while(true){
            // escolhe peça que será movida
            Console.limpaTela();
            
            // coloca marcador no tabuleiro
            tabuleiroDoJogo.colocaCarta(posicaoAtual[0], posicaoAtual[1], marcador(jogadorVez));
            
            Console.println(tabuleiroDoJogo);
            
            // tira marcador do tabuleiro
            tabuleiroDoJogo.pegaCarta(posicaoAtual[0], posicaoAtual[1]);
            
            // indica escolha inválida do jogador.
            escolhaInvalidaNoIniciarJogo(posicaoAtual);
            
            Console.println("Jogador " + jogadorVez + " com a cor " + cor + " digite:\n"
                + "e - para escolher o elemento na posição atual\n"
                + "p - para pausar\n"
                + "q - para sair\n"
                + "w, a, s, d  - para se mover pelo tabuleiro\n"
                + "ENTER - para confirmar escolha.");
            
            posicaoAtual = Movimentador.escolhePosicao(posicaoAtual, 8);
            
            if (posicaoAtual[2] == 2) {
                // pausa o jogo
                menuDePausa(posicaoAtual);
            }
            
            if (posicaoAtual[2] == 0) {
                // sai do menuIniciarJogo
                reiniciaMenu();
                
                break;
            }
            
            if (posicaoAtual[2] == 1) {
                if (partida.verificaEscolha(posicaoAtual, jogadorVez)) {
                    posicaoDestino[0] = posicaoAtual[0];
                    posicaoDestino[1] = posicaoAtual[1];
                    
                    while (true) {
                        // escolhe nova posição da peça escolhida
                        
                        Console.limpaTela();
                        
                        // coloca marcador destino no tabuleiro
                        tabuleiroDoJogo.colocaCarta(posicaoDestino[0], posicaoDestino[1], marcador(jogadorVez));
                        tabuleiroDoJogo.viraCarta(posicaoDestino[0], posicaoDestino[1]);
                        
                        Console.println(tabuleiroDoJogo);
                        
                        // tira marcador destino do tabuleiro
                        tabuleiroDoJogo.viraCarta(posicaoDestino[0], posicaoDestino[1]);
                        tabuleiroDoJogo.pegaCarta(posicaoDestino[0], posicaoDestino[1]);
                        
                        // indica escolha inválida do jogador.
                        escolhaInvalidaNoIniciarJogo(posicaoDestino);
                        
                        Console.println("Jogador " + jogadorVez + " com a cor " + cor + " digite:\n"
                            + "e - para escolher nova posicao do elemento\n"
                            + "p - para pausar\n"
                            + "r - para retornar\n"
                            + "w, a, s, d  - para se mover pelo tabuleiro\n"
                            + "ENTER - para confirmar escolha.");
                        
                        posicaoDestino = Movimentador.escolhePosicao(posicaoDestino, 8);
                        
                        if (posicaoDestino[2] == 2) {
                            // pausa o jogo
                            menuDePausa(posicaoDestino);
                        }
                        
                        if (posicaoDestino[2] == 0) {
                            // retorna pra escolha da peça
                            break;
                        }
                        
                        if (posicaoDestino[2] == 1) {
                            // atualiza o frontend do tabuleiro
                            elemento = partida.getTabuleiroJogo()[posicaoAtual[0]][posicaoAtual[1]];

                            if (partida.movimentaElemento(posicaoAtual, posicaoDestino, elemento)) {

                                tabuleiroDoJogo.preencheTabuleiro(partida.getTabuleiroJogo());

                                this.memoria.salvaPartida(partida.getTabuleiroJogo());

                                // muda o jogador
                                if (jogadorVez == 1) { 
                                    jogadorVez = 2;
                                
                                    cor = this.corDoAdversario;
                                } else{
                                    jogadorVez = 1;
                                    
                                    cor = this.corDoJogador;
                                }
                                
                                // retorna para a posicação inicial
                                posicaoAtual[2] = -1;
                                posicaoDestino [2] = -1;

                                break;
                            } else {
                                // destino inválido
                                posicaoDestino[2] = -2;
                            }
                        }
                    }

                } else {
                    // posição inválida
                    posicaoAtual[2] = -2;
                }
            }

            // verifica vencedor
            vencedor = partida.verificaVitoria();

            if (vencedor > 0) {
                if (jogadorVez == 1) 
                    jogadorVez = 2;
                else
                    jogadorVez = 1;
                
                this.memoria.escreveHistorico(jogadorVez);
                
                vitoria(jogadorVez);
                
                break;
            }
        }
    }
    
    private void escolhaInvalidaNoIniciarJogo(int[] posicao) {
        // indica escolha inválida do jogador.
        try{
            if (posicao[2] == -2)
                throw new IllegalArgumentException("Escolha invalida.");
        }catch(IllegalArgumentException ex) {
            Console.println("Escolha invalida. Tente Novamente.");
            
            // retorna pra posição neutra
            posicao[2] = -1;
        }
    }
    
    private Elemento marcador(int jogador) {
        // cria o marcador e coloca a cor apropriada nele
        String[] marcas = Elemento.tipoDeElemento(3);
        Elemento marcador;
        
        if (jogador == 1)
            marcador = new Elemento(this.corDoJogador, this.corDaCasa, marcas);
        else
            marcador = new Elemento(this.corDoAdversario, this.corDaCasa, marcas);
        
        return marcador;
    }
    
    private void menuCarregarJogo() {
        // usado no menu principal
        // carrega jogos salvos na pasta save
        String espacos = "\t\t  ";
        
        String nomeSave;
        
        String entrada;
        int opcao;
        
        // cria array de de arquivos contidos no diretório save
        File[] arquivos = this.memoria.carregaArquivos();
        
        while(true) {
            Console.limpaTela();
            
            titulo(3);
            
            Console.println(espacos + "Digite o número do save que deseja carregar:\n");
            
            int i = 0;
        
            for (File arquivo : arquivos)
                if (arquivo.isFile()) 
                    System.out.println(espacos + i++ + " - Save: " + arquivo.getName());
            
            Console.println("\n\n\n" +
                    espacos + "\t  v   - para voltar ao menu.\n" +
                    espacos + "\tENTER - para confirmar escolha.");
                    
            
            try {
                entrada = Console.input();
                
                if ("v".equals(entrada))
                    return;
                
                opcao = Integer.valueOf(entrada);
                
                
                if (opcao >= arquivos.length || opcao < 0)
                    throw new IllegalArgumentException(espacos + "Escolha inválida, entrada fora do limite.");
                
                // carrega memória
                nomeSave = arquivos[opcao].getName();
                
                this.memoria.lePartidaSava(nomeSave.substring(0, nomeSave.length() - 5));

                break;
                
            } catch (NumberFormatException ex) {
                // erro para o caso de não int na entrada
                System.out.println(espacos + "Escolha inválida, apenas números são aceitos.\n");
                
                Console.input(espacos + "\t    ENTER - para continuar.\n");
                
            } catch (IllegalArgumentException ex) {
                // erro de entrada maior que o número de saves
                System.out.println(espacos + "Escolha inválida, save não existe.\n");
                
                Console.input(espacos + "\t    ENTER - para continuar.\n");
            }
        }
        
        this.novoJogo = 1;
        
        menuIniciarJogo();
    }
    
    private void menuConfiguracoes() {
        // modifica elementos do jogo
        String espacos = "\t  ";
        
        int novaCorDaCasa = -1;
        int jogador = -1;
        int tipoDeElemento = -1;
        int cor = -1;
        
        int inicio = -1;
        
        int i = 0;
        
        while (true) {
            Console.limpaTela();
            
            titulo(4);
            
            // cria lista de cores
            String[] arrayCores = {"VERMELHO", "VERDE", "ROXO", "ROSA", "PRETO", "CINZA", "CIANO", "BRANCO", "BEGE", "AZUL", "AMARELO"};
            LinkedList<String> linkedListCores = new LinkedList<String>(Arrays.asList(arrayCores));

            // remove elementos usados
            linkedListCores.remove(this.corDaCasa);
            linkedListCores.remove(this.corDoJogador);
            linkedListCores.remove(this.corDoAdversario);
            
            if (novaCorDaCasa < 0){
                // seleciona a cor da casa
                
                linkedListCores.remove("BRANCO");
                
                Console.println(
                        espacos + "        Digite o número da cor da casa do tabuleiro:\n");
                
                for (String corNaLista : linkedListCores) {
                    Console.println(espacos + "           " + i++ + " - para a cor " + corNaLista);
                }
                
                // printa apenas cores não usadas
                Console.println(
                        espacos + "           i - para voltar ao início das configuracões\n" + 
                        espacos + "           v - para voltar ao menu.\n\n" +
                        espacos + "             ENTER - para confirmar escolha.");
                
                novaCorDaCasa = escolhaNoConfiguracoes(i - 1);
                
                i = 0;
                
                // modifica a cor da casa selecionada
                if (novaCorDaCasa > 0)
                    this.corDaCasa = linkedListCores.get(novaCorDaCasa);
                
            } else if (jogador < 0) {
                // seleciona o jogador que receberá as alterações
                Console.println(
                        espacos + "     Digite o número do jogador que deseja configurar:\n\n" +
                        espacos + "           0 - para o jogador 1\n" +
                        espacos + "           1 - para o jogador 2\n" +
                        espacos + "           i - para voltar ao início\n" + 
                        espacos + "           v - para voltar ao menu.\n\n" +
                        espacos + "             ENTER - para confirmar escolha.");
                
                jogador = escolhaNoConfiguracoes(1);
                
            } else if (tipoDeElemento < 0){
                // seleciona o tipo de peça
                Console.println(
                        espacos + "       Digite o número do tipo peça do jogador " + (jogador + 1) + ":\n\n" +
                        espacos + "           0 - para o peça ✦\n" +
                        espacos + "           1 - para o peça *\n" +
                        espacos + "           2 - para o peça +\n" +
                        espacos + "           i - para voltar ao início\n" + 
                        espacos + "           v - para voltar ao menu.\n\n" +
                        espacos + "             ENTER - para confirmar escolha.\n");
                
                tipoDeElemento = escolhaNoConfiguracoes(2);
                
                // modifica a peça do jogador selecionado
                if (jogador == 0 && tipoDeElemento > 0)
                    this.tipoDoJogador = Elemento.tipoDeElemento(tipoDeElemento);
                else if (jogador == 1 && tipoDeElemento > 0)
                    this.tipoDoAdversario = Elemento.tipoDeElemento(tipoDeElemento);
                
            } else if (cor < 0){
                // seleciona a cor da peça
                Console.println(
                        espacos + "        Digite o número da cor da peça do jogador " + (jogador + 1) + ":\n");
                
                for (String corNaLista : linkedListCores) {
                    Console.println(espacos + "           " + i++ + " - para a cor " + corNaLista);
                }
                
                // printa apenas cores não usadas
                Console.println(
                        espacos + "           i - para voltar ao início\n" + 
                        espacos + "           v - para voltar ao menu.\n\n" +
                        espacos + "             ENTER - para confirmar escolha.");
                
                cor = escolhaNoConfiguracoes(i - 1);
                
                i = 0;
                
                // modifica a cor da peça do jogador selecionado
                if (jogador == 0 && cor > 0)
                    this.corDoJogador = linkedListCores.get(cor);
                else if (jogador == 1 && cor > 0)
                    this.corDoAdversario = linkedListCores.get(cor);
                
            } else if (jogador > -1 && tipoDeElemento > -1 && cor > -1) {
                // retorna ao início das configurações
                Console.println(
                        espacos + "               i - para escolher jogador novamente\n" + 
                        espacos + "               v - para voltar ao menu.\n\n" +
                        espacos + "             ENTER - para confirmar escolha.\n"
                );
                
                inicio = escolhaNoConfiguracoes(-1);
            }
            
            // zera as opcões da configuração
            if (jogador == -3 || tipoDeElemento == -3 || cor == -3 || novaCorDaCasa == -3 || inicio == -3) {
                    novaCorDaCasa = -1;
                    jogador = -1;
                    tipoDeElemento = -1;
                    cor = -1;
                    inicio = -1;
            }
            
            // retorna ao menu
            if (jogador == -2 || tipoDeElemento == -2 || cor == -2 || novaCorDaCasa == -2 || inicio == -2) 
                return;
        }
    
    }
    
    private int escolhaNoConfiguracoes(int limite) {
        // trada entrada para configurações
        String espacos = "\t\t  ";
        
        String entrada;
        int opcao;
        
        try {
                entrada = Console.input();
                // retorna para o início das configurações
                if ("i".equals(entrada))
                    return -3;
                // retorna para o menu principal
                if ("v".equals(entrada))
                    return -2;
                
                opcao = Integer.valueOf(entrada);
                
                
                if (opcao > limite || opcao < 0)
                    throw new IllegalArgumentException(espacos + "Escolha inválida, int fora do limite.");
                
                return opcao;
            } catch (NumberFormatException ex) {
                // erro para o caso de não int na entrada
                System.out.println(espacos + "Escolha inválida, apenas números são aceitos.\n");
                
                Console.input(espacos + "\t    ENTER - para continuar.\n");
                
            } catch (IllegalArgumentException ex) {
                // erro de entrada maior que o número de saves
                System.out.println(espacos + "    Escolha inválida, opção não existe.\n");
                
                Console.input(espacos + "\t    ENTER - para continuar.\n");
            }
        
        return -1;
    }
    
    private void menuHistoricoDePartidas() {
        // lê historico
        String espacos = "\t\t      ";
        
        titulo(5);
        
        // cria o historico
        this.memoria.leHistorico("historico");
        String[] dataVitoria;
        
        int i = 0;
        
        for (String vitoria : this.memoria.getHistorico()) {
            dataVitoria = vitoria.split(";");
            
            Console.println(
                    espacos + i++ + ".\n" +
                    espacos + "  save  : " + dataVitoria[0] + "\n" + 
                    espacos + "vencedor: jogador " + dataVitoria[1] + "\n" + 
                    espacos + "  data  : " + dataVitoria[2] + "\n\n"
            );
        }
        
                    
        Console.input("\n\t\t\t      ENTER - para voltar.\n");
    
    }
    
    private void menuVerRegras() {
        String espacos = "\t\t\t\t";
        
        titulo(1);
        
        Console.println("\n\n" +
                "\t   Damas é um jogo de tabuleiro estratégico para dois jogadores,\n" +
                "\t       onde se busca capturar todas as peças do adversário." 
        );
        
        Console.println("\n\n" +
                espacos + "       ✦✦✦   \n" +
                espacos + "     ✦✦✦✦✦✦✦ \n" +
                espacos + "     ✦✦✦✦✦✦✦ \n" +
                espacos + "       ✦✦✦   \n"
        );
        
        Console.println(
                "       A peça se move uma casa de cada vez na diagonal pelas casas coloridas.\n" +
                "         Uma  peça pode capturar outra do oponente saltando sobre ela e\n" +
                " pousando  na casa vazia atrás da peça capturada, movendo-se sempre na diagonal." 
        );
        
        Console.println("\n\n" +
                espacos + "        ✦    \n" +
                espacos + "      qoOop  \n" +
                espacos + "      (===)  \n" +
                espacos + "      \"\"\"\"\"  \n"
        );
        
        Console.println(
                "           Quando  uma peça chega à última linha do lado do oponente,\n" + 
                "         ela é promovida a dama, podendo se mover livremente em qualquer\n" +
                "     número de casas na diagonal a partir do turno seguinte a sua promoção.\n"+
                "     A rainha pode capturar outro elemendo do oponente saltando sobre ele e\n" +
                "           pousando em qualquer casa vazia atrás do elemendo capturado,\n" +
                "                          movendo-se sempre na diagonal." 
        );
        
        
        Console.input("\n\n\n\t\t\t      ENTER - para voltar.\n");
    }
    
    private void menuCreditos() {
        String espacos = "\t\t";
        
        titulo(2);
        
        Console.println(
                "\n\n\n\n" +
                espacos + "Projeto Final de Programação Orientada a Objetos\n" +
                espacos + " Jogo em console utilizando a micro-engine CCGM\n" +
                espacos + "       Professor Dsc. Gabriel de Carvalho\n\n" + 
                espacos + "            Projeto do jogo de Damas\n" +
                espacos + "        Aluno Dsc. Douglas C. de Carvalho\n\n" +
                espacos + "                   Versão 0.3"
            );
        
        Console.input("\n\n\n\t\t\t      ENTER - para voltar.\n");
    }
    
    private void reiniciaMenu() {
        // retorna os parametros do menu para o padrão
        this.novoJogo = -1;
        
        // inicia memória para indicar local da pasta save
        this.memoria = new Memoria();
    }

    private void vitoria(int vencedor) {
        String espacos = "\t\t\t";
        
        Console.limpaTela();
        
        titulo(6);
        
        Console.println(espacos + "   O jogador " + vencedor + " venceu a partida.");
    
        Console.input("\n\n\n\t\t\t      ENTER - para continuar.\n");
    }

    public void carregarMemoria(String nameSave) {
        // usado no argumento de comando
        this.novoJogo = 1;
        
        this.memoria.lePartidaSava(nameSave);
    }
    
    public void carregarHistorico(String nameHistorico) {
        this.memoria.leHistorico(nameHistorico);
    }

    public void setCorDaCasa(String corDaCasa) {
        this.corDaCasa = corDaCasa;
    }

    public void setCorDoJogador(String corDoJogador) {
        this.corDoJogador = corDoJogador;
    }

    public void setCorDoAdversario(String corDoAdversario) {
        this.corDoAdversario = corDoAdversario;
    }

    public void setTipoDoJogador(int tipo) {
        this.tipoDoJogador = Elemento.tipoDeElemento(tipo);
    }

    public void setTipoDoAdversario(int tipo) {
        this.tipoDoAdversario = Elemento.tipoDeElemento(tipo);;
    }

    public String getCorDaCasa() {
        return corDaCasa;
    }

    public String getCorDoJogador() {
        return corDoJogador;
    }

    public String getCorDoAdversario() {
        return corDoAdversario;
    }
}
