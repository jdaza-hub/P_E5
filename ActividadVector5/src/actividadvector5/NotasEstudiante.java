/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividadvector5;

/**
 *
 * @author user
 */
public class NotasEstudiante implements Evaluacion, ReglaPromedio{

    @Override
    public double CalcularPromedio(double[] notas) {
        double suma = 0;
     for (double n : notas) {
            suma += n;
            
        }
     return suma/notas.length;
    }

 


    @Override
    public double aplicar(double promedio) {
        return promedio -1;
    }

    @Override
    public double EstadoEstudiante(double promedio) {
           if (promedio -1 >= 14) {
            System.out.println("El estudiante Aprueba");
        }else{
            System.out.println("Reprobo por pendejeo xD");
        }
           return promedio - 1;
    }

}
 
    

