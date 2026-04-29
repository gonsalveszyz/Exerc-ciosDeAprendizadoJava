import java.util.Scanner;

public class MaiorDeDois {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
            System.out.println("Digite um numero: ");
        int number = scanner.nextInt();
            System.out.println("Digite outro numero: ");
        int number1 = scanner.nextInt();

        if (number > number1) {
            System.out.println("O primeiro valor e maior");
        } else if (number == number1) {
            System.out.println("Os valores sao equivalentes");
        }else {
            System.out.println("O segundo valor e maior");
        }
    }
}
