# Sistema de Gerenciamento de Academia

## Sobre o projeto

Este projeto foi desenvolvido como atividade acadêmica do curso de **Análise e Desenvolvimento de Sistemas (ADS)**, utilizando a linguagem Java e aplicando conceitos de Programação Orientada a Objetos (POO).

O objetivo é desenvolver um sistema para auxiliar no gerenciamento de uma academia, organizando informações de alunos, matrículas, planos e avaliações físicas.

## Funcionalidades

- Cadastro de alunos;
- Listagem e consulta de alunos;
- Atualização dos dados dos alunos;
- Desativação de alunos;
- Validação da idade mínima de 14 anos;
- Controle dos status de matrícula;
- Cálculo do IMC por meio da avaliação física.

## Tecnologias utilizadas

- **Java** — linguagem de programação;
- **IntelliJ IDEA** — ambiente de desenvolvimento (IDE).

## Conceitos de Programação Orientada a Objetos

Durante o desenvolvimento, são aplicados os seguintes conceitos:

- **Encapsulamento:** proteção dos atributos por meio de modificadores de acesso e métodos getters e setters.
- **Construtores:** inicialização dos objetos.
- **Enum:** representação dos possíveis status de matrícula.
- **Composição:** utilização da classe de avaliação física como parte da matrícula.
- **ArrayList:** armazenamento e gerenciamento de coleções de objetos.

## Organização do projeto

As principais classes do projeto incluem:

| Classe | Responsabilidade |
|---|---|
| `Aluno` | Armazenar e gerenciar os dados dos alunos. |
| `AvaliacaoFisica` | Armazenar dados físicos e calcular o IMC. |
| `StatusMatricula` | Representar os status de matrícula. |
| `GerenciadorAcademia` | Reunir operações de gerenciamento do sistema. |
| `Matricula` | Representar as matrículas dos alunos. |
| `Plano` | Representar os planos da academia. |

## Como executar

1. Clone ou baixe este repositório.
2. Abra o projeto no IntelliJ IDEA.
3. Aguarde o carregamento dos arquivos Java.
4. Execute a classe `Main`.
5. Utilize o menu apresentado no console para interagir com o sistema.

## Objetivo acadêmico

Este projeto tem como finalidade colocar em prática os conhecimentos adquiridos na disciplina de Programação Orientada a Objetos, desenvolvendo a lógica de programação, a organização de classes e a aplicação dos conceitos fundamentais de Java.

---

**Desenvolvido como projeto acadêmico do curso de Análise e Desenvolvimento de Sistemas (ADS).**
