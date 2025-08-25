import java.util.Scanner;

public class Usuario {

    private String cpf;
    private String nomeTitular;

    public Usuario() {
        setCpf();
        setNomeTitular();
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite seu CPF: ");
        this.cpf = sc.nextLine();
    }

    public void setNomeTitular() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        this.nomeTitular = sc.nextLine();
    }

    @Override
    public String toString() {
        return cpf + "," + nomeTitular;
    }
}
