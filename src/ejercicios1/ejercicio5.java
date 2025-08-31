package ejercicios1;
import java.util.Scanner;
public class ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un numero: ");
        int n = sc.nextInt();
        if (n > 0) {
            System.out.println("Es positivo");
        } else if (n < 0) {
            System.out.println("Es negativo");
        } else {
            System.out.println("Es cero");
        }
    }
}

