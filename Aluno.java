package Academia;

import java.util.ArrayList;

public class Aluno extends Pessoa {

    private int matricula;
    private ArrayList<String> treinos = new ArrayList<>();


    public Aluno() {}


    public Aluno(String nome, String cpf, String telefone, int matricula) {
        super(nome, cpf, telefone);
        setMatricula(matricula);
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        if(matricula <= 0) {
            System.out.println("Matrícula precisa ser maior que zero.");
        }
        this.matricula = matricula;
    }


    public String buscarTreino(String nomeTreino) {
        for (String t : treinos) {
            if(t.equalsIgnoreCase(nomeTreino)) {
                return "Treino encontrado: " + t;
            }
        }
        return "Treino não encontrado.";
    }

    public void adicionarTreino(String treino) {
        treinos.add(treino);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Aluno: " + getNome() + " | Matrícula: " + matricula);
    }
}
