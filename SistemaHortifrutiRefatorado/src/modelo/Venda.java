package modelo;

public class Venda {
     private int id;
   private String data;
   private double valorTotal;

   public Venda(int id, String data, double valorTotal) {
      this.id = id;
      this.data = data;
      this.valorTotal = valorTotal;
   }

   public int getId() {
      return this.id;
   }

   public String getData() {
      return this.data;
   }

   public double getValorTotal() {
      return this.valorTotal;
   }
    
}
