/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicioevaluadocuatrosemanadosmed;

/**
 *
 * @author carlo
 */
import java.util.Scanner;

public class EjercicioEvaluadoCuatroSemanaDosMED {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Ingrese su sueldo mensual: ");
        double sueldo = input.nextDouble();

        double isss = (sueldo > 1000.0) ? 30.00 : sueldo * 0.03;
        double afp = sueldo * 0.0725;
        double sueldoConDescuentos = sueldo - isss - afp;
        double renta = 0.0;
        double sueldoFinal;

        if (sueldoConDescuentos <= 550.00) {
            // Tramo I: Exento
            renta = 0.0;
            sueldoFinal = sueldoConDescuentos;
            System.out.println("Su sueldo no aplica a retención de Renta (Tramo Exento).");
            System.out.printf("ISSS descontado: $ %.2f%n", isss, "\n");
            System.out.printf("AFP descontado: $ %.2f%n", afp);
            System.out.printf("Su sueldo final con descuentos es: $ %.2f%n", sueldoFinal);
        } else if (sueldoConDescuentos <= 895.24) {
            // Tramo II
            renta = ((sueldoConDescuentos - 550.00) * 0.10) + 17.67;
            sueldoFinal = sueldoConDescuentos - renta;
            System.out.printf("ISSS descontado: $ %.2f%n", isss, "\n");
            System.out.printf("AFP descontado: $ %.2f%n", afp);
            System.out.printf("Descuento de Renta aplicado: $ %.2f%n", renta);
            System.out.printf("Su sueldo final es: $ %.2f%n", sueldoFinal);
        } else if (sueldoConDescuentos <= 2038.10) {
            // Tramo III
            renta = ((sueldoConDescuentos - 895.24) * 0.20) + 60.00;
            sueldoFinal = sueldoConDescuentos - renta;
            System.out.printf("ISSS descontado: $ %.2f%n", isss, "\n");
            System.out.printf("AFP descontado: $ %.2f%n", afp);
            System.out.printf("Descuento de Renta aplicado: $ %.2f%n", renta);
            System.out.printf("Su sueldo final es: $ %.2f%n", sueldoFinal);
        } else {
            // Tramo IV (Mayor a 2038.10)
            renta = ((sueldoConDescuentos - 2038.10) * 0.30) + 288.57;
            sueldoFinal = sueldoConDescuentos - renta;
            System.out.printf("ISSS descontado: $ %.2f%n", isss, "\n");
            System.out.printf("AFP descontado: $ %.2f%n", afp);
            System.out.printf("Descuento de Renta aplicado: $ %.2f%n", renta);
            System.out.printf("Su sueldo final es: $ %.2f%n", sueldoFinal);
        }

        input.close();
    }
}
