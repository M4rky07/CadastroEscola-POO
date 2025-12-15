import java.util.ArrayList;
import java.util.List;
public class Gerenciamento {
    private List<Pessoa> pessoas;

    public Gerenciamento(){
        pessoas = new ArrayList<>();
    }

    public void adicionarPessoas(Pessoa pessoa){
        pessoas.add(pessoa);
    }

    public Pessoa buscarPorPessoa(String nome){
        for(Pessoa pessoa : pessoas){
            if(pessoa.getNome().equals(nome)){
                return pessoa;

            }

        } return null;

    }

    public void listarPessoas(){
        for(Pessoa pessoa : pessoas){
            System.out.println(pessoa.getDescricao());
        }
    }












}
