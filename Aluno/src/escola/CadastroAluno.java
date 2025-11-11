package escola;

/**
 *
 * @author 12525221846
 */
public class CadastroAluno {

    public static void main(String[] args) {
        //Instanciar a classe Aluno
        Aluno aluno1 = new Aluno();
        //Preenchendo um Cadastro
        aluno1.setNome("Renan de Paiva Berveglieri");//Chamando o método setNome
        System.out.println("Nome: " + aluno1.getNome());

        aluno1.setNota(9.5F);
        System.out.println("Nota: " + aluno1.getNota());

        aluno1.setRa(12345678912L);
        System.out.println("Ra: " + aluno1.getRa());
       
    }

}
