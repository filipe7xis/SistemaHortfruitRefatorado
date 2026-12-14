package modelo;

public class Fornecedor {

    private int id;
    private String nome;
    private String telefone;

    public Fornecedor(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }


    public String Fornecedor() {
        return this.telefone;
    }

    public String getNome() {
        return this.nome;
    }

    public String getTelefone() {
        return this.telefone;
    }

}
