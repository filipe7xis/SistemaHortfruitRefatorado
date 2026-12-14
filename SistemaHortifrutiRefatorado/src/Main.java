import java.sql.SQLException;
import repositorio.FornecedorDAO;
import repositorio.ProdutoDAO;
import servico.FornecedorService;
import servico.ProdutoService;

public class Main {

    public static void main(String[] args) throws SQLException {

        // ========== PRODUTO ==========
        ProdutoService produtoService = new ProdutoService(new ProdutoDAO());

        // Teste 1: deve funcionar
        produtoService.cadastrar("Maçã", 4.50, 20);
        System.out.println("OK: produto válido");

        // Teste 2: nome vazio e preço negativo, deve ser recusado
        try {
            produtoService.cadastrar("", -1, 5);
            System.out.println("FALHOU: aceitou dado inválido");
        } catch (IllegalArgumentException e) {
            System.out.println("OK: recusou -> " + e.getMessage());
        }

        // Teste 3: preço zero, deve ser recusado
        try {
            produtoService.cadastrar("Banana", 0, 5);
            System.out.println("FALHOU: aceitou preço zero");
        } catch (IllegalArgumentException e) {
            System.out.println("OK: recusou -> " + e.getMessage());
        }

        // Teste 4: quantidade negativa, deve ser recusado
        try {
            produtoService.cadastrar("Uva", 8.90, -3);
            System.out.println("FALHOU: aceitou quantidade negativa");
        } catch (IllegalArgumentException e) {
            System.out.println("OK: recusou -> " + e.getMessage());
        }

        System.out.println("Produtos cadastrados: " + produtoService.listar().size());

        // ========== FORNECEDOR ==========
        FornecedorService fornecedorService = new FornecedorService(new FornecedorDAO());

        // Teste 1: deve funcionar
        fornecedorService.cadastrar("Hortifruti Silva", "27999998888");
        System.out.println("OK: fornecedor válido");

        // Teste 2: nome vazio, deve ser recusado
        try {
            fornecedorService.cadastrar("", "27999998888");
            System.out.println("FALHOU: aceitou nome vazio");
        } catch (IllegalArgumentException e) {
            System.out.println("OK: recusou -> " + e.getMessage());
        }

        // Teste 3: telefone com letras, deve ser recusado
        try {
            fornecedorService.cadastrar("Hortifruti Silva", "abc123");
            System.out.println("FALHOU: aceitou telefone inválido");
        } catch (IllegalArgumentException e) {
            System.out.println("OK: recusou -> " + e.getMessage());
        }

        System.out.println("Fornecedores cadastrados: " + fornecedorService.listar().size());
    }
}