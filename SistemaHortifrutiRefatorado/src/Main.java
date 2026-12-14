import java.sql.SQLException;
import repositorio.ProdutoDAO;
import servico.ProdutoService;

public class Main {

    public static void main(String[] args) throws SQLException {
        ProdutoService service = new ProdutoService(new ProdutoDAO());

        // Teste 1: deve funcionar
        service.cadastrar("Maçã", 4.50, 20);
        System.out.println("OK: cadastro válido");

        // Teste 2: nome vazio e preço negativo, deve ser recusado
        try {
            service.cadastrar("", -1, 5);
            System.out.println("FALHOU: aceitou dado inválido");
        } catch (IllegalArgumentException e) {
            System.out.println("OK: recusou -> " + e.getMessage());
        }

        // Teste 3: preço zero, deve ser recusado
        try {
            service.cadastrar("Banana", 0, 5);
            System.out.println("FALHOU: aceitou preço zero");
        } catch (IllegalArgumentException e) {
            System.out.println("OK: recusou -> " + e.getMessage());
        }

        // Teste 4: quantidade negativa, deve ser recusado
        try {
            service.cadastrar("Uva", 8.90, -3);
            System.out.println("FALHOU: aceitou quantidade negativa");
        } catch (IllegalArgumentException e) {
            System.out.println("OK: recusou -> " + e.getMessage());
        }

        // Confere o que foi gravado no banco
        System.out.println("Produtos cadastrados: " + service.listar().size());
    }
}