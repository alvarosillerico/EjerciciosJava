package ejercicios1;
public class ejercicioss22 {
    public static void main(String[] args) {
        int[] numeros = {5, 8, 2, 9, 1};
        int menor = numeros[0];
        for (int n : numeros) {
            if (n < menor) menor = n;
        }
        System.out.println("El menor es: " + menor);
    }
}
