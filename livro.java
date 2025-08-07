public class livro {
    private String Livro;
    private String Autor;
    private int anoPublicacao;
    double preco;
    boolean disponivel;

    public livro(String livro, String autor, int anoPublicacao, double preco, boolean disponivel) {
    this.Livro = livro;
    this.Autor = autor;
    this.anoPublicacao = anoPublicacao;
    this.preco = preco;
    this.disponivel = disponivel;
    }

    public String getLivro() {
        return Livro;
    }
    public void setLivro(String livro) {
        Livro = livro;
    }

    public String getAutor() {
        return Autor;
    }
    public void setAutor(String autor) {
        Autor = autor;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }
    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public double getPreco() {
        return preco;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }

    public boolean isDisponivel() {
        return disponivel;
    }
    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public void emprestar() {
        if (disponivel) {
            disponivel = false;
            System.out.println("Livro emprestado!" + Livro);
        } else {
            System.out.println("Livro já emprestado." + Livro);
        }
    }

    public void devolver() {
        if (!disponivel) {
            disponivel = true;
            System.out.println("Livro devolvido!" + Livro);
        } else {
            System.out.println("Livro já está disponível." + Livro);
        }
    }

    public int obterIdade(int anoAtual) {
        return anoAtual - anoPublicacao;
    }

    public void aplicarDesconto(double percentual) {
        preco-= preco * (percentual / 100);
    }


}

class Biblioteca {
    private livro[] livros;
    private int quantidadeLivros;

    public Biblioteca() {
        livros = new livro[10];
        quantidadeLivros = 0;
    }

    public void adicionarLivro(livro livro) {
        if (quantidadeLivros < livros.length) {
            livros[quantidadeLivros] = livro;
            quantidadeLivros++;
            System.out.println("Livro adicionado: " + livro.getLivro());
        } else {
            System.out.println("Biblioteca cheia, não é possível adicionar mais livros.");
        }
    }

    public livro buscarLivroPorTitulo(String Livro) {
        for (int i = 0; i < quantidadeLivros; i++) {
            if (livros[i].getLivro().equalsIgnoreCase(Livro)) {
                return livros[i];
            }
        }
    return null;

    }
    
    

    public void listarLivrosDisponiveis() {
        System.out.println("Livros disponíveis:");
        for (int i = 0; i < quantidadeLivros; i++) {
            if (livros[i].isDisponivel()) {
                System.out.println("- " + livros[i].getLivro());
            }
        }
    }

    public double calcularValorTotal() {
        double total = 0;
        for (int i = 0; i < quantidadeLivros; i++) {
            total += livros[i].getPreco();
        }
    return total;
    }

    public int getQuantidadeLivros() {
        return quantidadeLivros;
    }

    // GETTER para livro pelo índice
    public livro getLivro(int index) {
        if (index >= 0 && index < quantidadeLivros) {
            return livros[index];
        }
        return null;
    }
}

