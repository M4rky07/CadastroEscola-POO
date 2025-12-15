public class Professor extends Pessoa {
    private String disciplina;

    public Professor(String nome, String disciplina){
        super(nome);
        this.disciplina = disciplina;
    }

    @Override
    public String getDescricao() {
        
        return "---------DADOS DO PROFESSOR---------\n"
        + "\nNome do professor: " + getNome() + 
        "\nDisciplina do professor: " + getDisciplina();
    }
    
    public String getDisciplina(){
        return disciplina;
    }
    
}
