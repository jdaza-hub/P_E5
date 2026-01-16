/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividadvector5;
import java.util.Scanner;
/**
 *
 * @author user
 */
public class ActividadVector5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Inngrese el nombre del estudiante");
        String nombre = sc.nextLine();
         
        System.out.println("Ingrese las cantdiad de notas: ");
        int n = sc.nextInt();
        double [] notas = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Ingrese nota " + (i +1) + ":");
              notas[i] = sc.nextDouble();
              
        }
        
        NotasEstudiante ne = new NotasEstudiante();
        double promedio = ne.CalcularPromedio(notas);
        System.out.println("=========== NOMINA DE NOTAS :D===========");
        System.out.println("Nombre del Pendjo: " + nombre);
        sc.nextLine();
        System.out.println("Promedio Antes de la penalzacion: " + ne.CalcularPromedio(notas));
          sc.nextLine();
        System.out.println("Promedio despues de la penalizacion: " + ne.aplicar(promedio));
          sc.nextLine();
        System.out.println("Con la nota: " + ne.EstadoEstudiante(promedio) );
     
        
        
        
        
        
    }
    
}
