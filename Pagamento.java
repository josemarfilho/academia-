package Academia;

public class Pagamento {

    private Aluno aluno;
    private double valor;
    private String data; 

    public Pagamento() {}

    public Pagamento(Aluno aluno, double valor, String data) {
        setAluno(aluno);
        setValor(valor);
        setData(data);
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        if (aluno == null) {
            System.out.println("Aluno não pode ser nulo.");
        } else {
            this.aluno = aluno;
        }
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {

        if (valor < 0) {
            System.out.println("Valor do pagamento não pode ser negativo.");
            this.valor = 0; 
        } else {
            this.valor = valor;
        }
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {

        if (data == null || data.isBlank()) {
            System.out.println("Data inválida. Definindo data como 'Indefinida'.");
            this.data = "Indefinida";
        } else {
            this.data = data;
        }
    }
}