/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;

import java.util.Arrays;

/**
 *
 * @author douglas
 */
public class JogoDeDamas {
    private int[][] tabuleiroJogo;

    public JogoDeDamas() {
        this.tabuleiroJogo = new int[8][8];
        
        colocaCasasNoArray();
        colocaElementosNoArray();
    }

    public JogoDeDamas(int[][] tabuleiroJogo) {
        this.tabuleiroJogo = tabuleiroJogo;
    }
    
    private void colocaCasasNoArray() {
        // Coloca casas no array.
        
        boolean a, b;
        
        for (int linha = 0; linha < 4; linha++) {
            for (int coluna = 0; coluna < 8; coluna++) {
                a = (linha % 2) == 1;
                b = (coluna % 2) == 1;
                
                if (a ^ b) {
                    // Coloca casa preta na metade inferior do tabuleiro.
                    this.tabuleiroJogo[7 - linha][coluna] = 1;
                    
                    this.tabuleiroJogo[linha][coluna] = 0;
                }else {
                    // Coloca casa branca na metade superior do tabuleiro.
                    this.tabuleiroJogo[linha][coluna] = 1;
                    
                    this.tabuleiroJogo[7 - linha][coluna] = 0;
                }
                
            }
       }
    }
    
    private void colocaElementosNoArray() {
        // Coloca elementos no array.
        
        boolean a, b;
        
        for (int linha = 0; linha < 3; linha++) {
            for (int coluna = 0; coluna < 8; coluna++) {
                a = (linha % 2) == 1;
                b = (coluna % 2) == 1;
                
                if (a ^ b) {
                    // Coloca elementos do jogador na metade inferior do tabuleiro.
                    this.tabuleiroJogo[7 - linha][coluna] = 2;
                }else if (!a ^ b) {
                    // Coloca elementos do adversario na metade superior do tabuleiro.
                    this.tabuleiroJogo[linha][coluna] = 6;
                }
            }
       }
    }
    
    public boolean verificaEscolha(int[] posicao, int jogadorVez) {
        // verifica se a posicão é válida
        int linha = posicao[0];
        int coluna = posicao[1];
        
        int elemento = this.tabuleiroJogo[linha][coluna];
        
        // posição sem elemento
        if (this.tabuleiroJogo[linha][coluna] < 2)
            return false;
        
        // elemento invalido para o jogadorVez
        if (jogadorVez == 1 && (elemento == 6 || elemento == 7)) 
            return false;
        
        // elemento inválido para o adversario
        if (jogadorVez == 2 && (elemento == 2 || elemento == 3)) 
            return false;
        
        return true;
    }
    
    public boolean movimentaElemento(int[] posicaoAtual, int[] posicaoDestino, int elemento) {
        // movimenta elemento se possível
        int linha = posicaoAtual[0];
        int coluna = posicaoAtual[1];
        
        int linhaNova = posicaoDestino[0];
        int colunaNova = posicaoDestino[1];
        
        
        int linhaDistancia =  Math.abs(linhaNova - linha);
        int colunaDistancia = Math.abs(colunaNova - coluna);
        
        if (linhaDistancia != colunaDistancia)
            return false;
        
        int novaCasa = this.tabuleiroJogo[linhaNova][colunaNova];
        
        boolean peao = (elemento == 2 || elemento == 6);
        
        int obstaculo = 0;
        int obstaculoQuantidade = 0;
        int obstaculoDistancia = 0;
        
        if ((linhaNova > linha) && (colunaNova > coluna)) {
            for (int distancia = 1; distancia <= linhaDistancia; distancia++) {
                // coloca elemento na nova posição
                if ((distancia == linhaDistancia) && (novaCasa == 1)) {
                    this.tabuleiroJogo[linhaNova][colunaNova] = elemento;
                    
                    this.tabuleiroJogo[linha][coluna] = 1;
                    // remove elemento no caminho
                    if (obstaculoQuantidade == 1)    
                        this.tabuleiroJogo[linha + obstaculoDistancia][coluna + obstaculoDistancia] = 1;
                    
                    viraDama(posicaoDestino, elemento);
                    
                    return true;
                }
                
                if (this.tabuleiroJogo[linha + distancia][coluna + distancia] > 1) {
                    obstaculoQuantidade++;
                    
                    obstaculo = this.tabuleiroJogo[linha + distancia][coluna + distancia];
                    
                    obstaculoDistancia = distancia;
                }
                
                // verifica se peão quer mover mais de uma casa por vez
                if ((peao && (linhaDistancia > 2)) || (peao && (obstaculoQuantidade == 0)))
                    return false;
                
                if (obstaculoQuantidade > 1)
                    return false;
                // verifica se obstáculo é do mesmo jogador
                if (obstaculo == elemento || obstaculo == (elemento + 1)) 
                    return false;
            }
        } else if ((linhaNova > linha) && (colunaNova < coluna)) {
            for (int distancia = 1; distancia <= linhaDistancia; distancia++) {
                // coloca elemento na nova posição
                if ((distancia == linhaDistancia) && (novaCasa == 1)) {
                    this.tabuleiroJogo[linhaNova][colunaNova] = elemento;
                    
                    this.tabuleiroJogo[linha][coluna] = 1;
                    // remove elemento no caminho
                    if (obstaculoQuantidade == 1)    
                        this.tabuleiroJogo[linha + obstaculoDistancia][coluna - obstaculoDistancia] = 1;
                    
                    viraDama(posicaoDestino, elemento);
                    
                    return true;
                }
                
                if (this.tabuleiroJogo[linha + distancia][coluna - distancia] > 1) {
                    obstaculoQuantidade++;
                    
                    obstaculo = this.tabuleiroJogo[linha + distancia][coluna - distancia];
                    
                    obstaculoDistancia = distancia;
                }
                
                // verifica se peão quer mover mais de uma casa por vez
                if ((peao && (linhaDistancia > 2)) || (peao && (obstaculoQuantidade == 0)))
                    return false;
                
                if (obstaculoQuantidade > 1)
                    return false;
                // verifica se obstáculo é do mesmo jogador
                if (obstaculo == elemento || obstaculo == (elemento + 1)) 
                    return false;
            }
        } else if ((linhaNova < linha) && (colunaNova < coluna)) {
            for (int distancia = 1; distancia <= linhaDistancia; distancia++) {
                // coloca elemento na nova posição
                if ((distancia == linhaDistancia) && (novaCasa == 1)) {
                    this.tabuleiroJogo[linhaNova][colunaNova] = elemento;
                    
                    this.tabuleiroJogo[linha][coluna] = 1;
                    // remove elemento no caminho
                    if (obstaculoQuantidade == 1)    
                        this.tabuleiroJogo[linha - obstaculoDistancia][coluna - obstaculoDistancia] = 1;
                    
                    viraDama(posicaoDestino, elemento);
                    
                    return true;
                }
                
                if (this.tabuleiroJogo[linha - distancia][coluna - distancia] > 1) {
                    obstaculoQuantidade++;
                    
                    obstaculo = this.tabuleiroJogo[linha - distancia][coluna - distancia];
                    
                    obstaculoDistancia = distancia;
                }
                
                // verifica se peão quer mover mais de uma casa por vez
                if ((peao && (linhaDistancia > 2)) || (peao && (obstaculoQuantidade == 0)))
                    return false;
                
                if (obstaculoQuantidade > 1)
                    return false;
                // verifica se obstáculo é do mesmo jogador
                if (obstaculo == elemento || obstaculo == (elemento + 1)) 
                    return false;
            }
        } else {
            for (int distancia = 1; distancia <= linhaDistancia; distancia++) {
                // coloca elemento na nova posição
                if ((distancia == linhaDistancia) && (novaCasa == 1)) {
                    this.tabuleiroJogo[linhaNova][colunaNova] = elemento;
                    
                    this.tabuleiroJogo[linha][coluna] = 1;
                    // remove elemento no caminho
                    if (obstaculoQuantidade == 1)    
                        this.tabuleiroJogo[linha - obstaculoDistancia][coluna + obstaculoDistancia] = 1;
                    
                    viraDama(posicaoDestino, elemento);
                    
                    return true;
                }
                
                if (this.tabuleiroJogo[linha - distancia][coluna + distancia] > 1) {
                    obstaculoQuantidade++;
                    
                    obstaculo = this.tabuleiroJogo[linha - distancia][coluna + distancia];
                    
                    obstaculoDistancia = distancia;
                }
                
                // verifica se peão quer mover mais de uma casa por vez
                if ((peao && (linhaDistancia > 2)) || (peao && (obstaculoQuantidade == 0)))
                    return false;
                
                if (obstaculoQuantidade > 1)
                    return false;
                
                // verifica se obstáculo é do mesmo jogador
                if ((obstaculo == elemento) || (obstaculo == (elemento + 1))) 
                    return false;
            }        
        }
        
        return false;
    }
    
    public int verificaVitoria() {
        int jogador = 0;
        int adversario = 0;
        
        int resultado = -1;
        
        for (int[] linha : tabuleiroJogo) {
            for (int i : linha) {
                if (i > 1 && i < 4) {
                    jogador++;
                }else if (i > 5 && i < 8)
                    adversario++;
            }
        }
        
        if (jogador < 1) {
            resultado = 2;
        } else if (adversario < 1)
            resultado = 1;
        
        return resultado;
    }
    
    private void viraDama(int[] posicaoDestino, int elemento) {
        if (posicaoDestino[0] == 0 && elemento == 2) {
            this.tabuleiroJogo[posicaoDestino[0]][posicaoDestino[1]] = 3;
        }
        
        if (posicaoDestino[0] == 7 && elemento == 6) {
            this.tabuleiroJogo[posicaoDestino[0]][posicaoDestino[1]] = 7;
        }
    }

    public int[][] getTabuleiroJogo() {
        return tabuleiroJogo;
    }
}