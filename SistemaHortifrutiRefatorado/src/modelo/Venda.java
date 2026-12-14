package modelo;

public class Venda {

    private int id;
    private String produto;
    private int quantidade;
    private double valorTotal;

    public Venda(int id, String produto, int quantidade, double valorTotal) {
        this.id = id;
        this.produto = produto;
        this.quantidade = quantidade;
        this.valorTotal = valorTotal;
    }

    public int getId() {
        return this.id;
    }

    public String getProduto() {
        return this.produto;
    }

    public int getQuantidade() {
        return this.quantidade;
    }

    public double getValorTotal() {
        return this.valorTotal;
    }
}