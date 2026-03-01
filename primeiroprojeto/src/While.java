import java.util.Scanner;

public class While {
    static void main() {
        Scanner leitura = new Scanner(System.in);

        double mediaAvaliacao = 0;
        double nota = 0;
        int totalNotas = 0;

        System.out.println("Digite a sua informação ou digite -1 para sair do programa");
        while (nota != -1) {
            System.out.println("Digite a avaliação do filme ");
            nota = leitura.nextDouble();
            mediaAvaliacao += nota;
            totalNotas++;
        }

    }
}
