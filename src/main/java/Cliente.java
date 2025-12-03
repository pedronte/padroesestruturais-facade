public class Cliente {

    public boolean emprestimo() {
        return CreditoFacade.verificarEmprestimo(this);
    }
}
