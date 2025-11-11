package escola;

public class Aluno {

    private String nome;//Não permite acesso fora dessa classe
    private long ra;
    private float nota;

    //Métodos acessores (Getters and setters)
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setRa(long ra) {
        this.ra = ra;
    }

    public long getRa() {
        return ra;
    }

    public void setNota(float nota) {
        if (nota >= 0 && nota <= 10) {
            this.nota = nota;
        } else {
            System.err.println("Nota inválida!");
        }
    }

    public float getNota() {
        return nota;
    }
}
