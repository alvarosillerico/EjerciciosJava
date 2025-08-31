package ejercicios1;
import java.util.Scanner;
public class ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer numero: ");
        int a = sc.nextInt();
        System.out.print("Ingrese el segundo numero: ");
        int b = sc.nextInt();
        if (a > b) {
            System.out.println(a + " es mayor");
        } else if (b > a) {
            System.out.println(b + " es mayor");
        } else {
            System.out.println("Son iguales");
        }
    }
}

