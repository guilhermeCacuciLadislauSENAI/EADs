public class Aluno {

    private String nome, curso;
    private int idade;
    private boolean matriculado;
    private double nota1, nota2;

    // Construtor
    public Aluno(String nome, int idade, String curso) {
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.matriculado = false;  // Inicializa matrícula como inativa
        this.nota1 = 0.0;  // Inicializa notas como 0
        this.nota2 = 0.0;
    }

    // Métodos Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    // Métodos para matricular e cancelar matrícula
    public void matricular() {
        if (!this.matriculado) {
            this.matriculado = true;
            System.out.println("Aluno matriculado com sucesso!");
        } else {
            System.out.println("O aluno já está matriculado!");
        }
    }

    public void cancelarMatricula() {
        if (!this.matriculado) {
            System.out.println("O aluno já está com a matrícula inativa.");
        } else {
            this.matriculado = false;
            System.out.println("Matrícula cancelada.");
        }
    }

    // Metodo para verificar maioridade
    public void verificarMaioridade() {
        if (this.idade > 17) {
            System.out.println("O aluno é maior de idade.");
        } else {
            System.out.println("O aluno é menor de idade.");
        }
    }

    // Metodo para cadastrar notas
    public void cadastrarNotas(double nota1, double nota2) {
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    // Metodo para calcular a média
    public double calcularMedia() {
        if (this.nota1 == 0.0 && this.nota2 == 0.0) {
            System.out.println("Notas não cadastradas.");
            return 0;  // Retorna 0 caso as notas não tenham sido cadastradas
        } else {
            return (this.nota1 + this.nota2) / 2;  // Calcula a média
        }
    }

    // Metodo para verificar aprovação
    public void verificarAprovacao() {
        double media = calcularMedia();
        if (media > 6.0) {
            System.out.println("Aprovado! Média: " + media);
        } else if (media < 6.0) {
            System.out.println("Reprovado! Média: " + media);
        } else {
            System.out.println("Notas não cadastradas!");
        }
    }

    // Metodo para exibir informações do aluno
    public void exibirInformacoes() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Curso: " + this.curso);
        System.out.println("Idade: " + this.idade);
        System.out.println("Matriculado: " + (this.matriculado ? "Sim" : "Não"));
        System.out.println("Nota 1: " + this.nota1);
        System.out.println("Nota 2: " + this.nota2);
        System.out.println("Média: " + calcularMedia());
    }
}
