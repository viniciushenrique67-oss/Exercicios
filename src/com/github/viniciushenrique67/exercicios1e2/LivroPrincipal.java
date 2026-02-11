public class LivroPrincipal {
    public static void main(String[] args) {

        Livro livro1 = new Livro();
        livro1.setTitulo("A Torre Negra: O Pistoleiro");
        livro1.setAutor("Stephen King");

        Livro livro2 = new Livro();
        livro2.setTitulo("O Cemitério");
        livro2.setAutor("Stephen King");

        Livro livro3 = new Livro();
        livro3.setTitulo("O Iluminado");
        livro3.setAutor("Stephen King");

        Livro livro4 = new Livro();
        livro4.setTitulo("It - A Coisa");
        livro4.setAutor("Stephen King");

        livro1.exibirDetalhes();
        livro2.exibirDetalhes();
        livro3.exibirDetalhes();
        livro4.exibirDetalhes();
    }

}
