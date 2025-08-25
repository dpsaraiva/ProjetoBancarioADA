public class ContaCorrente extends Conta{


    public ContaCorrente() {
        super();
        super.setTipoConta(TipoConta.CORRENTE);
    }

    public static double getChequeEspecial() {
        return 600.0;
    }

    @Override
    public String toString() {
        return super.toString() + "," + getChequeEspecial();
    }
}
