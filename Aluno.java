public class Aluno extends Pessoa {
    private String matricula;

    public Aluno(String nome, String matricula){
        super(nome);
        this.matricula = matricula;
    }

    @Override
    public String getDescricao() {
        
        return "---------DADOS DO ALUNO---------\n"
        + "\nNome do aluno: " + getNome() + 
        "\nMatricula do aluno: " + matricula;
    }
    
}
