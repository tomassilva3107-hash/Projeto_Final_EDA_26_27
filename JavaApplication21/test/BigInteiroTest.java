import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Random;
import java.math.BigInteger;

/**
 *
 * @author tomas
 */
public class BigInteiroTest {

    private static BigInteiro b(String s) {
        return new BigInteiro(s);
    }

    @Test
    public void testConstrutorVazio() {
        assertEquals("0", new BigInteiro().toString());
    }

    @Test
    public void testConstrutorValoresSimples() {
        assertEquals("0", b("0").toString());
        assertEquals("1", b("1").toString());
        assertEquals("123", b("123").toString());
        assertEquals("42", b("  42  ").toString());
    }

    @Test
    public void testConstrutorZerosAEsquerda() {
        assertEquals("123", b("000123").toString());
        assertEquals("0", b("0000").toString());
    }

    @Test
    public void testConstrutorSinais() {
        assertEquals("-5", b("-5").toString());
        assertEquals("5", b("+5").toString());
        assertEquals("0", b("-0").toString());
        assertEquals("0", b("+0").toString());
        assertEquals("0", b("-000").toString());
        assertEquals("-7", b("-0007").toString());
    }

    @Test
    public void testConstrutorFronteirasDeBloco() {
        assertEquals("999999999", b("999999999").toString());
        assertEquals("1000000000", b("1000000000").toString());
        assertEquals("1000000001", b("1000000001").toString());
        assertEquals("999999999999999999", b("999999999999999999").toString());
        assertEquals("1000000000000000000", b("1000000000000000000").toString());
    }

    @Test
    public void testConstrutorZerosNoMeioDosBlocos() {
        assertEquals("1000000001000000000", b("1000000001000000000").toString());
        assertEquals("5000000000000000007", b("5000000000000000007").toString());
        assertEquals("100000000000000000000000000", b("100000000000000000000000000").toString());
    }

    @Test
    public void testConstrutorNumeroGrande() {
        String grande = "123456789012345678901234567890123456789012345678901234567890";
        assertEquals(grande, b(grande).toString());
        assertEquals("-" + grande, b("-" + grande).toString());
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorNull() {
        new BigInteiro(null);
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorStringVazia() {
        new BigInteiro("");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorSoEspacos() {
        new BigInteiro("   ");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorLetras() {
        new BigInteiro("abc");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorLetraNoMeio() {
        new BigInteiro("12a3");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorLetraNoFim() {
        new BigInteiro("123a");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorEspacoNoMeio() {
        new BigInteiro("1 2");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorDecimal() {
        new BigInteiro("12.5");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorVirgula() {
        new BigInteiro("1,5");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorNotacaoCientifica() {
        new BigInteiro("1e5");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorSoMenos() {
        new BigInteiro("-");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorSoMais() {
        new BigInteiro("+");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorSinalDuplo() {
        new BigInteiro("--5");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorMaisMenos() {
        new BigInteiro("+-5");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorSinalNoFim() {
        new BigInteiro("5-");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorSinalSeparadoDosDigitos() {
        new BigInteiro("- 5");
    }

    @Test(expected = InteiroNaoValido.class)
    public void testConstrutorDigitoUnicode() {
        new BigInteiro("\u0661\u0662\u0663"); 
    }

    @Test
    public void testExcecaoTemMensagem() {
        try {
            new BigInteiro("abc");
            fail("Devia ter lançado InteiroNaoValido");
        } catch (InteiroNaoValido e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    public void testAbs() {
        assertEquals("5", b("-5").abs().toString());
        assertEquals("5", b("5").abs().toString());
        assertEquals("0", b("0").abs().toString());
        assertEquals("1000000000", b("-1000000000").abs().toString());
        assertEquals("123456789012345678901234567890",
                b("-123456789012345678901234567890").abs().toString());
    }

    @Test
    public void testAbsNaoAlteraOriginal() {
        BigInteiro x = b("-5");
        x.abs();
        assertEquals("-5", x.toString());
    }

    @Test
    public void testNegate() {
        assertEquals("-5", b("5").negate().toString());
        assertEquals("5", b("-5").negate().toString());
        assertEquals("0", b("0").negate().toString());
        assertEquals("5", b("5").negate().negate().toString());
    }

    @Test
    public void testNegateNaoAlteraOriginal() {
        BigInteiro x = b("5");
        x.negate();
        assertEquals("5", x.toString());
    }

    @Test
    public void testAddComZero() {
        assertEquals("0", b("0").add(b("0")).toString());
        assertEquals("5", b("0").add(b("5")).toString());
        assertEquals("5", b("5").add(b("0")).toString());
        assertEquals("-5", b("0").add(b("-5")).toString());
        assertEquals("-5", b("-5").add(b("0")).toString());
    }

    @Test
    public void testAddPositivos() {
        assertEquals("5", b("2").add(b("3")).toString());
        assertEquals("579", b("123").add(b("456")).toString());
    }

    @Test
    public void testAddNegativos() {
        assertEquals("-10", b("-4").add(b("-6")).toString());
        assertEquals("-579", b("-123").add(b("-456")).toString());
    }

    @Test
    public void testAddSinaisOpostos() {
        assertEquals("-4", b("3").add(b("-7")).toString());
        assertEquals("4", b("-3").add(b("7")).toString());
        assertEquals("4", b("7").add(b("-3")).toString());
        assertEquals("-4", b("-7").add(b("3")).toString());
    }

    @Test
    public void testAddResultadoZero() {
        assertEquals("0", b("5").add(b("-5")).toString());
        assertEquals("0", b("-5").add(b("5")).toString());
        assertEquals("0", b("123456789012345678901234567890")
                .add(b("-123456789012345678901234567890")).toString());
    }

    @Test
    public void testAddCarryEntreBlocos() {
        assertEquals("1000000000", b("999999999").add(b("1")).toString());
        assertEquals("1000000000000000000", b("999999999999999999").add(b("1")).toString());
        assertEquals("1999999998", b("999999999").add(b("999999999")).toString());
    }

    @Test
    public void testAddTamanhosDiferentes() {
        assertEquals("1000000000000000005",
                b("1000000000000000000").add(b("5")).toString());
        assertEquals("1000000000000000005",
                b("5").add(b("1000000000000000000")).toString());
    }

    @Test
    public void testAddNaoAlteraOperandos() {
        BigInteiro x = b("999999999");
        BigInteiro y = b("1");
        x.add(y);
        assertEquals("999999999", x.toString());
        assertEquals("1", y.toString());
    }

    @Test
    public void testAddComutativo() {
        BigInteiro x = b("123456789012345678901234567890");
        BigInteiro y = b("-987654321098765432109876543210");
        assertEquals(x.add(y).toString(), y.add(x).toString());
    }

    @Test
    public void testSubBasico() {
        assertEquals("-2", b("3").sub(b("5")).toString());
        assertEquals("2", b("5").sub(b("3")).toString());
        assertEquals("0", b("7").sub(b("7")).toString());
        assertEquals("8", b("3").sub(b("-5")).toString());
        assertEquals("-8", b("-3").sub(b("5")).toString());
        assertEquals("2", b("-3").sub(b("-5")).toString());
    }

    @Test
    public void testSubComZero() {
        assertEquals("5", b("5").sub(b("0")).toString());
        assertEquals("-5", b("0").sub(b("5")).toString());
        assertEquals("0", b("0").sub(b("0")).toString());
    }

    @Test
    public void testSubBorrowEntreBlocos() {
        assertEquals("999999999", b("1000000000").sub(b("1")).toString());
        assertEquals("999999999999999999", b("1000000000000000000").sub(b("1")).toString());
        assertEquals("1", b("1000000000000000000").sub(b("999999999999999999")).toString());
    }

    @Test
    public void testSubIgualAZeroNumeroGrande() {
        String g = "123456789012345678901234567890";
        assertEquals("0", b(g).sub(b(g)).toString());
    }

    @Test
    public void testSubNaoAlteraOperandos() {
        BigInteiro x = b("10");
        BigInteiro y = b("3");
        x.sub(y);
        assertEquals("10", x.toString());
        assertEquals("3", y.toString());
    }

    private static BigInteger aleatorio(Random r) {
        BigInteger v = new BigInteger(r.nextInt(300) + 1, r);
        return r.nextBoolean() ? v.negate() : v;
    }

    @Test
    public void testConstrutorEToStringAleatorio() {
        Random r = new Random(1);
        for (int i = 0; i < 1000; i++) {
            BigInteger a = aleatorio(r);
            assertEquals(a.toString(), b(a.toString()).toString());
        }
    }

    @Test
    public void testAddAleatorio() {
        Random r = new Random(2);
        for (int i = 0; i < 2000; i++) {
            BigInteger a = aleatorio(r);
            BigInteger c = aleatorio(r);
            assertEquals("a=" + a + " c=" + c,
                    a.add(c).toString(), b(a.toString()).add(b(c.toString())).toString());
        }
    }

    @Test
    public void testSubAleatorio() {
        Random r = new Random(3);
        for (int i = 0; i < 2000; i++) {
            BigInteger a = aleatorio(r);
            BigInteger c = aleatorio(r);
            assertEquals("a=" + a + " c=" + c,
                    a.subtract(c).toString(), b(a.toString()).sub(b(c.toString())).toString());
        }
    }

    @Test
    public void testAbsNegateAleatorio() {
        Random r = new Random(4);
        for (int i = 0; i < 1000; i++) {
            BigInteger a = aleatorio(r);
            assertEquals(a.abs().toString(), b(a.toString()).abs().toString());
            assertEquals(a.negate().toString(), b(a.toString()).negate().toString());
        }
    }

    @Test
    public void testPropriedadeAddSub() {
        Random r = new Random(5);
        for (int i = 0; i < 500; i++) {
            BigInteiro x = b(aleatorio(r).toString());
            BigInteiro y = b(aleatorio(r).toString());
            assertEquals(x.toString(), x.add(y).sub(y).toString());
        }
    }

    @Test
    public void testPowExpoenteZero() {
        assertEquals("1", b("0").pow(0).toString());
        assertEquals("1", b("5").pow(0).toString());
        assertEquals("1", b("-5").pow(0).toString());
        assertEquals("1", b("1234567890123456789012345").pow(0).toString());
    }

    @Test
    public void testPowBaseZero() {
        assertEquals("0", b("0").pow(1).toString());
        assertEquals("0", b("0").pow(10).toString());
    }

    @Test
    public void testPowBaseUmEMenosUm() {
        assertEquals("1", b("1").pow(0).toString());
        assertEquals("1", b("1").pow(Integer.MAX_VALUE).toString());
        assertEquals("1", b("-1").pow(0).toString());
        assertEquals("-1", b("-1").pow(1).toString());
        assertEquals("1", b("-1").pow(2).toString());
        assertEquals("-1", b("-1").pow(Integer.MAX_VALUE).toString());
        assertEquals("1", b("-1").pow(1000000000).toString());
    }

    @Test
    public void testPowBasico() {
        assertEquals("2", b("2").pow(1).toString());
        assertEquals("1024", b("2").pow(10).toString());
        assertEquals("-8", b("-2").pow(3).toString());
        assertEquals("16", b("-2").pow(4).toString());
        assertEquals("1000000000000000000", b("10").pow(18).toString());
        assertEquals("999999998000000001", b("999999999").pow(2).toString());
    }

    @Test
    public void testPowNaoAlteraOriginal() {
        BigInteiro x = b("-1234567890");
        x.pow(5);
        assertEquals("-1234567890", x.toString());
    }

    @Test(expected = ArithmeticException.class)
    public void testPowExpoenteNegativo() {
        b("2").pow(-1);
    }

    @Test
    public void testPowAleatorio() {
        Random r = new Random(6);
        for (int i = 0; i < 200; i++) {
            BigInteger a;
            if (r.nextInt(10) == 0) {
                a = BigInteger.ZERO;
            } else {
                a = new BigInteger(r.nextInt(100) + 1, r);
                if (r.nextBoolean()) {
                    a = a.negate();
                }
            }
            int e = r.nextInt(21);
            assertEquals("a=" + a + " e=" + e,
                    a.pow(e).toString(), b(a.toString()).pow(e).toString());
        }
    }

    @Test
    public void testIntValueBasico() {
        assertEquals(0, b("0").intValue());
        assertEquals(1, b("1").intValue());
        assertEquals(-1, b("-1").intValue());
        assertEquals(42, b("42").intValue());
        assertEquals(-123456, b("-123456").intValue());
        assertEquals(999999999, b("999999999").intValue());
        assertEquals(-999999999, b("-999999999").intValue());
        assertEquals(1000000000, b("1000000000").intValue());
        assertEquals(-1000000000, b("-1000000000").intValue());
    }

    @Test
    public void testIntValueLimites() {
        assertEquals(Integer.MAX_VALUE, b("2147483647").intValue());
        assertEquals(Integer.MIN_VALUE, b("-2147483648").intValue());
    }

    @Test(expected = InteiroNaoValido.class)
    public void testIntValueAcimaDoMaximo() {
        b("2147483648").intValue();
    }

    @Test(expected = InteiroNaoValido.class)
    public void testIntValueAbaixoDoMinimo() {
        b("-2147483649").intValue();
    }

    @Test(expected = InteiroNaoValido.class)
    public void testIntValueNumeroMuitoGrande() {
        b("1000000000000000000").intValue();
    }

    @Test(expected = InteiroNaoValido.class)
    public void testIntValueNumeroMuitoGrandeNegativo() {
        b("-999999999999999999999").intValue();
    }

    @Test
    public void testIntValueAleatorio() {
        Random r = new Random(7);
        for (int i = 0; i < 500; i++) {
            int v = r.nextInt();
            assertEquals(v, b(String.valueOf(v)).intValue());
        }
    }

    @Test
    public void testLongValueBasico() {
        assertEquals(0L, b("0").longValue());
        assertEquals(1L, b("1").longValue());
        assertEquals(-1L, b("-1").longValue());
        assertEquals(42L, b("42").longValue());
        assertEquals(-123456L, b("-123456").longValue());
        assertEquals(999999999L, b("999999999").longValue());
        assertEquals(1000000000L, b("1000000000").longValue());
        assertEquals((long) Integer.MAX_VALUE, b("2147483647").longValue());
        assertEquals((long) Integer.MIN_VALUE, b("-2147483648").longValue());
        assertEquals(1000000000000000000L, b("1000000000000000000").longValue());
        assertEquals(-1000000000000000000L, b("-1000000000000000000").longValue());
    }

    @Test
    public void testLongValueLimites() {
        assertEquals(Long.MAX_VALUE, b("9223372036854775807").longValue());
        assertEquals(Long.MIN_VALUE, b("-9223372036854775808").longValue());
    }

    @Test(expected = InteiroNaoValido.class)
    public void testLongValueAcimaDoMaximo() {
        b("9223372036854775808").longValue();
    }

    @Test(expected = InteiroNaoValido.class)
    public void testLongValueAbaixoDoMinimo() {
        b("-9223372036854775809").longValue();
    }

    @Test(expected = InteiroNaoValido.class)
    public void testLongValueNumeroMuitoGrande() {
        b("1000000000000000000000000000").longValue();
    }

    @Test(expected = InteiroNaoValido.class)
    public void testLongValueNumeroMuitoGrandeNegativo() {
        b("-1000000000000000000000000000").longValue();
    }

    @Test
    public void testLongValueAleatorio() {
        Random r = new Random(8);
        for (int i = 0; i < 500; i++) {
            long v = r.nextLong();
            assertEquals(v, b(String.valueOf(v)).longValue());
        }
    }

    @Test
    public void testIsPrimeNegativosZeroUm() {
        assertFalse(b("-10").isPrime());
        assertFalse(b("-7").isPrime());
        assertFalse(b("-2").isPrime());
        assertFalse(b("-1").isPrime());
        assertFalse(b("0").isPrime());
        assertFalse(b("1").isPrime());
    }

    @Test
    public void testIsPrimePequenos() {
        for (int n = 2; n <= 200; n++) {
            assertEquals("n=" + n,
                    BigInteger.valueOf(n).isProbablePrime(100),
                    b(String.valueOf(n)).isPrime());
        }
    }

    @Test
    public void testIsPrimeGrandes() {
        assertTrue(b("2147483647").isPrime());
        assertTrue(b("2305843009213693951").isPrime());
        assertTrue(b("618970019642690137449562111").isPrime());
        assertTrue(b("170141183460469231731687303715884105727").isPrime());

        assertFalse(b("2147483646").isPrime());
        assertFalse(b("2147483649").isPrime());
        assertFalse(b("2305843009213693953").isPrime());
        assertFalse(b("100000000000000000000").isPrime());
    }

    @Test
    public void testIsPrimeCarmichaelEPseudoprimos() {
        assertFalse(b("561").isPrime());
        assertFalse(b("1105").isPrime());
        assertFalse(b("1729").isPrime());
        assertFalse(b("341550071728321").isPrime());
    }

    @Test
    public void testIsPrimeAleatorio() {
        Random r = new Random(9);
        for (int i = 0; i < 50; i++) {
            BigInteger a = new BigInteger(r.nextInt(60) + 10, r);
            assertEquals("a=" + a, a.isProbablePrime(50), b(a.toString()).isPrime());
            BigInteger p = a.nextProbablePrime();
            assertTrue("p=" + p, b(p.toString()).isPrime());
        }
    }

    @Test
    public void testIsEvenEIsOdd() {
        String[] pares = {"0", "2", "-2", "1000000000", "-1000000000", "123456789012345678901234567890"};
        for (String s : pares) {
            BigInteiro x = b(s);
            assertTrue("isEven falhou para " + s, x.isEven());
            assertFalse("isOdd falhou para " + s, x.isOdd());
        }

        String[] impares = {"1", "-1", "1000000001", "-1000000001", "-123456789012345678901234567891"};
        for (String s : impares) {
            BigInteiro x = b(s);
            assertFalse("isEven falhou para " + s, x.isEven());
            assertTrue("isOdd falhou para " + s, x.isOdd());
        }
    }

    @Test
    public void testIsEvenEIsOddAleatorio() {
        Random r = new Random(10);
        for (int i = 0; i < 200; i++) {
            BigInteger a = aleatorio(r);
            BigInteiro x = b(a.toString());
            assertEquals("isEven a=" + a, !a.testBit(0), x.isEven());
            assertEquals("isOdd a=" + a, a.testBit(0), x.isOdd());
        }
    }

    @Test
    public void testMulComZero() {
        assertEquals("0", b("0").mul(b("0")).toString());
        assertEquals("0", b("0").mul(b("5")).toString());
        assertEquals("0", b("5").mul(b("0")).toString());
        assertEquals("0", b("0").mul(b("-5")).toString());
        assertEquals("0", b("-5").mul(b("0")).toString());
    }

    @Test
    public void testMulBasicoESinais() {
        assertEquals("6", b("2").mul(b("3")).toString());
        assertEquals("-6", b("-2").mul(b("3")).toString());
        assertEquals("-6", b("2").mul(b("-3")).toString());
        assertEquals("6", b("-2").mul(b("-3")).toString());
        assertEquals("42", b("42").mul(b("1")).toString());
        assertEquals("-42", b("42").mul(b("-1")).toString());
        assertEquals("999999998000000001", b("999999999").mul(b("999999999")).toString());
        assertEquals("1000000000000000000", b("1000000000").mul(b("1000000000")).toString());

        BigInteiro x = b("999999999");
        BigInteiro y = b("-1234567890");
        x.mul(y);
        assertEquals("999999999", x.toString());
        assertEquals("-1234567890", y.toString());
    }

    @Test
    public void testMulAleatorio() {
        Random r = new Random(11);
        for (int i = 0; i < 500; i++) {
            BigInteger a = aleatorio(r);
            BigInteger c = aleatorio(r);
            assertEquals("a=" + a + " c=" + c,
                    a.multiply(c).toString(), b(a.toString()).mul(b(c.toString())).toString());
        }
    }

    @Test
    public void testDivBasicoESinais() {
        assertEquals("3", b("10").div(b("3")).toString());
        assertEquals("-3", b("-10").div(b("3")).toString());
        assertEquals("-3", b("10").div(b("-3")).toString());
        assertEquals("3", b("-10").div(b("-3")).toString());
        assertEquals("0", b("0").div(b("5")).toString());
        assertEquals("0", b("3").div(b("5")).toString());
        assertEquals("0", b("-3").div(b("5")).toString());
        assertEquals("42", b("42").div(b("1")).toString());
        assertEquals("-42", b("42").div(b("-1")).toString());
        assertEquals("1", b("42").div(b("42")).toString());
    }

    @Test
    public void testDivMultiBloco() {
        assertEquals("1000000001", b("1000000000000000000").div(b("999999999")).toString());
        assertEquals("1000000000", b("1000000000000000000").div(b("1000000000")).toString());
        assertEquals("2", b("2469135780246913583").div(b("1234567890123456789")).toString());
        assertEquals("1000000000000000",
                b("1000000000000000000000000000000").div(b("1000000000000000")).toString());

        // Caso de add-back do passo D6 de Knuth
        String d6a = "500000000499999999000000000000000000";
        String d6b = "500000000999999999999999999";
        BigInteger jd6a = new BigInteger(d6a);
        BigInteger jd6b = new BigInteger(d6b);
        assertEquals(jd6a.divide(jd6b).toString(), b(d6a).div(b(d6b)).toString());
        assertEquals(jd6a.remainder(jd6b).toString(), b(d6a).mod(b(d6b)).toString());

        BigInteiro x = b("1000000000000000000");
        BigInteiro y = b("1000000000");
        x.div(y);
        assertEquals("1000000000000000000", x.toString());
        assertEquals("1000000000", y.toString());
    }

    @Test(expected = ArithmeticException.class)
    public void testDivPorZero() {
        b("10").div(b("0"));
    }

    @Test
    public void testDivAleatorio() {
        Random r = new Random(12);
        for (int i = 0; i < 200; i++) {
            BigInteger a = aleatorio(r);
            BigInteger c = aleatorio(r);
            while (c.signum() == 0) {
                c = aleatorio(r);
            }
            assertEquals("a=" + a + " c=" + c,
                    a.divide(c).toString(), b(a.toString()).div(b(c.toString())).toString());
        }
    }

    @Test
    public void testModBasicoESinais() {
        assertEquals("1", b("10").mod(b("3")).toString());
        assertEquals("-1", b("-10").mod(b("3")).toString());
        assertEquals("1", b("10").mod(b("-3")).toString());
        assertEquals("-1", b("-10").mod(b("-3")).toString());
        assertEquals("0", b("0").mod(b("5")).toString());
        assertEquals("0", b("10").mod(b("5")).toString());
        assertEquals("0", b("-10").mod(b("5")).toString());
        assertEquals("3", b("3").mod(b("5")).toString());
        assertEquals("-3", b("-3").mod(b("5")).toString());
        assertEquals("7", b("1000000000000000007").mod(b("1000000000")).toString());
        assertEquals("-7", b("-1000000000000000007").mod(b("1000000000")).toString());
    }

    @Test(expected = ArithmeticException.class)
    public void testModPorZero() {
        b("10").mod(b("0"));
    }

    @Test
    public void testModAleatorioEIdentidadeDivMod() {
        Random r = new Random(13);
        for (int i = 0; i < 200; i++) {
            BigInteger a = aleatorio(r);
            BigInteger c = aleatorio(r);
            while (c.signum() == 0) {
                c = aleatorio(r);
            }
            BigInteiro ba = b(a.toString());
            BigInteiro bc = b(c.toString());
            assertEquals("a=" + a + " c=" + c,
                    a.remainder(c).toString(), ba.mod(bc).toString());
            assertEquals("identidade a=" + a + " c=" + c,
                    ba, ba.div(bc).mul(bc).add(ba.mod(bc)));
        }
    }

    @Test
    public void testCompareTo() {
        assertEquals(0, b("0").compareTo(b("0")));
        assertEquals(0, b("123").compareTo(b("00123")));
        assertEquals(0, b("123456789012345678901234567890")
                .compareTo(b("123456789012345678901234567890")));

        assertTrue(b("-5").compareTo(b("5")) < 0);
        assertTrue(b("5").compareTo(b("-5")) > 0);
        assertTrue(b("-5").compareTo(b("0")) < 0);
        assertTrue(b("0").compareTo(b("5")) < 0);
        assertTrue(b("-10").compareTo(b("-3")) < 0);
        assertTrue(b("-3").compareTo(b("-10")) > 0);
        assertTrue(b("999999999").compareTo(b("1000000000")) < 0);
        assertTrue(b("-1000000000").compareTo(b("-999999999")) < 0);
    }

    @Test
    public void testCompareToAleatorio() {
        Random r = new Random(14);
        for (int i = 0; i < 500; i++) {
            BigInteger a = aleatorio(r);
            BigInteger c = aleatorio(r);
            assertEquals("a=" + a + " c=" + c,
                    Integer.signum(a.compareTo(c)),
                    Integer.signum(b(a.toString()).compareTo(b(c.toString()))));
        }
    }

    @Test
    public void testEqualsEHashCode() {
        BigInteiro z0 = new BigInteiro();
        BigInteiro z1 = b("0");
        BigInteiro z2 = b("-0");
        BigInteiro z3 = b("000");

        assertTrue(z0.equals(z0));
        assertTrue(z0.equals(z1) && z1.equals(z0));
        assertEquals(z1, z2);
        assertEquals(z2, z3);
        assertEquals(z0.hashCode(), z1.hashCode());
        assertEquals(z1.hashCode(), z2.hashCode());
        assertEquals(z2.hashCode(), z3.hashCode());

        BigInteiro a = b("+42");
        BigInteiro c = b("0042");
        assertEquals(a, c);
        assertEquals(a.hashCode(), c.hashCode());

        BigInteiro g1 = b("123456789012345678901234567890");
        BigInteiro g2 = b("00123456789012345678901234567890");
        assertEquals(g1, g2);
        assertEquals(g1.hashCode(), g2.hashCode());

        assertNotEquals(b("42"), b("-42"));
        assertNotEquals(b("42"), b("43"));
        assertNotEquals(a, null);
        assertNotEquals(a, "42");
    }

    @Test
    public void testGcdBasicoESinais() {
        assertEquals("0", b("0").gcd(b("0")).toString());
        assertEquals("12", b("0").gcd(b("12")).toString());
        assertEquals("12", b("12").gcd(b("0")).toString());
        assertEquals("12", b("0").gcd(b("-12")).toString());
        assertEquals("12", b("-12").gcd(b("0")).toString());
        assertEquals("6", b("48").gcd(b("18")).toString());
        assertEquals("6", b("18").gcd(b("48")).toString());
        assertEquals("6", b("-48").gcd(b("18")).toString());
        assertEquals("6", b("48").gcd(b("-18")).toString());
        assertEquals("6", b("-48").gcd(b("-18")).toString());
        assertEquals("1", b("17").gcd(b("13")).toString());
        assertEquals("500000000000000000",
                b("1000000000000000000").gcd(b("1500000000000000000")).toString());

        BigInteiro x = b("-48");
        BigInteiro y = b("18");
        x.gcd(y);
        assertEquals("-48", x.toString());
        assertEquals("18", y.toString());
    }

    @Test
    public void testGcdAleatorio() {
        Random r = new Random(15);
        for (int i = 0; i < 150; i++) {
            BigInteger a = aleatorio(r);
            BigInteger c = aleatorio(r);
            assertEquals("a=" + a + " c=" + c,
                    a.gcd(c).toString(), b(a.toString()).gcd(b(c.toString())).toString());
        }
    }

    @Test
    public void testLcmBasicoESinais() {
        assertEquals("0", b("0").lcm(b("0")).toString());
        assertEquals("0", b("0").lcm(b("12")).toString());
        assertEquals("0", b("12").lcm(b("0")).toString());
        assertEquals("0", b("0").lcm(b("-12")).toString());
        assertEquals("36", b("12").lcm(b("18")).toString());
        assertEquals("36", b("18").lcm(b("12")).toString());
        assertEquals("36", b("-12").lcm(b("18")).toString());
        assertEquals("36", b("12").lcm(b("-18")).toString());
        assertEquals("36", b("-12").lcm(b("-18")).toString());
        assertEquals("91", b("7").lcm(b("13")).toString());
        assertEquals("3000000000", b("1000000000").lcm(b("1500000000")).toString());

        BigInteiro x = b("-12");
        BigInteiro y = b("18");
        x.lcm(y);
        assertEquals("-12", x.toString());
        assertEquals("18", y.toString());
    }

    @Test
    public void testLcmAleatorio() {
        Random r = new Random(16);
        for (int i = 0; i < 150; i++) {
            BigInteger a = aleatorio(r);
            BigInteger c = aleatorio(r);
            BigInteiro ba = b(a.toString());
            BigInteiro bc = b(c.toString());
            BigInteger esperado = (a.signum() == 0 || c.signum() == 0)
                    ? BigInteger.ZERO
                    : a.divide(a.gcd(c)).multiply(c).abs();
            assertEquals("a=" + a + " c=" + c, esperado.toString(), ba.lcm(bc).toString());
            assertEquals("identidade a=" + a + " c=" + c,
                    ba.mul(bc).abs(), ba.gcd(bc).mul(ba.lcm(bc)));
        }
    }
}