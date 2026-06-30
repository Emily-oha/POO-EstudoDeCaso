public class Moto extends Veiculo {

    private int cilindradas;

    public Moto(String placa, String marca, String modelo,
                int ano, double valorDiaria,
                int cilindradas) {

        super(placa, marca, modelo, ano, valorDiaria);

        this.cilindradas = cilindradas;
    }

    @Override
    public double calcularValorAluguel(int dias) {
        return getValorDiaria() * dias;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }
}
