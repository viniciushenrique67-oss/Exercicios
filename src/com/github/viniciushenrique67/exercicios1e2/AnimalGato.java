public class AnimalGato extends Animal {
    @Override
    public void emitirSom() {
        super.emitirSom();
            System.out.println("Miaaaaaau...");
    }
    public void ignorarHumano() {
        System.out.println("hum...");
    }
}
