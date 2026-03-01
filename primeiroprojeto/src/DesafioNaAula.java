import java.util.Scanner;

public class DesafioNaAula {
    static void main(String[] args) {
        String nome = "Joao Vitor De Oliveira Ferreira";
        String tipoConta = "Corrente";
        double saldo = 2500.00;
        int opcao = 0;

        System.out.println("********************************************");
        System.out.println("Dados inicias do clientes: ");

        System.out.println("                                   ");

        System.out.println("Nome:       " + nome);
        System.out.println("Tipo conta:      " + tipoConta);
        System.out.println("Saldo inicial:    " + saldo);

        System.out.println("********************************************");

        String menu = """
                     Operações
                1- Consultar saldos
                2- Tranferir valor
                3- Receber valor
                4- Sair
                """;

        Scanner leitura = new Scanner(System.in);

        while (opcao != 4) {
            System.out.println(menu);
            opcao = leitura.nextInt();

        if (opcao == 1) {
            System.out.println("O saldo atual da conta é de R$" + saldo);
        }
        else if (opcao == 2) {
            System.out.println("Digite o valor a ser tranferido: ");
            double tranferidoConta = leitura.nextDouble();
            if (tranferidoConta > saldo) {
                System.out.println("Não é possivel fazer essa tranferencia saldo insuficiente.");
            }else {
                saldo -= tranferidoConta;
                System.out.println("Saldo atual atualizado é de R$" + saldo);
            }
        }
        else if (opcao == 3) {
            System.out.println("Digite o valor a ser recebido a conta:");
            double recebidoConta = leitura.nextDouble();
            saldo += recebidoConta;
            System.out.println("Saldo atual atualizado é de R$" + saldo);
        }
        else if (opcao > 4){
            System.out.println("Opção invalida!");
            break;
        }else {
            System.out.println("Obrigado por usar o programa. Ate a proxima...");
        }
        }
    }
}

