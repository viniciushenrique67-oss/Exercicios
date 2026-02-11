public class ContaCorrente extends ContaBancaria {
    private double tarifaMensal;

    public void cobrarTarifa() {
        saldo -= tarifaMensal;
        System.out.println("Tarifa mensal de " + " cobrada.");
        System.out.println("Saldo atual: " + saldo);

    }
}
