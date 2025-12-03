import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClienteTest {
    @Test
    void deveRetornarBloqueadoAnaliseFinanceiro() {
        Cliente cliente = new Cliente();
        AnaliseFinanceiro.getInstancia().addClienteBloqueado(cliente);

        assertEquals(false, cliente.emprestimo());
    }

    @Test
    void deveRetornarBloqueadoAnaliseFiscal() {
        Cliente cliente = new Cliente();
        AnaliseFiscal.getInstancia().addClienteBloqueado(cliente);

        assertEquals(false, cliente.emprestimo());
    }

    @Test
    void deveRetornarBloqueadoAnaliseRisco() {
        Cliente cliente = new Cliente();
        AnaliseRisco.getInstancia().addClienteBloqueado(cliente);

        assertEquals(false, cliente.emprestimo());
    }

    @Test
    void deveRetornarClienteSemBloqueio() {
        Cliente cliente = new Cliente();

        assertEquals(true, cliente.emprestimo());
    }
}
