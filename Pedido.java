import java.util.*;

class Pedido {
    private Cliente cliente;
    private List<Livro> livros;

    public Pedido(Cliente cliente, List<Livro> livros) {
        this.cliente = cliente;
        this.livros = livros;
    }

    public double calcularTotal() {
        return livros.stream().mapToDouble(Livro::getPreco).sum();
    }

    public Cliente getCliente() { return cliente; }
}