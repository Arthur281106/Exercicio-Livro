public class Main {

    public static void mostrarLivrosDisponiveis(Biblioteca biblioteca) {
        System.out.println("Livros disponíveis:");
        for (int i = 0; i < biblioteca.getQuantidadeLivros(); i++) {
            livro livro = biblioteca.getLivro(i);
            if (livro.isDisponivel()) {
                System.out.println("- " + livro.getLivro());
            }
        }
    }

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        biblioteca.adicionarLivro(new livro("Harry Potter e a Pedra Filosofal", "J.K. Rolling", 1997, 100.0, true));
        biblioteca.adicionarLivro(new livro("Harry Potter e a Câmara Secreta", "J.K. Rolling", 1998, 150.0, true));
        biblioteca.adicionarLivro(new livro("Harry Potter e o Prisioneiro de Askaban", "J.K. Rolling", 1999, 200.0, true));
        biblioteca.adicionarLivro(new livro("Harry Potter e o Cálice de Fogo", "J.K. Rolling", 2000, 250.0, true));
        biblioteca.adicionarLivro(new livro("Harry Potter e a Ordem da Fenix", "J.K. Rolling", 2003, 300.0, true));
        biblioteca.adicionarLivro(new livro("Harry Potter e o Enigma do Príncipe", "J.K. Rolling", 2005, 350.0, true));
        biblioteca.adicionarLivro(new livro("Harry Potter e as Relíquias da Morte", "J.K. Rolling", 2007, 400.0, true));

        mostrarLivrosDisponiveis(biblioteca);

        livro livro = biblioteca.buscarLivroPorTitulo(" Harry Potter e a Pedra Filosofal");
        if (livro != null) {
            livro.emprestar();
        }

        mostrarLivrosDisponiveis(biblioteca);

        System.out.println("Valor total dos livros: R$" + biblioteca.calcularValorTotal());
    }
}
