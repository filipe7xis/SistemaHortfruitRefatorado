package repositorio;

import java.sql.SQLException;
import java.util.List;
import modelo.Produto;

public interface ProdutoRepositorio {
    void salvar(Produto produto) throws SQLException;
    List<Produto> listar() throws SQLException;
}
