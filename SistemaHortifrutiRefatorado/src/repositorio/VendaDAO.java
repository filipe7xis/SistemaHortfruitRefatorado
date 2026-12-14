package repositorio;

import config.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Venda;

public class VendaDAO implements VendaRepositorio {

    @Override
    public void salvar(Venda venda) throws SQLException {
        String sql = "INSERT INTO vendas(produto, quantidade, valor_total) VALUES (?, ?, ?)";

        try ( Connection conn = Conexao.obterConexao();  PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, venda.getProduto());
            pst.setInt(2, venda.getQuantidade());
            pst.setDouble(3, venda.getValorTotal());

            pst.executeUpdate();
        }
    }

    @Override
    public List<Venda> listar() throws SQLException {
        List<Venda> lista = new ArrayList<>();
        String sql = "SELECT * FROM vendas";

        try ( Connection conn = Conexao.obterConexao();  PreparedStatement pst = conn.prepareStatement(sql);  ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String produto = rs.getString("produto");
                int quantidade = rs.getInt("quantidade");
                double valorTotal = rs.getDouble("valor_total");

                lista.add(new Venda(id, produto, quantidade, valorTotal));
            }
        }
        return lista;
    }
}
