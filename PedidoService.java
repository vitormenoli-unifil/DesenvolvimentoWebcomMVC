import java.util.*;

class PedidoService {
    private EstoqueService estoqueService;

    public PedidoService(EstoqueService estoqueService) {
        this.estoqueService = estoqueService;
    }

    public Pedido criarPedido(Cliente cliente, List<Livro> livros) {
        for (Livro livro : livros) {
            if (!estoqueService.temEstoque(livro, 1)) {
                throw new RuntimeException("Sem estoque para: " + livro.getTitulo());
            }
            estoqueService.atualizarEstoque(livro, 1);
        }
        return new Pedido(cliente, livros);
    }
}