package ejercicios1;
import java.util.Scanner;
public class ejercicios15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un numero: ");
        int n = sc.nextInt();
        int suma = 0;
        while (n != 0) {
            suma += n % 10;
            n /= 10;
        }
        System.out.println("La suma de digitos es: " + suma);
    }
}
