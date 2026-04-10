/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculatedemo;

/**
 *
 * @author Student
 */
import javax.swing.JOptionPane;
public class CalculateDemo {

    public static void main(String[] args) {
        String firstnum;
        String secondnum;
        double sum;
        double dif;
        double multiple;
        double div;
         firstnum = JOptionPane.showInputDialog(
                 null,
                 "Enter First number: ",
                 "First Number",
                 JOptionPane.INFORMATION_MESSAGE
         );
              double num1= Double.parseDouble(firstnum);
         secondnum = JOptionPane.showInputDialog(
                 null,
                 "Enter Second number: ",
                 "Second Number",
                 JOptionPane.INFORMATION_MESSAGE
         );
              double num2= Double.parseDouble(secondnum);
        sum = num1 + num2;
        JOptionPane.showMessageDialog(
                null, 
                "The sum of the two numbers is: "+
                        sum);
        dif = num1 - num2;
        JOptionPane.showMessageDialog(
                null, 
                "The dif of the two numbers is: "+
                        dif);
        multiple = num1 * num2;
        JOptionPane.showMessageDialog(
                null, 
                "The multiplication of the two numbers is: "+
                        multiple);
         div = num1 / num2;
        JOptionPane.showMessageDialog(
                null, 
                "The div of the two numbers is: "+
                        div);
        JOptionPane.showMessageDialog(
                null,
                "You Are Finally Done With Your Equation!"
        );
        
        
        
        
        
    }
}
