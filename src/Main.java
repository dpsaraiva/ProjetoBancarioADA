//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int opcao;

        Menu.apresentacao();

        do {
            try {
                opcao = Menu.telaInicial();

                if (opcao == 1) {
                    Menu.telaContaCorrente();
                } else if (opcao == 2) {
                    Menu.telaContaPoupanca();
                } else if (opcao == 9) {
                    break;
                } else if (opcao != 0) {
                    System.out.println("Opção inválida. Por favor, escolha 1, 2 ou 9.");
                }

            }catch(Exception e){
                    throw new RuntimeException(e);
                }
        }
        while (opcao != 0);

        System.out.println("Fim da Operação");

    }
}