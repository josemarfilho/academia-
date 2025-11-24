package Academia;


public class AvaliacaoFisica {

    private Aluno aluno;
    private double peso;
    private double altura;

    public AvaliacaoFisica(Aluno aluno, double peso, double altura) {
        this.aluno = aluno;
        this.peso = peso;
        this.altura = altura;
    }

    public double calcularIMC() {
        if (altura <= 0) return 0;
        return peso / (altura * altura);
    }

    public void mostrarAvaliacao() {
        System.out.println("=== Avaliação Física ===");
        System.out.println("Aluno: " + aluno.getNome());
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Altura: " + altura + " m");
        System.out.println("IMC: " + String.format("%.2f", calcularIMC()));
    }
}

