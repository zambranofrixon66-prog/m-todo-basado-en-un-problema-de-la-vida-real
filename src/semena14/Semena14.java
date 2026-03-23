/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semena14;
  import java.util.Scanner;
/**
 *
 * @author USER
 */
public class Semena14 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // aquí va el código (Scanner, etc.
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese nota 1: ");
        double n1 = sc.nextDouble();

        System.out.print("Ingrese nota 2: ");
        double n2 = sc.nextDouble();

        System.out.print("Ingrese nota 3: ");
        double n3 = sc.nextDouble();

        double resultado = calcularPromedio(n1, n2, n3);

        System.out.println("El promedio es: " + resultado);
    }

    // ✅ FUNCIÓN (solo calcula)
    public static double calcularPromedio(double n1, double n2, double n3) {
        double promedio = (n1 + n2 + n3) / 3;
        return promedio;
    }
}