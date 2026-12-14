package repositorio;

import config.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Fornecedor;

public class FornecedorDAO implements FornecedorRepositorio {

    @Override
    public void salvar(Fornecedor fornecedor) throws SQLException {
      String sql = "INSERT INTO fornecedor(nome, telefone) VALUES (?, ?)";

        try (Connection conn = Conexao.obterConexao();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, fornecedor.getNome());
            pst.setString(2, fornecedor.getTelefone());

            pst.executeUpdate();
        }
    }

    @Override
    public List<Fornecedor> listar() throws SQLException {
        List<Fornecedor> lista = new ArrayList<>();
        String sql = "SELECT * FROM fornecedor";

        try (Connection conn = Conexao.obterConexao();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                String nome = rs.getString("nome");
               String telefone = rs.getString("telefone");

                lista.add(new Fornecedor(nome, telefone));
            }
        }
        return lista;
    }
}