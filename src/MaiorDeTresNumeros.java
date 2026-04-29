
public class MaiorDeTresNumeros {
    public static void main (String[] args) {
        int a = 10, b =33, c =67;

        if (a >= b && a >= c) {
            System.out.println("O maior e: " + a);
        } else if (b >= a && b >= c){
            System.out.println("O maoir e: " + b);
        } else {
            System.out.println("O maior e: " + c);
        }
    }
}