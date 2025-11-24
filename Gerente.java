package Academia;

public class Gerente extends Funcionario {

    private double bonus;

    public Gerente() {}

    public Gerente(String nome, String cpf, String telefone, double salario, String cargo, double bonus) {
        super(nome, cpf, telefone, salario, cargo);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        if (bonus < 0) {
            this.bonus = 0;
        } else {
            this.bonus = bonus;
        }
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Gerente: " + getNome() + " | Cargo: " + getCargo() + " | Salário: " + getSalario() + " | Bônus: " + bonus);
    }
}
