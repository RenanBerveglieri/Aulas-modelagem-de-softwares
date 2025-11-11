package modelo;

//Base (superclasse)
public abstract class Paciente {
    private String nome;
    private int idade;
    private double altura, peso, imc;
    
    public Paciente(){
    }

    public Paciente(String nome, int idade, double altura, double peso) {
        this.nome = nome;
        this.idade = idade;
        this.altura = altura;
        this.peso = peso;
    }

   
    
    
    
    
    
}
