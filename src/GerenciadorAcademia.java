import java.util.ArrayList;

public class GerenciadorAcademia {

    private ArrayList<Aluno> alunos = new ArrayList<>();

    // CADASTRAR
    public void cadastrarAluno(Aluno aluno) {

        alunos.add(aluno);

        System.out.println("Aluno cadastrado!");
    }

    // LISTAR
    public void listarAlunos() {

        for (int i = 0; i < alunos.size(); i++) {

            alunos.get(i).exibirDados();

            System.out.println("----------------");
        }
    }

    // CONSULTAR
    public Aluno consultarAluno(int id) {

        for (int i = 0; i < alunos.size(); i++) {

            if (alunos.get(i).getId() == id) {
                return alunos.get(i);
            }
        }

        return null;
    }

    // ATUALIZAR
    public void atualizarAluno(int id, String nome, int idade) {

        Aluno aluno = consultarAluno(id);

        if (aluno != null) {

            aluno.setNome(nome);
            aluno.setIdade(idade);

            System.out.println("Aluno atualizado!");

        } else {
            System.out.println("Aluno não encontrado!");
        }
    }

    // DESATIVAR
    public void desativarAluno(int id, boolean possuiMatriculaAtiva) {

        Aluno aluno = consultarAluno(id);

        if (aluno != null) {

            if (possuiMatriculaAtiva == false) {

                aluno.desativar();

                System.out.println("Aluno desativado!");

            } else {
                System.out.println("Aluno possui matrícula ativa!");
            }

        } else {
            System.out.println("Aluno não encontrado!");
        }
    }
}