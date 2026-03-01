import java.util.Scanner;

public class leitura {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Cinemax");
        System.out.println("Digite seu filme favorito? ");
        String filme = leitura.nextLine();
        System.out.println("Qual é o ano de lançamento? ");
        int lancamento = leitura.nextInt();
        System.out.println("Digite a avaliação que voce daria para esse filme ");
        double avaliacao = leitura.nextFloat();


        System.out.println("O filme que voce gosta é " + filme + " o ano de lançamento é: " + lancamento + " e a nota de avaliação do filme é de " + avaliacao);


    }
}
