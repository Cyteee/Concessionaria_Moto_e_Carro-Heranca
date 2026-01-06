import entities.Carro;
import entities.Moto;
import entities.Veiculo;

void main() {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    Veiculo carro = new Carro("Honda", "Civic", 2020, 102000.00, 4);
    Veiculo moto = new Moto("Honda", "CB500", 2026, 60000.00, 500);

    System.out.println("Veiculos em estoque: ");
    System.out.println(carro);
    System.out.println(moto);

    System.out.println();
    System.out.println("Acoes:");
    System.out.println();
    System.out.println("Aplicando desconto no Civic...");
    carro.aplicarDesconto();
    System.out.println("Efetivando teste de qualidade na moto...");
    moto.empinar();

    System.out.println();
    System.out.println("Valor atualizado do carro: " + carro);

    sc.close();
}