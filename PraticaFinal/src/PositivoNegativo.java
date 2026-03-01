import java.util.Scanner;

public class PositivoNegativo {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite um numero");
        int escolha = leitura.nextInt();

        if (escolha > 0) {
            System.out.println("O numero é positivo");
        }
        else {
            System.out.println("O numero é negativo");
        }

    }
}
