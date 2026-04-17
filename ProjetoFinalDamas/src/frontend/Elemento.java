/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package frontend;

import cores.StringColorida;
import mecanicas.Carta;

/**
 *
 * @author douglas
 */
public class Elemento extends Carta {
    public Elemento(String corDoElemento, String corDaCasa, String[] tipoDoELemento) {
        // arte retirada do site https://www.asciiart.eu/clothing-and-accessories/crowns
        super(
                new StringColorida(tipoDoELemento[0], corDoElemento, corDaCasa),
                new StringColorida(tipoDoELemento[1], corDoElemento, corDaCasa)
        );
        
    }
    
    public static String[] tipoDeElemento(int tipo) {
        String[] elemento = new String[2];
        
        String elementoLosango = 
               "   ✦✦✦   \n" +
               " ✦✦✦✦✦✦✦ \n" +
               " ✦✦✦✦✦✦✦ \n" +
               "   ✦✦✦   \n";
        String ELementoLosangoCostas = 
                "    ✦    \n" +
                "  qoOop  \n" +
                "  (===)  \n" +
                "  \"\"\"\"\"  \n";
        
        String elementoEstrela = 
               "   ***   \n" +
               " ******* \n" +
               " ******* \n" +
               "   ***   \n";
        String elementoCostasEstrela = 
                "    *    \n" +
                "  qoOop  \n" +
                "  (===)  \n" +
                "  \"\"\"\"\"  \n";
        
        String elementoCruz = 
               "   +++   \n" +
               " +++++++ \n" +
               " +++++++ \n" +
               "   +++   \n";
        String elementoCostasCruz = 
                "    +    \n" +
                "  qoOop  \n" +
                "  (===)  \n" +
                "  \"\"\"\"\"  \n";
        
        String elementoMarcador = 
               " #     # \n" +
               "  #   #  \n" +
               "  #   #  \n" +
               " #     # \n";
        String elementoCostasnMarcador = 
               "   ###   \n" +
               " #     # \n" +
               " #     # \n" +
               "   ###   \n";
        
        if(tipo == 0) {
            elemento[0] = elementoLosango;
            elemento[1] = elementoCostasEstrela;
        } else if(tipo == 1) {
            elemento[0] = elementoEstrela;
            elemento[1] = elementoCostasEstrela;
        } else if (tipo == 2) {
            elemento[0] = elementoCruz;
            elemento[1] = elementoCostasCruz;
        } else if (tipo == 3) {
            elemento[0] = elementoMarcador;
            elemento[1] = elementoCostasnMarcador;
        }
        
        return elemento;
    }
}
