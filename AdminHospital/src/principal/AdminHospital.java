package principal;

import modelo.*;

public class AdminHospital {

    public static void main(String[] args) {
     Paciente paciente1= new PacientePS("Renan", 25, 1.80, 90, "Morto", 1.5);
     
     //Inserir 
   Array array= new Array();
   array.inserir(paciente1);
    }
    
}
