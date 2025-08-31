package ejercicios1;
public class ejercicioss21 {
    public static void main(String[] args) {
        int[] numeros = {5, 8, 2, 9, 1};
        int mayor = numeros[0];
        for (int n : numeros) {
            if (n > mayor) mayor = n;
        }
        System.out.println("El mayor es: " + mayor);
    }
}

