import java.time.LocalDate;

public class Aluguel {

    private Veiculo veiculo;
    private Cliente cliente;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private double valorTotal;

    public Aluguel(Veiculo veiculo, Cliente cliente, LocalDate dataInicio, int dias) {
        this.veiculo = veiculo;
        this.cliente = cliente;
        this.dataInicio = dataInicio;
        this.dataFim = dataInicio.plusDays(dias);
        calcularValorFinal();
    }

    public double calcularValorFinal() {
        long dias = java.time.temporal.ChronoUnit.DAYS.between(dataInicio, dataFim);
        valorTotal = veiculo.calcularValorAluguel((int) dias);
        return valorTotal;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public double getValorTotal() {
        return valorTotal;
    }
}