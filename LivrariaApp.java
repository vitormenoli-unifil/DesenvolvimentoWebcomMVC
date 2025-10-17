import java.util.*;

public class LivrariaApp {
    public static void main(String[] args) {
        Livro l1 = new Livro("Clean Code", 100.0, 5);
        Livro l2 = new Livro("Java Efetivo", 150.0, 2);

        Cliente cliente = new Cliente("Maria");

        EstoqueService estoque = new EstoqueService();
        PedidoService pedidos = new PedidoService(estoque);

        Pedido pedido = pedidos.criarPedido(cliente, Arrays.asList(l1, l2));

        System.out.println("Pedido criado para: " + pedido.getCliente().getNome());
        System.out.println("Total da compra: R$ " + pedido.calcularTotal());
        System.out.println("Estoque restante do primeiro livro: " + l1.getEstoque());
    }
}