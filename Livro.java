import java.util.*;

class Livro {
    private String titulo;
    private double preco;
    private int estoque;

    public Livro(String titulo, double preco, int estoque) {
        this.titulo = titulo;
        this.preco = preco;
        this.estoque = estoque;
    }

    public String getTitulo() { return titulo; }
    public double getPreco() { return preco; }
    public int getEstoque() { return estoque; }

    public void reduzirEstoque(int quantidade) {
        this.estoque -= quantidade;
    }
}