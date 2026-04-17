/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;

import console.Console;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

/**
 *
 * @author douglas
 */
public class Memoria {
    private String nomeDoArquivo;
    private Stack<int[][]> jogoSalvo;
    private Stack<String> historico;

    public Memoria() {
        // cria nome com a data
        this.nomeDoArquivo = LocalDateTime.now().toString();
        
        jogoSalvo = new Stack<int[][]>();
    }
    
    public boolean salvaPartida(int[][] tabuleiroDoJogo) {
        File saveName = new File(criaDiretorio() + File.separator + this.nomeDoArquivo + ".save");
        boolean arquivoExiste = true;
        
        // verifica existencia do arquivo
        if (!saveName.exists())
            arquivoExiste = false;
        
        // salva tabuleiro
        try (FileWriter fw = new FileWriter(saveName, arquivoExiste)) {
                if (this.jogoSalvo.size() > 0) 
                    fw.write("\n");
            
                for (int[] linha : tabuleiroDoJogo) {
                    for (int elemento : linha)
                        fw.write(Integer.toString(elemento));
                    fw.write("\n");
                }
            } catch (IOException ex){
                System.out.println("\n\t\t\t  Erro ao criar o arquivo.\n");
            
                Console.input("\t\t\t      ENTER - para continuar.\n");

                return false;
            }
        
        this.jogoSalvo.add(tabuleiroDoJogo);
        
        return true;
    }
    
    private static String criaDiretorio() {
        // cria o diretorio se ele não existir, se não retorna o diretório padrão
        File saveDiretorio = new File("." + File.separator + "save");
         
        if (!saveDiretorio.exists()) 
            System.out.println(saveDiretorio.mkdirs());
         
        return saveDiretorio.getPath();
    }
    
    public void lePartidaSava (String nomeDoNovoArquivo){
        File saveName = new File(criaDiretorio() + File.separator + nomeDoNovoArquivo + ".save");
        
        // limpa o stack que armazena os tabuleiros do save
        this.jogoSalvo.clear();
        int[][] tabuleiro = new int[8][8];
        
        String linhaLida;
        int linha = 0;
        int coluna = 0;
        
        try (Scanner linhaDoSave = new Scanner(saveName)) {
            while (linhaDoSave.hasNext()) {
                linhaLida = linhaDoSave.nextLine();
                
                // preenche matrix tabuleiro
                if (linhaLida.length() > 0) {
                    for (char elemento : linhaLida.toCharArray()) 
                        tabuleiro[linha][coluna++] = elemento - '0';
                    
                    linha++;
                    coluna = 0;
                } else {
                    jogoSalvo.add(tabuleiro);
                    
                    linha = 0;
                }
            }
        
        } catch (FileNotFoundException ex) {
            System.out.println("Arquivo de save nao encontrado.");
            
            Console.saiDoPrograma();
        }
        
        this.jogoSalvo.add(tabuleiro);
        
        this.nomeDoArquivo = nomeDoNovoArquivo;
    }
    
    public boolean carregaPartida (String nomeDoNovoArquivo){
        // usado no menu de pausa carrega partida
        File saveName = new File(criaDiretorio() + File.separator + nomeDoNovoArquivo + ".save");
        
        // limpa o stack que armazena os tabuleiros do save
        this.jogoSalvo.clear();
        int[][] tabuleiro = new int[8][8];
        
        String linhaLida;
        int linha = 0;
        int coluna = 0;
        
        try (Scanner linhaDoSave = new Scanner(saveName)) {
            while (linhaDoSave.hasNext()) {
                linhaLida = linhaDoSave.nextLine();
                
                // preenche matrix tabuleiro
                if (linhaLida.length() > 0) {
                    for (char elemento : linhaLida.toCharArray()) 
                        tabuleiro[linha][coluna++] = elemento - '0';
                    
                    linha++;
                    coluna = 0;
                } else {
                    jogoSalvo.add(tabuleiro);
                    
                    linha = 0;
                }
            }
        
        } catch (FileNotFoundException ex) {
            System.out.println("\n\t\t\t  Arquivo de save nao encontrado.\n");
            
            Console.input("\t\t\t      ENTER - para continuar.\n");
            
            return false;
        }
        
        // atualiza memoria
        jogoSalvo.add(tabuleiro);
        
        this.nomeDoArquivo = nomeDoNovoArquivo;
        
        return true;
    }
    
    public File[] carregaArquivos() {
        //lê arquivos em um diretório
        File saveDiretorio = new File("." + File.separator + "save");
        
        File[] arquivos = saveDiretorio.listFiles();
        
        if (arquivos != null)
            Arrays.sort(arquivos);
                    
        return arquivos;
    }

    public void escreveHistorico(int vencedor) {
        File historicoName = new File("historico");

        boolean arquivoExiste = true;
       
        // verifica existencia do historico
        if (!historicoName.exists())
            arquivoExiste = false;
        
        // escreve no historico
        try (FileWriter fw = new FileWriter(historicoName, arquivoExiste)) {
            fw.write(this.nomeDoArquivo + ";" + vencedor + ";" + LocalDateTime.now().toString());
                
        } catch (IOException ex){
            System.out.println("Erro ao criar o historico.");
        }
    }
    
    public void leHistorico (String nomeHistorico) {
        File historicoName = new File(nomeHistorico);
        
        this.historico = new Stack<String>();
        
        try (Scanner linhaDoSave = new Scanner(historicoName)) {
            while (linhaDoSave.hasNext()) 
                this.historico.add(linhaDoSave.nextLine());
                
        } catch (FileNotFoundException ex) {
            System.out.println("Arquivo de historico nao encontrado.");
            
            System.exit(0);
        }
    }
    
    public Stack<int[][]> getJogoSalvo() {
        return jogoSalvo;
    }

    public Stack<String> getHistorico() {
        return historico;
    }

    public void setNomeDoArquivo(String nomeDoArquivo) {
        this.nomeDoArquivo = nomeDoArquivo;
    }

    public void limpaJogoSalvo() {
        // limpa o stack que armazena os tabuleiros do save
        this.jogoSalvo.clear();
    }
}
