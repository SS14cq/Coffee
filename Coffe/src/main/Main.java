/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import observer.Barista;
import subject.Cooperativa;

/**
 *
 * @author sarit
 */
public class Main {
    public static void main(String[] args) {
        
        Cooperativa cooperativa = new Cooperativa();

        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        Barista b1 = new Barista("Laura", "101");
        Barista b2 = new Barista("Carlos", "102");
        Barista b3 = new Barista("Sofía", "103");
        
        System.out.println(" ");

        cooperativa.registerObserver(b1);
        cooperativa.registerObserver(b2);
        cooperativa.registerObserver(b3);
        
        System.out.println(" ");

        cooperativa.registerMicrolote(
                "Bourbón Rosado",
                "Frutos rojos, moras, cereza, caramelo, acidez media alta, residual a cacao",
                "Acevedo, Huila",
                "1.250 msnm",
                "Juan Pérez",
                30   
        );

        cooperativa.registerMicrolote(
                "Geisha",
                "Flores, miel, jazmín, cítricos, acidez brillante",
                "Génova, Quindío",
                "1.800 msnm",
                "María Gómez",
                50   
        );

        cooperativa.removeObserver(b2);
        
        System.out.println("  ");

        cooperativa.registerMicrolote(
                "Java",
                "Chocolate, panela, frutos secos, acidez media",
                "Pitalito, Huila",
                "1.600 msnm",
                "Andrés López",
                50
        );
    }
}
