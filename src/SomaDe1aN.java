import java.util.Scanner;
public class SomaDe1aN {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu valor: ");
        int n = scanner.nextInt();

        int soma =1;

        for (int i = 0; i <=n; i++) {
            System.out.println(i);
        }
    }
}