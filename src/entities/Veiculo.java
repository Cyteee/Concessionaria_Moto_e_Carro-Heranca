package entities;

public class Veiculo {

    private String marca;
    private String modelo;
    private int ano;
    protected double precoBase;

    public Veiculo() {
    }

    public Veiculo(String marca, String modelo, int ano, double precoBase) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.precoBase = precoBase;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        this.precoBase = precoBase;
    }

    public void aplicarDesconto(){
        this.precoBase = this.precoBase - 1000.00;
        System.out.println("Desconto aplicado!, Novo preco: " + this.precoBase);
    }

    public void empinar(){
        System.out.println("A moto esta empinando!");
    }

    @Override
    public String toString() {
        return "Marca: " + getMarca() +
                ", Modelo: " + getModelo() +
                ", Ano: " + getAno() +
                ", Preco: " + String.format("%.2f", precoBase);
    }
}
