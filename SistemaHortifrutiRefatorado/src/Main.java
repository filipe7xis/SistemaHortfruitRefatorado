import config.Conexao;
import java.sql.Connection;


public class Main {

public static void main(String[] args) {
  try (Connection c = Conexao.obterConexao()) {
        System.out.println("OK: conectou ao banco");
    } catch (Exception e) {
        System.out.println("FALHOU: " + e.getMessage());
    }
}
    
}
