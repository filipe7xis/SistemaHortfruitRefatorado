package servico;

import java.sql.SQLException;
import java.util.List;
import modelo.Produto;
import repositorio.ProdutoRepositorio;

public class ProdutoService {

    private final ProdutoRepositorio repositorio;
    private String nome;
    private double preco;
    private int quantidade;

    public ProdutoService(ProdutoRepositorio repositorio) {
        this.repositorio = repositorio;

    }

    public void cadastrar(String nome, double preco, int quantidade) throws SQLException {

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O produto precisa ter nome");
        }
        if (preco <= 0) {
            throw new IllegalArgumentException("O preço do produto deve ser maior que zero");
        }
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade do produto não pode ser negativa");
        }
        
        Produto produto = new Produto(0, nome, preco, quantidade);
        repositorio.salvar(produto);
    }

    public List<Produto> listar() throws SQLException {
        return repositorio.listar();
    }

}
