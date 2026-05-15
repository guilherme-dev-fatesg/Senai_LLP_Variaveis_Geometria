import java.util.Scanner;

public class Bola {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double raio, area;

        System.out.print("Digite o raio: ");
        raio = sc.nextDouble();

        area = 4 * Math.PI * Math.pow(raio, 2);

        System.out.println("Área da Bola = " + area);
    }
}