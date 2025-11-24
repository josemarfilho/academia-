package Academia;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== SISTEMA DE ACADEMIA ===\n");


        Instrutor instrutor = new Instrutor(
                "Carlos Almeida",
                "12345678901",
                "99999-1111",
                "Musculação",
                3
        );
        instrutor.mostrarInfo();


        Aluno aluno = new Aluno(
                "João Silva",
                "98765432100",
                "88888-2222",
                101
        );
        aluno.adicionarTreino("Treino de Peito");
        aluno.adicionarTreino("Treino de Pernas");
        aluno.mostrarInfo();

        System.out.println(aluno.buscarTreino("Treino de Peito"));
        System.out.println();


        Funcionario funcionario = new Funcionario(
                "Maria Souza",
                "11223344556",
                "77777-3333",
                2500,
                "Recepcionista"
        );
        funcionario.mostrarInfo();


        Gerente gerente = new Gerente(
                "Ana Gerente",
                "44556677889",
                "66666-4444",
                4500,
                "Gerente Geral",
                500
        );
        gerente.mostrarInfo();
        System.out.println();


        Pagamento pagamento = new Pagamento(
                aluno,
                120.00,
                "10/03/2025"
        );

        System.out.println("Pagamento registrado para " + pagamento.getAluno().getNome());
        System.out.println("Valor: R$ " + pagamento.getValor());
        System.out.println("Data: " + pagamento.getData());
        System.out.println();


        SalaTreino sala = new SalaTreino("Sala de Musculação");

        Equipamento supino = new Equipamento("Supino Reto");
        Equipamento barra = new Equipamento("Barra Olímpica");

        sala.adicionarEquipamento(supino);
        sala.adicionarEquipamento(barra);

        sala.listarEquipamentos();
        System.out.println();

        Exercicio ex1 = new Exercicio("Supino Reto", 4, 10);
        Exercicio ex2 = new Exercicio("Agachamento Livre", 5, 8);

        System.out.println("Exercícios Criados:");
        System.out.println(ex1);
        System.out.println(ex2);
        System.out.println();

    
        AvaliacaoFisica avaliacao = new AvaliacaoFisica(aluno, 78.5, 1.75);
        avaliacao.mostrarAvaliacao();

        System.out.println("\n=== FIM DO SISTEMA ===");
    }
}