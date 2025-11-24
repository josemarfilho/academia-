package Academia;

public class Instrutor extends Pessoa {

    private String especialidade;
    private int nivel;

    public Instrutor() {}

    public Instrutor(String nome, String cpf, String telefone, String especialidade, int nivel) {
        super(nome, cpf, telefone);
        setEspecialidade(especialidade);
        setNivel(nivel);

    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        if (especialidade == null || especialidade.isBlank()) {
            System.out.println("Especialidade inválida.");
        } else {
            this.especialidade = especialidade;
        }
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        if (nivel < 1) {
            nivel = 1;
        } else if (nivel > 3) {
            nivel = 3;
        }
        this.nivel = nivel;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Instrutor: " + getNome() + " | Especialidade: " + especialidade + " | Nível: " + nivel);
    }
}
