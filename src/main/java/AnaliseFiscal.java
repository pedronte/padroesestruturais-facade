public class AnaliseFiscal extends Analise {

    private final static AnaliseFiscal analiseFiscal = new AnaliseFiscal();

    private AnaliseFiscal() {};

    public static AnaliseFiscal getInstancia() {
        return analiseFiscal;
    }
}
