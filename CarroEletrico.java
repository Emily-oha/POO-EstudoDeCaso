public class CarroEletrico extends Carro {

    private int nivelBateria;

    public CarroEletrico(String placa, String marca, String modelo,
                         int ano, double valorDiaria,
                         int numeroPortas) {

        super(placa, marca, modelo, ano, valorDiaria,
              numeroPortas, "Elétrico");

        this.nivelBateria = 100;
    }

    public void carregarBateria() {
        nivelBateria = 100;
    }

    public int getNivelBateria() {
        return nivelBateria;
    }

    public void setNivelBateria(int nivelBateria) {
        this.nivelBateria = nivelBateria;
    }
}