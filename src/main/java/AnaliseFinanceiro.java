public class AnaliseFinanceiro extends Analise {

    private final static AnaliseFinanceiro analiseFinanceiro = new AnaliseFinanceiro();

    private AnaliseFinanceiro() {};

    public static AnaliseFinanceiro getInstancia() {
        return analiseFinanceiro;
    }
}
