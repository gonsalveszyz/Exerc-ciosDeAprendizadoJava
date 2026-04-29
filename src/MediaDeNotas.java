import java.util.Scanner;

public class MediaDeNotas {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite as notas das suas materias da UNIP");
        double nota1 = scanner.nextDouble();
        System.out.println("Digite as notas das suas materias da UNIP");
        double nota2 = scanner.nextDouble();
        System.out.println("Digite as notas das suas materias da UNIP");
        double nota3 = scanner.nextDouble();
        System.out.println("Digite as notas das suas materias da UNIP");
        double nota4 = scanner.nextDouble();
        System.out.println("Digite as notas das suas materias da UNIP");
        double nota5 = scanner.nextDouble();
        System.out.println("Digite as notas das suas materias da UNIP");
        double nota6 = scanner.nextDouble();
        System.out.println("Digite as notas das suas materias da UNIP");
        double nota7 = scanner.nextDouble();
        System.out.println("Digite a nota do seu PIM");
        double nota8 = scanner.nextDouble();


        double media =((nota1 + nota2 + nota3 + nota4 + nota5 + nota6 + nota7 + nota8 )/ 9);
        System.out.println("Sua media e: " + media);
        if (media <=7) {
            System.out.println("vc nao passou");
        } else if (media >= 7) {
            System.out.println("Vc passou");
        } else {
            System.out.println("vc nao passou por insuficiencia de nota");
        }
    }
}