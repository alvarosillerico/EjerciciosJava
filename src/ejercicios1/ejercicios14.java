package ejercicios1;
public class ejercicios14 {
    public static void main(String[] args) {
        int a = 0, b = 1;
        System.out.println("Serie Fibonacci (10 primeros terminos):");
        for (int i = 0; i < 10; i++) {
            System.out.print(a + " ");
            int temp = a + b;
            a = b;
            b = temp;
        }
    }
}
