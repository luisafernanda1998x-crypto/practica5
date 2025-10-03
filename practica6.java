
import java.util.Scanner;

public class practica6 {

    // Método recursivo para verificar si una palabra es palíndromo
    public static boolean esPalindromo(String palabra, int inicio, int fin) {
        if (inicio >= fin) {
            return true;
        }
        if (palabra.charAt(inicio) != palabra.charAt(fin)) {
            return false;
        }
        return esPalindromo(palabra, inicio + 1, fin - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa una palabra para verificar si es palíndromo: ");
        String palabra = scanner.nextLine();

        // Preprocesamiento: eliminar espacios y convertir a minúsculas
        palabra = palabra.replaceAll("\\s+", "").toLowerCase();

        boolean resultado = esPalindromo(palabra, 0, palabra.length() - 1);

        if (resultado) {
            System.out.println("✅ La palabra ingresada **es un palíndromo**.");
        } else {
            System.out.println("❌ La palabra ingresada **no es un palíndromo**.");
        }

        scanner.close();
    }
}


