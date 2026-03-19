package diccionario.Logic;

import java.util.Collections;
import java.util.List;
import java.util.Scanner;

import diccionario.tools.Diccionario;

public class Quiz {
    private final Diccionario diccionario;

    public Quiz(Diccionario dic) {
        this.diccionario = dic;
    }//Quiz

    public void iniciarQuiz() {
        List<String> claves = diccionario.getTodasClaves();
        Collections.shuffle(claves);
        List<String> seleccionadas = claves.subList(0, 5);

        Scanner scanner = new Scanner(System.in);
        int correctas = 0;

        for (String palabra : seleccionadas) {
            System.out.print("Traduce '" + palabra + "' al inglés: ");
            String respuesta = scanner.nextLine().trim().toLowerCase();
            String correcta = diccionario.getTraduccion(palabra).toLowerCase();
            if (respuesta.equals(correcta)) {
                correctas++;
            } //if
        }//for

        System.out.println("--- Resultado final ---");
        System.out.println("Correctas: " + correctas + "/5");
        System.out.println("Incorrectas: " + (5 - correctas));
        
        scanner.close();
    }//iniciarQuiz
}//Class Quiz


