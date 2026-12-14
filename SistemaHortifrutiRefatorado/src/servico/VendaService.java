package servico;

import java.sql.SQLException;
import java.util.List;
import modelo.Venda;
import repositorio.VendaRepositorio;

public class VendaService {

    private final VendaRepositorio repositorio;

    public VendaService(VendaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public void cadastrar(String produto, int quantidade, double valorTotal) throws SQLException {
        if (produto == null || produto.trim().isEmpty()) {
            throw new IllegalArgumentException("A venda precisa ter um produto");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade vendida deve ser maior que zero");
        }
        if (valorTotal <= 0) {
            throw new IllegalArgumentException("O valor total deve ser maior que zero");
        }

        Venda venda = new Venda(0, produto, quantidade, valorTotal);
        repositorio.salvar(venda);

    }

    public List<Venda> listar() throws SQLException {
        return repositorio.listar();
    }

}
