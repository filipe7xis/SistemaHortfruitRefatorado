package repositorio;
import java.sql.SQLException;
import java.util.List;
import modelo.Fornecedor;

public interface FornecedorRepositorio {
        
    void salvar(Fornecedor fornecedor) throws SQLException;
    
    List<Fornecedor> listar() throws SQLException;
    
}
   