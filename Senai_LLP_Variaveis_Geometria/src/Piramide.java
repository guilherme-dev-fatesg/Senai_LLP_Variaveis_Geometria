import java.util.Scanner;

public class Piramide {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double lado, apotema, area;

        System.out.print("Digite o lado da base: ");
        lado = sc.nextDouble();

        System.out.print("Digite a apótema: ");
        apotema = sc.nextDouble();

        area = (lado * lado) + (2 * lado * apotema);

        System.out.println("Área da Pirâmide = " + area);
    }
}