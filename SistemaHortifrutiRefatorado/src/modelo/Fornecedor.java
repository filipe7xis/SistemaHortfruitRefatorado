package modelo;

public class Fornecedor {
      private int id;
   private String nome;
   private String telefone;

   public Fornecedor(int id, String nome, String telefone) {
      this.id = id;
      this.nome = nome;
      this.telefone = telefone;
   }

   public int getId() {
      return this.id;
   }

   public String getNome() {
      return this.nome;
   }

   public String getTelefone() {
      return this.telefone;
   }
    
}
