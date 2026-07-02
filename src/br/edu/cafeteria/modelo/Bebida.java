package br.edu.cafeteria.modelo;

public class Bebida extends Produto {
    private String tamanho; // Ex: "P", "M", "G"
    private int quantidadeCafeinaMg;

    public Bebida(String codigo, String nome, double precoBase, int quantidadeEstoque, 
                  String tamanho, int quantidadeCafeinaMg) {
        super(codigo, nome, precoBase, quantidadeEstoque);
        this.tamanho = tamanho;
        this.quantidadeCafeinaMg = quantidadeCafeinaMg;
    }

    public String getTamanho() { return tamanho; }
    public void setTamanho(String tamanho) { this.tamanho = tamanho; }

    public int getQuantidadeCafeinaMg() { return quantidadeCafeinaMg; }
    public void setQuantidadeCafeinaMg(int quantidadeCafeinaMg) { this.quantidadeCafeinaMg = quantidadeCafeinaMg; }
}