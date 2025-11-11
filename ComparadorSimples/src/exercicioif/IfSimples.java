package exercicioif;

/**
 *
 * @author 12525221846
 */
import java.util.Scanner;


public class IfSimples {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //Solicita a nota do usario
        System.out.println("Digite a nota do aluno: ");
        int grade = scanner.nextInt();

        //Verifica se a pessoa teve nota maior ou igual a 60
        if (grade >= 60) {
            System.out.println("O aluno foi aprovado");
        }
       System.out.println("Fim do programa.");
       
       scanner.close();
       
    }
}
