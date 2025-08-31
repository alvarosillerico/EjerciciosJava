package ejercicios1;
public class ejercicioss25 {
    public static void main(String[] args) {
        int[] numeros = {5, 8, 2, 9, 1};
        System.out.println("Numeros pares en el array:");
        for (int n : numeros) {
            if (n % 2 == 0) {
                System.out.println(n);
            }
        }
    }
}
