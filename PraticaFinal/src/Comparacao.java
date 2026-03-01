import java.util.Scanner;

public class Comparacao {
    static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.println("Digite o primeiro numero: ");
        int numeroUm = ler.nextInt();

        System.out.println("Digite o segundo numero: ");
        int segundoNumero = ler.nextInt();

        if (numeroUm == segundoNumero) {
            System.out.println("Os numeros sao iguais ");
        } else if (numeroUm > segundoNumero) {
            System.out.println("O primeiro numero é maior ");
        }else {
            System.out.println("O segundo numero é maior que o segundo");
        }

    }
}
