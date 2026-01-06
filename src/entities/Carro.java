package entities;

public class Carro extends Veiculo{

    private int quantidadePortas;

    public Carro() {
        super();
    }

    public Carro(String marca, String modelo, int ano, double precoBase, int quantidadePortas) {
        super(marca, modelo, ano, precoBase);
        this.quantidadePortas = quantidadePortas;
    }

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(int quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Portas: " + quantidadePortas;
    }
}
