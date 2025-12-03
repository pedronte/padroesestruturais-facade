public class AnaliseRisco extends Analise {

    private final static AnaliseRisco analiseRisco = new AnaliseRisco();

    private AnaliseRisco() {};

    public static AnaliseRisco getInstancia() {
        return analiseRisco;
    }
}
