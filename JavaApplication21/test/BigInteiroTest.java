import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class BigInteiroTest {

    @Test
    void construtorVazioDeveCriarObjetoNaoNulo() {
        BigInteiro expectedNotNull = new BigInteiro();
        assertNotNull(expectedNotNull);
    }

    @Test
    void stringInvalidaDeveRetornarMensagemEsperada() {
        String expectedMessage = "Inteiro não válido";

        InteiroNaoValido exception = assertThrows(
            InteiroNaoValido.class,
            () -> new BigInteiro("123a45")
        );

        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void stringVaziaDeveRetornarMensagemEsperada() {
        String expectedMessage = "Inteiro não válido";

        InteiroNaoValido exception = assertThrows(
            InteiroNaoValido.class,
            () -> new BigInteiro("   ")
        );

        assertEquals(expectedMessage, exception.getMessage());
    }
}