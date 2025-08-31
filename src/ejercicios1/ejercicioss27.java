package ejercicios1;
public class ejercicioss27 {
    public static void main(String[] args) {
        int[] numeros = {5, 8, 2, 9, 1};
        int producto = 1;
        for (int n : numeros) {
            producto *= n;
        }
        System.out.println("El producto del array es: " + producto);
    }
}
