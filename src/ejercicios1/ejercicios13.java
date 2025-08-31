package ejercicios1;
import java.util.Scanner;
public class ejercicios13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un numero: ");
        int n = sc.nextInt();
        int suma = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                suma += i;
            }
        }
        if (suma == n) {
            System.out.println("Es un numero perfecto");
        } else {
            System.out.println("No es perfecto");
        }
    }
}

