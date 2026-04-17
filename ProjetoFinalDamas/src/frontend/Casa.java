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
public class Casa extends Carta{
    public Casa(String corDaFrente, String corDasCostas) {
        super(new StringColorida(
                "         \n" +
                "         \n" +
                "         \n" +
                "         \n"  , corDaFrente, true),
              new StringColorida(
                "         \n" +
                "         \n" +
                "         \n" +
                "         \n"  , corDasCostas, true));
    }
}
