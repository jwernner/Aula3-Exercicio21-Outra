/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula3.exercicio21.outra;

import javax.swing.JOptionPane;

/**
 *
 * @author jwern
 */
public class Aula3Exercicio21Outra {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        for(int i=33; i<57;i++){

            if((i % 2) == 0){
                JOptionPane.showMessageDialog(null,"é par: " + i);
            }
        }
    }
    
}
