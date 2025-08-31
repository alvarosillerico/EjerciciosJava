package ejercicios1;
import java.util.Scanner;
public class ejercicios11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un numero: ");
        int n = sc.nextInt();
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        System.out.println("El factorial de " + n + " es: " + fact);
    }
}

