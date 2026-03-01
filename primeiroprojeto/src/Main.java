public class Main {
    static void main(String[] args) {
        System.out.println("Esse é o Cinemax");
        System.out.println("Filme: Capitão America");

        int anoDeLancamento = 2022;
        double notaDoFilme = 8.1 ;

        System.out.println("Ano de lançamento: " + anoDeLancamento + " A nota do filme é: " + notaDoFilme);
        boolean lancamento = true;

        // Quando os numeros estao entre parentes significa que primeiro ele vai somar e depois dividir ou seja la oque voce quer
        double media = (8.5 +  9.0 + 8.8) / 3;
        System.out.println(media);
        String sinopse;
        sinopse = """
                Filme Top Gun
                Filme de aventura com galã dos anos 80
                Muito bom!
                Lançado em: 
                """ + anoDeLancamento;
        System.out.println(sinopse);

    }
}