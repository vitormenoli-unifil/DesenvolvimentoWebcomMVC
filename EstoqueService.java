import java.util.*;

class EstoqueService {
    public boolean temEstoque(Livro livro, int quantidade) {
        return livro.getEstoque() >= quantidade;
    }

    public void atualizarEstoque(Livro livro, int quantidadeVendida) {
        livro.reduzirEstoque(quantidadeVendida);
    }
}