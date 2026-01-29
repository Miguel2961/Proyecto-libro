package com.biblioteca.gestion.app;
import java.util.Scanner;

import com.biblioteca.gestion.model.Libro;

public class Main {
    static public void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int opcion;
        

        do {

            System.out.println("***MENU DE LIBROS***");
            System.out.print("1-Agregar libros");
            System.out.print("2-Listar libros");
            System.out.print("3-Eliminar libros");
            System.out.print("4-Consultar libros");
            System.out.print("0-Salir");

            opcion = sc.nextInt();

            switch (opcion) {
                
                case 1:
                    
                    Libro libro = new Libro(null, null, null);
                    
                    break;
                case 2:
                    
                    break;
                case 3:
                    
                    break;
                case 4:
                    
                    break;
                
                case 0:
                    
                    break;
            
                default:
                    break;
            }

        } while (opcion != 0);
    }
}
