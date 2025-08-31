package ejercicios1;
import java.util.Scanner;
public class ejercicios16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una palabra: ");
        String palabra = sc.nextLine();
        String invertida = new StringBuilder(palabra).reverse().toString();
        if (palabra.equalsIgnoreCase(invertida)) {
            System.out.println("Es un palindromo");
        } else {
            System.out.println("No es palindromo");
        }
    }
}

