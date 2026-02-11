public class AnimalPrincipal {
    public static void main(String[] args) {
        AnimalCachorro ferdinando = new AnimalCachorro();
        AnimalGato layla = new AnimalGato();

        ferdinando.emitirSom();
        ferdinando.uivar();

        layla.emitirSom();
        layla.ignorarHumano();
    }
}
