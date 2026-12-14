package servico;

import java.sql.SQLException;
import java.util.List;
import modelo.Fornecedor;
import repositorio.FornecedorRepositorio;

public class FornecedorService {

    private final FornecedorRepositorio repositorio;

    public FornecedorService(FornecedorRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public void cadastrar(String nome, String telefone) throws SQLException {

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O Fornecedor precisa ter nome");
        }

        if (telefone == null || telefone.trim().isEmpty()) {
            throw new IllegalArgumentException("O Fornecedor precisa ter número");
        }

        if (!telefone.matches("\\d{10,11}")) {
            throw new IllegalArgumentException("O número precisa ter entre dez e onze dígitos, apenas números");

        }

        Fornecedor fornecedor = new Fornecedor(nome, telefone);
        repositorio.salvar(fornecedor);

    }

    public List<Fornecedor> listar() throws SQLException {
        return repositorio.listar();
    }
}
