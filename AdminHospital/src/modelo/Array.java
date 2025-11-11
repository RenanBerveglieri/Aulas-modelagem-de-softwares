package modelo;




public class Array implements Operacoes {
private Paciente[] lista=new Paciente[3];
     private int contador=0;
        
    @Override//sobrescrever
    public void inserir(Paciente paciente) {
        lista[contador]=paciente;
        contador++;
    }

}
   