public class Main {
    public static void main(String[] args) {
        // Criando um objeto Aluno
        Aluno aluno1 = new Aluno("João", 19, "Engenharia");

        // Exibindo informações iniciais
        aluno1.exibirInformacoes();

        // Matriculando o aluno
        aluno1.matricular();

        // Cadastrando as notas
        aluno1.cadastrarNotas(8.0, 7.5);

        // Verificando a aprovação do aluno
        aluno1.verificarAprovacao();

        // Exibindo informações após cadastrar notas
        aluno1.exibirInformacoes();
    }
}