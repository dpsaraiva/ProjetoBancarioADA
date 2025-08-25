import java.time.LocalDateTime;
import java.util.Scanner;

public class Operacao {

    private String tipoOperacao;
    private double valor;
    private LocalDateTime dataComHora;
    private double saldo;
    private double limite;

    public Operacao(String tipoOperacao, double valor, LocalDateTime dataComHora, double saldo, double limite) {
        this.tipoOperacao = tipoOperacao;
        this.valor = valor;
        this.dataComHora = dataComHora;
        this.saldo = saldo;
        this.limite = limite;
    }


    public static void depositar(){
        String tipoOperacao = "Deposito";
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o CPF da conta que será realizado o deposito: ");
        String cpf = sc.nextLine();
        boolean existe = BancoDeDados.contaCadastrada(cpf);

        if(existe) {
            System.out.println("Digite o valor para deposito: ");
            double deposito = sc.nextDouble();
            BancoDeDados.atualizarSaldoConta (tipoOperacao, cpf, deposito);
            System.out.println("Deposito feito com sucesso");
        } else {
            System.out.println("Essa conta não está cadastrada.");
        }

    }

    public static void sacar(){
        String tipoOperacao = "Saque";
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o CPF da conta que será realizado o saque: ");
        String cpf = sc.nextLine();
        boolean existe = BancoDeDados.contaCadastrada(cpf);

        if (existe) {
            System.out.println("Digite o valor para saque: ");
            double saque = sc.nextDouble();
            double saldoAtual = BancoDeDados.getSaldoConta(cpf);

            if (saque <= saldoAtual) {
                BancoDeDados.atualizarSaldoConta (tipoOperacao ,cpf, (saque * -1));

                System.out.print("Contando as notas");
                for (int i = 0; i < 4; i++) {
                    try {
                        System.out.print(".");
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                System.out.println();
                System.out.println("Retire seu dinheiro.");
            }
            else {
                System.out.println("Saldo insuficiente.");
            }
        } else {
            System.out.println("Essa conta não está cadastrada.");
        }

    }

    public static void sacar(String cpf, double saque){
        String tipoOperacao = "Saque";
        boolean existe = BancoDeDados.contaCadastrada(cpf);

        if (existe) {
            double saldoAtual = BancoDeDados.getSaldoConta(cpf);

            if (saque <= saldoAtual) {
                BancoDeDados.atualizarSaldoConta (tipoOperacao ,cpf, (saque * -1));

                System.out.print("Contando as notas");
                for (int i = 0; i < 4; i++) {
                    try {
                        System.out.print(".");
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                System.out.println();
                System.out.println("Retire seu dinheiro.");
            }
            else {
                System.out.println("Saldo insuficiente.");
            }
        } else {
            System.out.println("Essa conta não está cadastrada.");
        }

    }

    public static void sacarChequeEspecial() {
        String tipoOperacao = "Limite";
        double limiteChequeEspecial = ContaCorrente.getChequeEspecial();
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o CPF da conta que será realizado o saque: ");
        String cpf = sc.nextLine();
        boolean existe = BancoDeDados.contaCadastrada(cpf);

        if (existe) {
            System.out.println("Digite o valor para saque: ");
            double saque = sc.nextDouble();
            double saldoAtual = BancoDeDados.getSaldoConta(cpf);

            if (saque <= saldoAtual) {
                System.out.println("Seu saque será debitado do saldo da conta");
                Operacao.sacar(cpf, saque);
            } else if ((saque - saldoAtual) <= limiteChequeEspecial) {
                BancoDeDados.atualizarSaldoConta(tipoOperacao, cpf, (saque * -1));
                System.out.print("Contando as notas");
                for (int i = 0; i < 4; i++) {
                    try {
                        System.out.print(".");
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                System.out.println();
                System.out.println("Retire seu dinheiro.");
            } else {
                System.out.printf("Seu limite de Cheque Especial é R$ %,.2f\n", limiteChequeEspecial);
            }
        } else {
            System.out.println("Essa conta não está cadastrada.");
        }
    }


    @Override
    public String toString() {
        return  tipoOperacao + "," + valor + "," + dataComHora + "," + saldo + "," + limite;
    }
}
