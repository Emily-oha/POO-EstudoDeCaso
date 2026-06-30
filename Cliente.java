public class Cliente extends Pessoa {

    private String cnh;

    public Cliente(String nome, String cpf, String telefone, String cnh) {
        super(nome, cpf, telefone);
        this.cnh = cnh;
    }

    public String getCnh() {
        return cnh;
    }

    public void setCnh(String cnh) {
        this.cnh = cnh;
    }
}