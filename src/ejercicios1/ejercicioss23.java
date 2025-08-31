package ejercicios1;
public class ejercicioss23 {
    public static void main(String[] args) {
        int[] numeros = {5, 8, 2, 9, 1};
        int suma = 0;
        for (int n : numeros) {
            suma += n;
        }
        double promedio = (double) suma / numeros.length;
        System.out.println("El promedio es: " + promedio);
    }
}

