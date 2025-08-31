package ejercicios1;
import java.util.Scanner;
public class ejercicios18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un numero: ");
        int n = sc.nextInt();
        String binario = "";
        while (n > 0) {
            binario = (n % 2) + binario;
            n /= 2;
        }
        System.out.println("En binario: " + binario);
    }
}
