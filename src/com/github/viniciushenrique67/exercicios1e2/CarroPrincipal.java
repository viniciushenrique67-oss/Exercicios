public class CarroPrincipal {
    public static void main(String[] args) {
        CarroModelo gol = new CarroModelo();
        gol.definirModelo("Hatch");
        gol.definirPreco(27000, 30000, 35000);
        gol.exibirInfo();
    }
}
