public class Aluno {
    private String nome;
    private String email;
    private int idade;
    private int matricula;

    public Aluno(String nome, String email){
        this.nome = nome;
        this.email = email;
    }

    public Aluno(String nome, String email, int idade, int matricula){
        this.nome = nome;
        this.email = email;
        this.idade = idade;
        this.matricula = matricula;
    }

    public String getNome(){
        return nome;
    }

    public String getEmail(){
        return email;
    }

    public int getIdade(){
        return idade;
    }

    public int getMatricula(){
        return matricula;
    }

}

public class Main{
    public static void main(){
        ;
    }
}