public class ProdutoPrincipal {
    public static void main(String[] args) {
        Produto produto1 = new Produto( "Xbox Series X", 5000);

        System.out.println("Nome do produto: " + produto1.getNome());
        System.out.println("Preço: " + produto1.getPreco());

        produto1.aplicarDesconto(50);//°o°
        System.out.println("Preço com cupom de desconto: " + produto1.getPreco());
    }
}
