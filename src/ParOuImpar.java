import java.util.Scanner;

public class ParOuImpar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
                System.out.println("Vamos descobrir se o valor que voce vai digitar e par ou impar? ");
                System.out.println("Vamos La!!!");

            System.out.println("Digite um valor para para par ou impar: ");
        int number0 = scanner.nextInt();
            System.out.println("Digite um segundo valoor para par ou impar: ");
        int number1 = scanner.nextInt();

        if (number0 % 2 == 0 ) {
            System.out.println("Os valores sao par!!!");
        }else if (number1 % 2 == 0 )  {
            System.out.println("Os valores  sao par!!!");
        } else {
            System.out.println("Os valores sao Impares!!!");
        }
    }
}
