package Academia;

public class Funcionario extends Pessoa {

    private double salario;
    private String cargo;

    public Funcionario() {}

    public Funcionario(String nome, String cpf, String telefone, double salario, String cargo) {
        super(nome, cpf, telefone);
        setSalario(salario);
        setCargo(cargo);
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario < 0) {
            this.salario = 0;
        } else {
            this.salario = salario;
        }
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        if (cargo == null || cargo.isBlank()) {
            System.out.println("Cargo inválido.");
        } else {
            this.cargo = cargo;
        }
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Funcionario: " + getNome() + " | Cargo: " + cargo + " | Salário: " + salario);
    }
}
