public class Condicional {
    static void main(String[] args) {

        int anoDeLancamento = 2022;
        boolean incluidoNoPlano = false;
        double notaDoFilme = 8.7;
        String tipoPlano = "Plus";

        if (anoDeLancamento >= 2022) {
            System.out.println("Lançamento que os clientes estão curtindo!");
        }
        else {
            System.out.println("Esse filme ja é antigo");
        }

        if (incluidoNoPlano == true || tipoPlano.equals("plus"))  {
            System.out.println("Voce pode acessar o conteudo completo");
        }
        else {
            System.out.println("Voce deve pagar o plano ");
        }
    }
}
