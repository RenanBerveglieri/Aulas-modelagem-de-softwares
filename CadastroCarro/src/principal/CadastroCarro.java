package principal;

import modelo.Carro;
import java.util.Scanner;

public class CadastroCarro {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        

        System.out.println("informe: Modelo e preço");
        String modelo=teclado.next();
        double preco=teclado.nextDouble();
        
        Carro carro1 = new Carro(modelo, preco);
        //Exiba as informações de modelo e preço
        
        teclado.close();
    }

}
