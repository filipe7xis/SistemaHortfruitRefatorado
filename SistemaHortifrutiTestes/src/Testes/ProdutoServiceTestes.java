package Testes;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Produto;
import org.junit.Test;
import repositorio.ProdutoRepositorio;
import servico.ProdutoService;
import static org.junit.Assert.*;

public class ProdutoServiceTestes {

    // Repositório falso: guarda os produtos em uma lista, sem banco de dados
    private static class RepositorioFalso implements ProdutoRepositorio {
        private final List<Produto> produtos = new ArrayList<>();

        @Override
        public void salvar(Produto produto) {
            produtos.add(produto);
        }

        @Override
        public List<Produto> listar() {
            return produtos;
        }
    }

    @Test
    public void cadastraProdutoValido() throws SQLException {
        RepositorioFalso repo = new RepositorioFalso();
        ProdutoService service = new ProdutoService(repo);

        service.cadastrar("Maca", 4.50, 20);

        assertEquals(1, repo.listar().size());
    }
}
