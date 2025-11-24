package Academia;

import java.util.ArrayList;

public class SalaTreino {

    private String nome;
    private ArrayList<Equipamento> equipamentos = new ArrayList<>();

    public SalaTreino() {}

    public SalaTreino(String nome) {
        this.nome = nome;
    }

    public String getNome() { 
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            System.out.println("Nome da sala não pode ser vazio.");
        }
        this.nome = nome;
    }

    public void adicionarEquipamento(Equipamento equipamento) {
        equipamentos.add(equipamento);
    }

    public void listarEquipamentos() {
        System.out.println("Equipamentos da sala " + nome + ":");
        for (Equipamento eq : equipamentos) {
            System.out.println("- " + eq.getNome());
        }
    }
}