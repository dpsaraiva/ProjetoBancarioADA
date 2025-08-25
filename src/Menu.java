import java.time.LocalDateTime;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {

    public static void apresentacao() {
        System.out.println("\n**************************************************");
        System.out.println("*         Bem vindo ao seu Banco Digital         *");
        System.out.println("**************************************************\n");
    }

    public static int telaInicial() {
        System.out.println("Escolha uma das opções abaixo: ");
        System.out.println("1 - Conta Corrente");
        System.out.println("2 - Conta Poupança");
        System.out.println("9 - Sair");
        System.out.println("Digite sua opção: ");

        try {
            Scanner sc = new Scanner(System.in);
            int opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1 || opcao == 2 || opcao == 9) {
                return opcao;
            } else {
                System.out.println("Opção inválida. Digite apenas 1, 2 ou 9.");
            }

            } catch (InputMismatchException e) {}

        return 3;
    }

    public static void telaContaCorrente() {

        int opcaoCC;

        do {
            System.out.println("\nEscolha uma das opções abaixo: ");
            System.out.println("1 - Extrato Conta-Corrente");
            System.out.println("2 - Saque");
            System.out.println("3 - Cheque Especial");
            System.out.println("4 - Depósito");
            System.out.println("5 - Criar Conta-Corrente");
            System.out.println("9 - Voltar");
            System.out.println("Digite sua opção: ");

            try {
                Scanner sc = new Scanner(System.in);
                opcaoCC = sc.nextInt();

                switch (opcaoCC) {
                    case 1:
                        //Função Extrato
                        System.out.println("Digite o CPF da conta do extrato: ");
                        sc.nextLine();
                        String cpfExtrato = sc.nextLine();
                        BancoDeDados.listarTransacoes(cpfExtrato);
                        System.out.println("------------------------------------------------------------");
                        break;
                    case 2:
                        //Função Saque
                        Operacao.sacar();
                        System.out.println("------------------------------------------------------------");
                        break;
                    case 3:
                        //Função Cheque Especial
                        Operacao.sacarChequeEspecial();
                        System.out.println("------------------------------------------------------------");
                        break;
                    case 4:
                        //Função Depósito
                        Operacao.depositar();
                        System.out.println("------------------------------------------------------------");
                        break;
                    case 5:
                        // Cria conta corrente
                        Usuario usuario = new Usuario();
                        String cpf = usuario.getCpf();
                        BancoDeDados bdUsuario = new BancoDeDados(usuario, cpf);
                        Boolean cadastroExiste =  bdUsuario.usuarioCadastrado(usuario);
                        if (cadastroExiste) {
                            System.out.println("CPF já cadastrado");
                            break;
                        }
                        bdUsuario.criarTxt();
                        bdUsuario.add(usuario);
                        ContaCorrente cc = new ContaCorrente();
                        BancoDeDados bdConta = new BancoDeDados(cc, cpf);
                        bdConta.criarTxt();
                        bdConta.add(cc);
                        Operacao operacao = new Operacao("----", 0.0, LocalDateTime.now(), 0.0, ContaCorrente.getChequeEspecial());
                        BancoDeDados bdOperacao = new BancoDeDados(operacao, cpf);
                        bdOperacao.criarTxt();
                        bdOperacao.add(operacao);
                        System.out.println("------------------------------------------------------------");
                        break;
                    case 9:
                        System.out.println("Voltando ao menu anterior...\n");
                        break;
                    default:
                        System.out.println("Opção Inválida, digite novamente");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Digite apenas números.");
                opcaoCC = -1;
            }

        } while (opcaoCC != 9);

    }

    public static void telaContaPoupanca() {

        int opcaoCP;

        do {
            System.out.println("\nEscolha uma das opções abaixo: ");
            System.out.println("1 - Extrato Conta-Poupança");
            System.out.println("2 - Saque");
            System.out.println("3 - Depósito");
            System.out.println("4 - Criar Conta-Poupança");
            System.out.println("9 - Voltar");
            System.out.println("Digite sua opção: ");

            try {
                Scanner sc = new Scanner(System.in);
                opcaoCP = sc.nextInt();

                switch (opcaoCP) {
                    case 1:
                        //Função Extrato
                        System.out.println("Digite o CPF da conta do extrato: ");
                        sc.nextLine();
                        String cpfExtrato = sc.nextLine();
                        BancoDeDados.listarTransacoes(cpfExtrato);
                        System.out.println("------------------------------------------------------------");
                        break;
                    case 2:
                        //Função Saque
                        Operacao.sacar();
                        System.out.println("------------------------------------------------------------");
                        break;
                    case 3:
                        //Função Depósito"
                        Operacao.depositar();
                        System.out.println("------------------------------------------------------------");
                        break;
                    case 4:
                        // Cria Conta Poupança
                        Usuario usuario = new Usuario();
                        String cpf = usuario.getCpf();
                        BancoDeDados bdUsuario = new BancoDeDados(usuario, cpf);
                        Boolean cadastroExiste =  bdUsuario.usuarioCadastrado(usuario);
                        if (cadastroExiste) {
                            System.out.println("CPF já cadastrado");
                            break;
                        }
                        bdUsuario.criarTxt();
                        bdUsuario.add(usuario);
                        ContaPoupanca cp = new ContaPoupanca();
                        BancoDeDados bdConta = new BancoDeDados(cp, cpf);
                        bdConta.criarTxt();
                        bdConta.add(cp);
                        Operacao operacao = new Operacao("----", 0.0, LocalDateTime.now(), 0.0, 0.0);
                        BancoDeDados bdOperacao = new BancoDeDados(operacao, cpf);
                        bdOperacao.criarTxt();
                        bdOperacao.add(operacao);
                        System.out.println("------------------------------------------------------------");
                        break;
                    case 9:
                        System.out.println("Voltando ao menu anterior...\n");
                        break;
                    default:
                        System.out.println("Opção Inválida, digite novamente");
                }
            }catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Digite apenas números.");
                opcaoCP = -1;
            }

        } while (opcaoCP != 9);

    }


}
