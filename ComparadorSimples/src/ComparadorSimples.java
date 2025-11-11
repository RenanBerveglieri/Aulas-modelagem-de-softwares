/**
 *
 * @author 12525221846
 */
public class ComparadorSimples {
    public static void main(String[] args){
        int a = 15;
        int b = 10;
   
    System.out.println("a = " + a);
    System.out.println("b = " + b);
    System.out.println();
    
    //Todas as comparações possíveis
    System.out.println("a > b: " + (a > b));  // maior que
    System.out.println("a < b: " + (a < b));  //menor que
    System.out.println("a >= b: " + (a >= b));   //maior ou igual
    System.out.println("a <= b" + (a <= b));   //menor ou igual
    System.out.println("a == b: " + (a == b));  //igual
    System.out.println("a != b: " + (a != b));  //diferente
    
    //Exemplo com texto explicativo
    System.out.println("\n=== CONCLUSÃO ===");
    if (a > b){
    System.out.println(a + " é maior que " + b);
    }
    if (a < b){
    System.out.println(a + "é menor  que " + b);
    }
    if (a == b){
    System.out.println(a + "é igual  a" + b);
    }
    if (a != b){
    System.out.println(a + "é difenrente de " + b);
    }
     
    }
}

