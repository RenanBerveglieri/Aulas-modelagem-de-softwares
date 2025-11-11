package pricipal;

import heranca.*;
import java.util.Scanner;

public class UsaHeranca {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Digite o seu nome e cpf e Matricula");
        PessoaFisica pf = new PessoaFisica(teclado.nextLine(), teclado.nextLong());
        System.out.println("Nome: " + pf.getNome());
        System.out.println("CPF: " + pf.getCpf());
        Funcionario funcionario = new Funcionario("Weliito", 2343, 54321);
        System.out.println("Nome: " + funcionario.getNome());
        System.out.println("CPF: " + funcionario.getCpf());
        System.out.println("Matrícula: " + funcionario.getMatricula());
        teclado.close();
    }
}
