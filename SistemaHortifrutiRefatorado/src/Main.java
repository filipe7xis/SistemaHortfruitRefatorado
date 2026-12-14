
import modelo.Produto;
import repositorio.ProdutoDAO;

public class Main {

    public static void main(String[] args) {
        try {
            ProdutoDAO dao = new ProdutoDAO();
            dao.salvar(new Produto(0, "Banana", 5.50, 10));
            System.out.println("OK: produto salvo");
            
            for (Produto p : dao.listar()) {
            System.out.println(p.getId() + " - " + p.getNome() + " - " + p.getPreco() + " - " + p.getQuantidade());
        }

        } catch (Exception e) {
            System.out.println("Falha" + e.getMessage());

        }

    }
}