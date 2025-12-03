public class CreditoFacade {
    public static boolean verificarEmprestimo(Cliente cliente) {
        if (AnaliseFinanceiro.getInstancia().verificarClienteBloqueado(cliente)) {
            return false;
        }
        if (AnaliseFiscal.getInstancia().verificarClienteBloqueado(cliente)) {
            return false;
        }
        if (AnaliseRisco.getInstancia().verificarClienteBloqueado(cliente)) {
            return false;
        }
        return true;
    }
}
