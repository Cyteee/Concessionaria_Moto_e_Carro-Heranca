package entities;

public class Moto extends Veiculo{

    private int cilindradas;

    public Moto() {
        super();
    }

    public Moto(String marca, String modelo, int ano, double precoBase, int cilindradas) {
        super(marca, modelo, ano, precoBase);
        this.cilindradas = cilindradas;
    }



    @Override
    public String toString() {
        return super.toString()
                + ", Cilindradas: " + cilindradas;
    }
}
