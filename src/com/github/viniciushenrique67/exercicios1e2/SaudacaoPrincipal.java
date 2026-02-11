public class SaudacaoPrincipal {
    public static void main(String[] args) {

        Saudacao oi = new Saudacao();
        Calculadora calculadora = new Calculadora();
        Musica musica1 = new Musica();

        oi.texto = "Olá, mundo! Mas dá maneira certa (quase).";

        System.out.println("Olá, mundo! Mas é da maneira errada...");
        oi.exibir();

        int resultado = calculadora.dobrarNumero(25);
        System.out.println(resultado);

        musica1.titulo = "Another Day In Paradise";
        musica1.artista = "Phil Collins";
        musica1.anoDeLancamento = 1989;

        musica1.exibirFichaTecnica();

        musica1.avalia(8);
        musica1.avalia(9);
        musica1.avalia(7.9);
        musica1.avalia(10);

        double avaliacoes = musica1.pegaMedia();
        System.out.println("Média das avaliações: " + avaliacoes);

    }
}