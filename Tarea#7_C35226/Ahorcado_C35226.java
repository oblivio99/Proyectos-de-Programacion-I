import java.util.Scanner;
import java.util.Random;

public class Ahorcado_C35226 {
    static final int MAX_ERRORES = 6;
    static String[] palabras = {
        "charizard", "blastoise", "venusaur", "gyarados", "dragonite",
        "alakazam", "machamp", "snorlax", "gengar", "typhlosion",
        "feraligatr", "meganium", "houndoom", "scizor", "heracross",
        "salamence", "metagross", "torterra", "infernape", "empoleon"
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        // elegir palabra aleatoria de la lista
        String palabra = palabras[rand.nextInt(palabras.length)];
        palabra = palabra.toLowerCase();

        // crear arreglo de caracteres para mostrar avances
        char[] progreso = new char[palabra.length()];
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }

        int errores = 0;

        System.out.println("Bienvenido!");
        System.out.println("Adivine el nombre del pokemon (6 errores maximo)\n");

        // ciclo principal del juego
        while (true) {
            // mostrar progreso actual
            System.out.print("Palabra: ");
            for (char c : progreso) {
                System.out.print(c + " ");
            }
            System.out.println("\nErrores: " + errores);

            // verificar si ya ganó
            if (new String(progreso).equals(palabra)) {
                System.out.println("\n¡¡¡Palabra adivinada!!!: " + palabra);
                break;
            }

            // verificar si perdió
            if (errores >= MAX_ERRORES) {
                System.out.println("\nDerrota! La palabra correcta era: " + palabra);
                break;
            }

            // pedir letra al usuario
            System.out.print("Ingrese una letra: ");
            String input = sc.next().toLowerCase();
            if (input.length() != 1) {
                System.out.println("Error: debe ingresar solo una letra.\n");
                continue;
            }
            char letra = input.charAt(0);

            // revisar si la letra existe en la palabra
            boolean acierto = false;
            for (int i = 0; i < palabra.length(); i++) {
                if (palabra.charAt(i) == letra && progreso[i] == '_') {
                    progreso[i] = letra;
                    acierto = true;
                }
            }

            if (!acierto) {
                System.out.println("La letra no esta.");
                errores++;
            }
        }

        sc.close();
    }
}