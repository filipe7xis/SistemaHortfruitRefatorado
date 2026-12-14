package repositorio;

import java.sql.SQLException;
import java.util.List;
import modelo.Venda;

public interface VendaRepositorio {

    void salvar(Venda venda) throws SQLException;

    List<Venda> listar() throws SQLException;
}