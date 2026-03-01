import java.util.Scanner;

public class desafio {
    static void main() {
        Scanner leitura = new Scanner(System.in);
        String nome = "João Vitor De Oliveira";
        String tipoConta = "Corrente";
        double saldoConta = 2500.00;
        int escolhaCliente = 0;


        System.out.println("********************************************");
        System.out.println("Dados inicias do clientes: ");

        System.out.println("                                   ");

        System.out.println("Nome:       " + nome);
        System.out.println("Tipo conta:      " + tipoConta);
        System.out.println("Saldo inicial:    " + saldoConta);

        System.out.println("********************************************");

        for (int i = 0; i < 10; i++) {
            System.out.println("Operações");
            System.out.println("               ");

            System.out.println("""
                    1- Consultar saldos
                    2- Receber valor
                    3- Tranferir valor
                    4- Sair
                    """);

            System.out.println("Digite a opção desejada: ");
            escolhaCliente = leitura.nextInt();

            System.out.println("                   ");

            if (escolhaCliente == 1) {
                System.out.println("O saldo da sua conta é de " + saldoConta);
            }
            else if (escolhaCliente ==2) {
                System.out.println("Digite o valor a ser recebido a conta: ");
                double valorRecebido = leitura.nextDouble();
                saldoConta = saldoConta + valorRecebido;
                System.out.println("O saldo da sua conta é de R$ " + saldoConta + " R$");
            }
            else if (escolhaCliente == 3) {
                System.out.println("Digite o valor a ser tranferido: ");
                double valorTranferido = leitura.nextDouble();
                saldoConta = saldoConta - valorTranferido;
                System.out.println("O saldo atual da conta é de R$ " + saldoConta + "R$");
            }
            else if (escolhaCliente == 4) {
                System.out.println("saindo... Obrigado por usar o programa");
                break;
            } else {
                System.out.println("Opção invalida!");
                break;
            }
        }
        }
    }


