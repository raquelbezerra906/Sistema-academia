public class Main {

    public static void main(String[] args) {

        GerenciadorAcademia academia = new GerenciadorAcademia();

        // CADASTRANDO ALUNO
        Aluno aluno1 = new Aluno(
                1,
                "Ana",
                20,
                "12345678900",
                "83999999999"
        );

        academia.cadastrarAluno(aluno1);

        // CADASTRANDO ALUNO INVÁLIDO
        Aluno aluno2 = new Aluno(
                2,
                "Pedro",
                12,
                "98765432100",
                "84988888888"
        );

        // LISTANDO
        System.out.println("\n--- ALUNOS ---");
        academia.listarAlunos();

        // CONSULTANDO
        System.out.println("\n--- CONSULTA ---");

        Aluno encontrado = academia.consultarAluno(1);

        if (encontrado != null) {
            encontrado.exibirDados();
        }

        // ATUALIZANDO
        System.out.println("\n--- ATUALIZAÇÃO ---");

        academia.atualizarAluno(1, "Ana Silva", 21);

        // TENTANDO DESATIVAR COM MATRÍCULA ATIVA
        System.out.println("\n--- DESATIVAÇÃO ---");

        academia.desativarAluno(1, true);

        // DESATIVANDO SEM MATRÍCULA ATIVA
        academia.desativarAluno(1, false);
    }
}