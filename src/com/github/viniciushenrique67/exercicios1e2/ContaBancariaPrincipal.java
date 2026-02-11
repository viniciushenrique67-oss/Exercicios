public class ContaBancariaPrincipal {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        ContaCorrente conta2 = new ContaCorrente();

        conta1.setNumeroConta(9999);
        conta1.setSaldo(20000);
        conta1.titular = "Lylian";

        System.out.println("Número da conta: " + conta1.getNumeroConta());
        System.out.println("Saldo da conta: " + conta1.getSaldo());
        System.out.println("Nome do titular: " + conta1.titular);

        conta1.setSaldo(1500);
        System.out.println("Novo saldo: " + conta1.getSaldo());

        conta1.depositar(40000);
        conta1.consultarSaldo();conta2.depositar(200);
        conta2.cobrarTarifa();
        conta2.consultarSaldo();
        conta2.sacar(150);


    }
}
