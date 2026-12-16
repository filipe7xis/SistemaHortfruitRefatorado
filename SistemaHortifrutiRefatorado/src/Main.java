import java.sql.SQLException;
import servico.VendaService;
import repositorio.VendaDAO;

public class Main {

    public static void main(String[] args) throws SQLException {

     // ========== VENDA ==========
VendaService vendaService = new VendaService(new VendaDAO());

// Teste 1: deve funcionar
vendaService.cadastrar("Maçã", 3, 13.50);
System.out.println("OK: venda válida");

// Teste 2: produto vazio, deve ser recusado
try {
    vendaService.cadastrar("", 3, 13.50);
    System.out.println("FALHOU: aceitou produto vazio");
} catch (IllegalArgumentException e) {
    System.out.println("OK: recusou -> " + e.getMessage());
}

// Teste 3: quantidade zero, deve ser recusado
try {
    vendaService.cadastrar("Maçã", 0, 13.50);
    System.out.println("FALHOU: aceitou quantidade zero");
} catch (IllegalArgumentException e) {
    System.out.println("OK: recusou -> " + e.getMessage());
}

// Teste 4: valor negativo, deve ser recusado
try {
    vendaService.cadastrar("Maçã", 3, -5);
    System.out.println("FALHOU: aceitou valor negativo");
} catch (IllegalArgumentException e) {
    System.out.println("OK: recusou -> " + e.getMessage());
}

System.out.println("Vendas cadastradas: " + vendaService.listar().size());
    }
}