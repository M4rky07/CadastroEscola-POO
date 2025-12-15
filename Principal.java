public class Principal {
    public static void main (String[] args){
        Gerenciamento gerenciamento = new Gerenciamento();
        Professor prof1 = new Professor("Júnior", "POO");
        Professor prof2 = new Professor("Jean", "Matematica");
        Aluno aluno1 = new Aluno("Anderson", "53665436445");
        Aluno aluno2 = new Aluno("Helena", "3265473656676");

        gerenciamento.adicionarPessoas(prof1);
        gerenciamento.adicionarPessoas(aluno2);
        gerenciamento.adicionarPessoas(prof2);
        gerenciamento.adicionarPessoas(aluno1);
        
        System.out.println("---------Listando todos--------------");

       // gerenciamento.listarPessoas();

        System.out.println("-----------BUSCANDO POR NOME--------------");

       Pessoa buscar = gerenciamento.buscarPorPessoa("Helena");

       System.out.println(buscar.getDescricao());


    }
}
