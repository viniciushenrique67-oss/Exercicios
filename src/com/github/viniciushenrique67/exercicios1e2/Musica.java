public class Musica {
    String titulo;
    String artista;
    int anoDeLancamento;
    double somaDasAvaliacoes;
    int numeroDeAvaliacoes;

    void exibirFichaTecnica(){

        System.out.println("Nome da musica: " + titulo);
        System.out.println("Nome do artista: " + artista);
        System.out.println("Ano de lançamento: " + anoDeLancamento);
    }

    void avalia(double nota) {
        somaDasAvaliacoes += nota;
        numeroDeAvaliacoes++;

    }

    double pegaMedia() {
        return somaDasAvaliacoes / numeroDeAvaliacoes;
    }
}
