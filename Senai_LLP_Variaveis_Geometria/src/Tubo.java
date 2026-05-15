import java.util.Scanner;

public class Tubo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double raio, altura, area;

        System.out.print("Digite o raio: ");
        raio = sc.nextDouble();

        System.out.print("Digite a altura: ");
        altura = sc.nextDouble();

        area = 2 * Math.PI * raio * (raio + altura);

        System.out.println("Área do Tubo = " + area);
    }
}