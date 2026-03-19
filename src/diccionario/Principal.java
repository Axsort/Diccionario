package diccionario;

import diccionario.Logic.Quiz;
import diccionario.tools.Diccionario;

public class Principal {

	
    public static void main(String[] args) {
        System.out.println("Vamos a hacer un quiz de inglés básico :D");
        System.out.println("Escribe la palabra correspondiente conforme se vayan mencionando. ");
        Diccionario diccionario = new Diccionario();
        Quiz quiz = new Quiz(diccionario);
        quiz.iniciarQuiz();
    }//main
}//Class Principal
