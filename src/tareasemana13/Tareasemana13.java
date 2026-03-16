/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareasemana13;
import java.util.Scanner;
/**
 *
 * @author Personal
 */
public class Tareasemana13 {

    private static String promedio;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

        String nombre;

        double n1, n2, n3;
        
@SuppressWarnings("LocalVariableHidesMemberVariable")
        String promedio;

        System.out.println("Ingrese nombre: ");

       nombre= sc.nextLine();

       System.out.println("Ingrese primer numero: ");

       n1= sc.nextDouble();

       System.out.println("Ingrese segundo numero: ");

       n2 = sc.nextDouble();

       System.out.println("Ingrese tercer numero: ");

       n3 = sc.nextDouble();
 
    }
    static void MostrarNombre (String nombre){
        System.out.println("estudiante: "+nombre);

    }
   static void MostrarNota(double n1,double n2,double n3){
    System.out.println(n1);
    System.out.println(n2);
    System.out.println(n3);

    }
   static double MostrarPromedio (double n1, double n2, double n3) {
            return (n1 + n2 + n3)/3;
}
 
}   
