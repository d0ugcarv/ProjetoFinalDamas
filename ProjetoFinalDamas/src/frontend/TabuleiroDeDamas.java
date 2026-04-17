/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package frontend;

import frontend.Casa;
import mecanicas.Tabuleiro;

/**
 *
 * @author douglas
 */
public class TabuleiroDeDamas extends Tabuleiro {
    String corDaCasa;
    Elemento jogador;
    Elemento adversario;
    
    public TabuleiroDeDamas(String corDaCasa, Elemento jogador, Elemento adversario) {
        super(8, 8, new Casa(corDaCasa, "BRANCO"));
        
        this.corDaCasa = corDaCasa;
        this.jogador = jogador;
        this.adversario = adversario;
        
        this.criaTabuleiro();
    }
    
   private void criaTabuleiro() {
       int start;
       // monta o tabuleiro
       for (int y = 0; y < 8; y++) {
            if (y % 2 == 1)
                start = 0;
            else 
                start = 1;
           
            for (int x = start; x < 8; x = x + 2) 
                this.getFundo(y, x).vira();
       }
       
   }

   public void preencheTabuleiro(int[][] tabuleiro) {
       // coloca peças no tabuleiro.
       
       esvaziaTabuleiro();
       
       // coloca as peças no tabuleiro
       for (int y = 0; y < 8; y++) {
            for (int x = 0; x < 8; x++){
                                
                switch (tabuleiro[y][x]) {
                    case 2:
                        this.colocaCarta(y, x, this.jogador.copia());
                        
                        break;
                    case 3:
                        this.colocaCarta(y, x, this.jogador.copia());
                        
                        this.viraCarta(y, x);
                        
                        break;
                    case 6:
                        this.colocaCarta(y, x, this.adversario.copia());
                        
                        break;
                    case 7:
                        this.colocaCarta(y, x, this.adversario.copia());
                        
                        this.viraCarta(y, x);
                        
                        break;
                }
            }
       }
   
   }
   
   private void esvaziaTabuleiro() {
       // tira todas as peças do tabuleiro.
       
       for (int y = 0; y < 8; y++) 
            for (int x = 0; x < 8; x++)
                if (this.pegaPilha(y, x).getTamanho() > 0) 
                    this.pegaCarta(y, x);
   }
}   
