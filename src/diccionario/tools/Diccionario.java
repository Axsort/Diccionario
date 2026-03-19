package diccionario.tools;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Diccionario {
    private final HashMap<String, String> palabras = new HashMap<>();

    public Diccionario() {
        palabras.put("casa", "house");
        palabras.put("perro", "dog");
        palabras.put("gato", "cat");
        palabras.put("libro", "book");
        palabras.put("agua", "water");
        palabras.put("comida", "food");
        palabras.put("amigo", "friend");
        palabras.put("familia", "family");
        palabras.put("coche", "car");
        palabras.put("trabajo", "job");
        palabras.put("escuela", "school");
        palabras.put("ciudad", "city");
        palabras.put("noche", "night");
        palabras.put("dia", "day");
        palabras.put("sol", "sun");
        palabras.put("luna", "moon");
        palabras.put("arbol", "tree");
        palabras.put("flor", "flower");
        palabras.put("montana", "mountain");
        palabras.put("rio", "river");
    }//diccionario

    public String getTraduccion(String espanol) {
        return palabras.getOrDefault(espanol.toLowerCase(), "No encontrada");
    }//gettraduccion

    public List<String> getTodasClaves() {
        return new ArrayList<>(palabras.keySet());
    }//getTodasClaves
}//Class Diccionario
