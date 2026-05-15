import java.util.Scanner;

public class Caixa {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double comprimento, largura, altura, area;

        System.out.print("Digite o comprimento: ");
        comprimento = sc.nextDouble();

        System.out.print("Digite a largura: ");
        largura = sc.nextDouble();

        System.out.print("Digite a altura: ");
        altura = sc.nextDouble();

        area = 2 * (comprimento * largura +
                    comprimento * altura +
                    largura * altura);

        System.out.println("Área da Caixa = " + area);
    }
}