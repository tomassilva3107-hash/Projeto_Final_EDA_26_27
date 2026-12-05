<<<<<<< HEAD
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
=======
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author tomas
 */
public class BigInteiroTest {

    public BigInteiroTest() {
    }

    @BeforeClass
    public static void setUpClass() {
    }

    @AfterClass
    public static void tearDownClass() {
    }

    @Before
    public void setUp() {
    }

    @After
    public void tearDown() {
    }

    @Test
    public void testConstrutorVazio() {
        System.out.println("BigInteiro()");
        BigInteiro b = new BigInteiro();
        assertNotNull(b);
    }

    @Test
    public void testConstrutorStringValida() {
        System.out.println("BigInteiro(String) valida");
        assertNotNull(new BigInteiro("0"));
        assertNotNull(new BigInteiro("1"));
        assertNotNull(new BigInteiro("123"));
        assertNotNull(new BigInteiro("000123"));
        assertNotNull(new BigInteiro("999999999"));
        assertNotNull(new BigInteiro("1000000000"));
        assertNotNull(new BigInteiro("123456789012345678901234567890"));
        assertNotNull(new BigInteiro("  42  "));
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorNull() {
        System.out.println("BigInteiro(null)");
        new BigInteiro(null);
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorStringVazia() {
        System.out.println("BigInteiro(\"\")");
        new BigInteiro("");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorSoEspacos() {
        System.out.println("BigInteiro(\"   \")");
        new BigInteiro("   ");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorLetras() {
        System.out.println("BigInteiro(\"abc\")");
        new BigInteiro("abc");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorLetraNoMeio() {
        System.out.println("BigInteiro(\"12a3\")");
        new BigInteiro("12a3");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorEspacoNoMeio() {
        System.out.println("BigInteiro(\"1 2\")");
        new BigInteiro("1 2");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorDecimal() {
        System.out.println("BigInteiro(\"12.5\")");
        new BigInteiro("12.5");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorSoSinal() {
        System.out.println("BigInteiro(\"-\")");
        new BigInteiro("-");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorNotacaoCientifica() {
        System.out.println("BigInteiro(\"1e5\")");
        new BigInteiro("1e5");
>>>>>>> 8bcb1d4d4101d5a4605028884c9889145810d10266693130238f25991bafd57a
    }
}