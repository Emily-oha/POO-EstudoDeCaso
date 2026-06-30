import java.time.LocalDate;

public class ProgramaLocadora {

    public static void main(String[] args) {

        Cliente cliente = new Cliente(
                "Emily Soares",
                "123.456.789-00",
                "99999-9999",
                "12345678901");

        Carro carro = new Carro(
                "ABC-1234",
                "Toyota",
                "Corolla",
                2024,
                250.00,
                4,
                "Flex");

        Aluguel aluguel = new Aluguel(
                carro,
                cliente,
                LocalDate.now(),
                5);

        System.out.println("===== LOCADORA DE VEÍCULOS =====");

        System.out.println("Cliente: " + aluguel.getCliente().getNome());
        System.out.println("CPF: " + aluguel.getCliente().getCpf());
        System.out.println("CNH: " + aluguel.getCliente().getCnh());

        System.out.println();

        System.out.println("Veículo: " + aluguel.getVeiculo().getMarca() + " " + aluguel.getVeiculo().getModelo());
        System.out.println("Placa: " + aluguel.getVeiculo().getPlaca());

        System.out.println();

        System.out.println("Data de início: " + aluguel.getDataInicio());
        System.out.println("Data de fim: " + aluguel.getDataFim());

        System.out.println();

        System.out.println("Valor total: R$ " + aluguel.getValorTotal());
    }
}