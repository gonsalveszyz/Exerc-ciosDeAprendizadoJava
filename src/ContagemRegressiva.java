import java.util.Scanner;

public class ContagemRegressiva {
    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um numero entre 1 e 100");

        int contagem = scanner.nextInt();

        while (contagem >=100) {
            System.out.println(contagem);
            contagem++;
        }
    }
}