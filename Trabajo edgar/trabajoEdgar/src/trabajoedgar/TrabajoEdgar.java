/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajoedgar;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class TrabajoEdgar {

    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        
        System.out.println("Resolviendo f(x) = x^2 - 2");
        
        // Pedimos los valores de X y Y como el intervalo [x, y]
        System.out.print("Introduce el valor de X (inicio): ");
        double x = teclado.nextDouble();
        
        System.out.print("Introduce el valor de Y (fin): ");
        double y = teclado.nextDouble();
        
        double tolerancia = 0.001; 
        double m = 0;              // Punto medio
        int i = 0;                 // Contador de iteraciones

        //Evaluar la función en X y Y 
        double fx = Math.pow(x, 2) - 2;
        double fy = Math.pow(y, 2) - 2;

        //Validar si hay cambio de signo
        if (fx * fy >= 0) {
            System.out.println("f(x) y f(y) no tienen signos opuestos.");
        } else {
            
            
            //Ciclo de Bisección ---
            while ((y - x) / 2 > tolerancia) {
                i++;
                m = (x + y) / 2; // Calculamos el punto medio entre x e y
                double fm = Math.pow(m, 2) - 2; // Evaluamos f(m)

                
                //si F(m) es igual a = encontramos la raiz y se termina el programa 
                if (fm == 0) {
                    break; 
                } else if (fx * fm < 0) {
                    y = m; // La raíz está entre x y el punto medio
                } else {
                    x = m; // La raíz está entre el punto medio e y
                    fx = fm; // Actualizamos el valor de f(x) para la siguiente vuelta y como F(x) es igual a F(m)se vuelve ah hacer el procedimiento
                }
            }
            
            System.out.printf("Raiz aproximada encontrada: "+m);
            System.out.println("Total de iteraciones: " + i);
        }
        
        teclado.close();
    }
}
    

