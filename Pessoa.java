package Academia;

public abstract class Pessoa {

    private String nome;
    private String cpf;
    private String telefone;

    public Pessoa() {}

    public Pessoa(String nome, String cpf, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if(nome == null || nome.isBlank()) {
            System.out.println("Nome não pode ser vazio.");
        }
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }


    public void setCpf(String cpf) {
        if(cpf == null || cpf.length() != 11) {
            System.out.println("CPF inválido! Deve ter 11 dígitos.");
        }


        for (int i = 0; i < cpf.length(); i++) {
            if(!Character.isDigit(cpf.charAt(i))) {
                System.out.println("CPF deve conter apenas números.");
            }
        }

        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        if(telefone == null || telefone.length() < 8) {
            System.out.println("Telefone inválido.");
        }
        this.telefone = telefone;
    }

    public abstract void mostrarInfo();
}
