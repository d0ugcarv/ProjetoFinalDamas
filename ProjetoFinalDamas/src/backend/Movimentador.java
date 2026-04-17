/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;

import console.Console;

/**
 *
 * @author douglas
 */
public class Movimentador {

    public static int[] escolhePosicao(int[] posicaoAtual, int tamanho) {
        String entrada;
        int linhaInicial = posicaoAtual[0];
        int colunaInicial = posicaoAtual[1];
        
        entrada = Console.input("Posição atual : (" + colunaInicial + "," + linhaInicial + ")");

        if(entrada.equalsIgnoreCase("q") || entrada.equalsIgnoreCase("r"))
            posicaoAtual[2] = 0;
                    
        if (entrada.equalsIgnoreCase("e")) 
            posicaoAtual[2] = 1;
        
        if(entrada.equalsIgnoreCase("p"))
            posicaoAtual[2] = 2;

        if(entrada.equalsIgnoreCase("w")){
            linhaInicial--;

            if (linhaInicial < 0) 
                linhaInicial = tamanho - 1;
        }

        if(entrada.equalsIgnoreCase("s")){
            linhaInicial++;

            if (linhaInicial == tamanho) 
                linhaInicial = 0;
        }

        if(entrada.equalsIgnoreCase("a")){
            colunaInicial--;

            if (colunaInicial < 0) 
                colunaInicial = tamanho - 1;
        }

        if(entrada.equalsIgnoreCase("d")){
            colunaInicial++;

            if (colunaInicial == tamanho) 
                colunaInicial = 0;
        }
        
        posicaoAtual[0] = linhaInicial;
        posicaoAtual[1] = colunaInicial;
        
        return posicaoAtual;
    }
}