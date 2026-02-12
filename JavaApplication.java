/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication;

import javax.swing.JOptionPane;


public class JavaApplication {

    public static void main(String[] args) {
        
        ejercicio4();
    }
    
    public static void ejercicio1() {
        int n1 = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero (debe ser entero) "));
        int n2 = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero"));
        int n3 = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero"));
        int n4 = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero"));
        int n5 = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero"));

        JOptionPane.showMessageDialog(null, "el promedio es " + (n1 + n2 + n3 + n4 + n5) / 5);
    }
    
    public static void ejercicio2() {
        
        float m1 = Float.parseFloat(JOptionPane.showInputDialog("Escriba su nota de parciales")); 
        float m2 = Float.parseFloat(JOptionPane.showInputDialog("Escriba su nota de quizes"));
        float m3 = Float.parseFloat(JOptionPane.showInputDialog("Escriba su nota de trabajo final"));
        
        JOptionPane.showMessageDialog(null, "el valor final de la materia es " + ((m1 * 0.55 )+ (m2 * 0.30)+ (m3 * 0.15)));
        
    }
    
    public static void ejercicio3() {
        
        String nombre = JOptionPane.showInputDialog("Escriba el nombre del empleado");
        float horas = Float.parseFloat(JOptionPane.showInputDialog("Escriba las horas trabajadas"));
        float valorh = Float.parseFloat(JOptionPane.showInputDialog("Escriba el valor de la hora trabajada"));
        
        JOptionPane.showMessageDialog(null, "El empleado  " + nombre + " tiene un sueldo de: " + (valorh * horas));
        
    }
    
    public static void ejercicio4() {
        
        float x1 = Float.parseFloat(JOptionPane.showInputDialog("Digite un numero: ")) ; 
        if (x1 % 2 == 0){
            
        JOptionPane.showMessageDialog(null, "El numero " + x1 + " es par" );
        }else {
            JOptionPane.showMessageDialog(null, "El numero " + x1 + " es impar" );
        }
    }
    
    public static void ejercicio5() {
        int b1 = Integer.parseInt(JOptionPane.showInputDialog("ingrese un numero"));
        int b2 = Integer.parseInt(JOptionPane.showInputDialog("ingrese un numero"));
        int b3 = Integer.parseInt(JOptionPane.showInputDialog("ingrese un numero"));

    if (b1 == b2 + b3) {JOptionPane.showInputMessageDialog(null, 
            "el numero " + b1 + " es el resultado de la suma de " + b2 + " y " + b3);

    } else if (b2 == b1 + b3) {JOptionPane.showInputMessageDialog(null, 
            "el numero " + b2 + " es el resultadp de la suma de " + b1 + " y " + b3);

    } else if (b3 == b1 + b2) {JOptionPane.showInputMessageDialog(null, 
            "el numero " + b3 + " es el resultadp de la suma de " + b1 + " y " + b2);

    } else { JOptionPane.showInputMessageDialog(null, "Ninguno de los números es la suma de los otros dos.");
    }   
    
