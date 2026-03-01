import java.util.Random;
import java.util.Scanner;

public class jogoAdivinha {
    static void main(String[] args) {
        Random gerador = new Random();
        Scanner ler = new Scanner(System.in);
        int escolhaComputer = gerador.nextInt(100);
        int escolhaUser = 0;
        int tentiva = 0;


        while (tentiva < 5) {
            System.out.println("Adivinhe um numero em que o computador esta pensando: " + "tentativa:" + tentiva);
            escolhaUser = ler.nextInt();
            tentiva++;


            if (escolhaUser == escolhaComputer) {
                System.out.println("Parabens voce acertou o seu numero escolhido foi " + escolhaUser + " e o computador escolheu " + escolhaComputer + "na tentativa" + tentiva);
            }
            else if (escolhaUser < escolhaComputer ) {
                System.out.println("A escolha do computador é maior doque voce escolheu");
            }
            else {
                System.out.println("A escolha do computador é menor doque a que voce escolheu");
            }
            if (tentiva == 5 && escolhaUser != escolhaComputer) {
                System.out.println("voce nao conseguiu acertar em 5 tentativas ");
            }
        }
    }
}
