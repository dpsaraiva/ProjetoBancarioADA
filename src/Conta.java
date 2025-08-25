import java.time.format.DateTimeFormatter;

public abstract class Conta {

    private TipoConta tipoConta;
    private int numeroConta;
    private static int contador = 1000;

    public Conta() {
        setNumeroConta();
        System.out.println("\nConta criada com sucesso!");
    }

    public void setTipoConta(TipoConta tipoConta) {
        this.tipoConta = tipoConta;
    }

    public void setNumeroConta() {
        this.numeroConta = contador;
        contador ++;
    }


    @Override
    public String toString() {
        double saldoFinal = 0.0;
        return tipoConta + "," + numeroConta + "," + saldoFinal;
    }

}
