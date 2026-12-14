package repositorio;

import java.sql.PreparedStatement;
import config.Conexao;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Produto;
import java.sql.Connection;
import java.sql.ResultSet;

public class ProdutoDAO implements ProdutoRepositorio {

    @Override
    public void salvar(Produto produto) throws SQLException {

        String sql = "INSERT INTO produto(nome, preco, quantidade) VALUES (?, ?, ?)";
        try ( Connection conn = Conexao.obterConexao();  PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, produto.getNome());
            pst.setDouble(2, produto.getPreco());
            pst.setInt(3, produto.getQuantidade());

            pst.executeUpdate();
            
            //Recomendação: Não criar mais bananas como teste
        }

    }

    @Override
    public List<Produto> listar() throws SQLException {

        List<Produto> lista = new ArrayList<>();
        String sql = "SELECT * FROM produto";

        try ( Connection conn = Conexao.obterConexao();  PreparedStatement pst = conn.prepareStatement(sql);  ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                double preco = rs.getDouble("preco");
                int quantidade = rs.getInt("quantidade");

                Produto p = new Produto(id, nome, preco, quantidade);
                lista.add(p);
            }

        }
        return lista;
    }
}
