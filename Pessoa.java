public abstract class  Pessoa implements Descritivel {
    private String nome;
    public Pessoa(String nome){
        this.nome = nome;
    }

    public String getNome(){
        return nome;
    }
    
}
