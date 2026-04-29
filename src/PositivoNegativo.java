import java.util.Scanner;

public class PositivoNegativo {
    public static void main (String[] args) {
        // sacnner que realizara a leitrura dos dados digitados pelos usuarios
        Scanner scanner = new Scanner(System.in);
        // Variveis inteiras que iram armazenar o valor digitado pelo usuario
            System.out.println("Digite um valor positivo ou negativo");
        int a = scanner.nextInt();
        //Bloco de tomada de decisao para saber se o numero e negativo
        if ( a >=0 ) {
            System.out.println("Numero positivo");
        }else {
            System.out.println("Este numero e negativo");
        }
    }
}
