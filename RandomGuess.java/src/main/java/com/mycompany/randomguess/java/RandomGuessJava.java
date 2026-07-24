/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.randomguess.java;
import javax.swing.JOptionPane;

/**
 *
 * @author Adela
 */
public class RandomGuessJava {

    public static void main(String[] args) {
        int randomnumber1 = 1 + (int)(Math.random() * 10);
        int randomnumber2 = 1 + (int)(Math.random() * 10);
        //generates 2 numbers between 1 and 10
        JOptionPane.showMessageDialog(null,"Random number 1 :" + randomnumber1);
        JOptionPane.showMessageDialog(null,"Random number 2 :" + randomnumber2);
        //display first and second numbers
    }
}
