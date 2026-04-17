
import console.Console;
import frontend.Menu;
import java.util.Arrays;
import java.util.LinkedList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author douglas
 */
public class Main {
    
    public static void main(String[] args) {
        Menu menu = new Menu();
        
        String cor;
        int tipoDoJogador;
        
        // cria lista de cores
        String[] arrayCores = {"VERMELHO", "VERDE", "ROXO", "ROSA", "PRETO", "CINZA", "CIANO", "BRANCO", "BEGE", "AZUL", "AMARELO"};
        LinkedList<String> linkedListCores = new LinkedList<String>(Arrays.asList(arrayCores));

        if (args.length > 0) {
            for (String arg : args) {
                switch (arg) {
                    case "-jogar":

                        break;
                    case "-carregar":
                        try {

                            menu.carregarMemoria(args[Arrays.binarySearch(args, arg) + 1]);

                        } catch(ArrayIndexOutOfBoundsException ex) {
                            // indica ausência de argumento para carregar
                            Console.println(" Nome do save não encontrado.\n\n");

                            Console.saiDoPrograma();
                        }

                        break;
                    case "-gui":


                        break;
                    case "-historico":
                        try {

                            menu.carregarHistorico(args[Arrays.binarySearch(args, arg) + 1]);

                        } catch(ArrayIndexOutOfBoundsException ex) {
                            // indica ausência de argumento para historico
                            Console.println(" Nome do historico não encontrado.\n\n");

                            Console.saiDoPrograma();
                        }

                        break;
                    case "-cordacasa":
                        linkedListCores.remove("BRANCO");
                        
                        try {
                            cor = args[Arrays.binarySearch(args, arg) + 1].toUpperCase();
                            
                            if (!linkedListCores.contains(cor))
                                throw new IllegalArgumentException("Escolha invalida.");
                            
                            menu.setCorDaCasa(cor);
                            
                            // remove elementos usados
                            linkedListCores.remove(cor);

                        } catch(ArrayIndexOutOfBoundsException ex) {
                            // indica ausência de argumento para cor
                            Console.println("Nome da cor da casa não encontrado.\n\n");

                            Console.saiDoPrograma();
                        } catch(IllegalArgumentException ex) {
                            // cor inválida
                            Console.println("Escolha invalida de cor da casa");
                            
                            Console.saiDoPrograma();
                        }
            
                        break;
                    case "-cordojogador":
                        try {
                            cor = args[Arrays.binarySearch(args, arg) + 1].toUpperCase();
                            
                            if (!linkedListCores.contains(cor))
                                throw new IllegalArgumentException("Escolha invalida.");
                            
                            menu.setCorDoJogador(cor);
                            
                            // remove elementos usados
                            linkedListCores.remove(cor);

                        } catch(ArrayIndexOutOfBoundsException ex) {
                            // indica ausência de argumento para cor
                            Console.println("Nome da cor do jogador não encontrado.\n\n");

                            Console.saiDoPrograma();
                        } catch(IllegalArgumentException ex) {
                            // cor inválida
                            Console.println("Escolha invalida de cor do jogador");
                            
                            Console.saiDoPrograma();
                        }
                        
                        break;
                    case "-cordoadversario":
                        try {
                            cor = args[Arrays.binarySearch(args, arg) + 1].toUpperCase();
                            
                            if (!linkedListCores.contains(cor))
                                throw new IllegalArgumentException("Escolha invalida.");
                            
                            menu.setCorDoAdversario(cor);
                            
                            // remove elementos usados
                            linkedListCores.remove(cor);

                        } catch(ArrayIndexOutOfBoundsException ex) {
                            // indica ausência de argumento para cor
                            Console.println("Nome da cor do adversário não encontrado.\n\n");

                            Console.saiDoPrograma();
                        } catch(IllegalArgumentException ex) {
                            // cor inválida
                            Console.println("Escolha invalida de cor do adversário");
                            
                            Console.saiDoPrograma();
                        }
                        
                        break;
                    case "-tipodojogador":
                        try {
                            
                            tipoDoJogador = Integer.parseInt(args[Arrays.binarySearch(args, arg) + 1]);
                            
                            if (tipoDoJogador > 3 || tipoDoJogador < 0)
                                throw new IndexOutOfBoundsException("Escolha invalida.");
                                
                            menu.setTipoDoJogador(tipoDoJogador);

                        } catch(IndexOutOfBoundsException ex) {
                            // indica argumento fora do limite
                            Console.println("Argumento fora do limide.\n\n");

                            Console.saiDoPrograma();
                        } catch(NumberFormatException ex) {
                            Console.println("Escolha inválida, apenas números são aceitos.\n\n");

                            Console.saiDoPrograma();
                        }
                        
                        break;
                    case "-tipodoadversario":
                        try {
                            
                            tipoDoJogador = Integer.parseInt(args[Arrays.binarySearch(args, arg) + 1]);
                            
                            if (tipoDoJogador > 3 || tipoDoJogador < 0)
                                throw new IndexOutOfBoundsException("Escolha invalida.");
                                
                            menu.setTipoDoAdversario(tipoDoJogador);

                        } catch(IndexOutOfBoundsException ex) {
                            // indica argumento fora do limite
                            Console.println("Argumento fora do limide.\n\n");

                            Console.saiDoPrograma();
                        } catch(NumberFormatException ex) {
                            Console.println("Escolha inválida, apenas números são aceitos.\n\n");

                            Console.saiDoPrograma();
                        }
                        
                        break;
                }
                    
            }
            
            menu.menuIniciarJogo();
        }
        
        menu.menuPrincipal();
    }
}
