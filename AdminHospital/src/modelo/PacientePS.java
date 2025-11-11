package modelo;

//TAD- tipo abstrato de dados 
//Subclasse de Paciente 
public class PacientePS extends Paciente{
   private String prioridade;
   private double tempoAtendimento;
   
   public PacientePS() {
   }
   
   public PacientePS(String nome, int idade, double altura, double peso,String prioridade, double tempoAtendimento){
   super(nome, idade, altura, peso);
   this.prioridade = prioridade;
   this.tempoAtendimento = tempoAtendimento;
   
   }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public double getTempoAtendimento() {
        return tempoAtendimento;
    }

    public void setTempoAtendimento(double tempoAtendimento) {
        this.tempoAtendimento = tempoAtendimento;
    }
   
   
}
