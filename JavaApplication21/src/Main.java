/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.math.BigInteger;
import java.util.Random;

/**
 *
 * @author tomas
 */
public class Main {

    private static volatile Object sink;

    private static String gerarNumero(Random r, int digitos) {
        StringBuilder sb = new StringBuilder(digitos);
        sb.append((char) ('1' + r.nextInt(9)));
        for (int i = 1; i < digitos; i++) {
            sb.append((char) ('0' + r.nextInt(10)));
        }
        return sb.toString();
    }

    private static void medir(String nome, int iteracoes, Runnable opBigInteiro, Runnable opBigInteger) {
        int warmup = Math.max(5, Math.min(200, iteracoes / 5));
        for (int i = 0; i < warmup; i++) {
            opBigInteiro.run();
            opBigInteger.run();
        }

        long inicio = System.nanoTime();
        for (int i = 0; i < iteracoes; i++) {
            opBigInteiro.run();
        }
        double tempoBigInteiroUs = (System.nanoTime() - inicio) / 1000.0 / iteracoes;

        inicio = System.nanoTime();
        for (int i = 0; i < iteracoes; i++) {
            opBigInteger.run();
        }
        double tempoBigIntegerUs = (System.nanoTime() - inicio) / 1000.0 / iteracoes;

        double racio = tempoBigInteiroUs / tempoBigIntegerUs;
        System.out.printf("%-34s | %12.3f us | %12.3f us | %8.2fx%n",
                nome, tempoBigInteiroUs, tempoBigIntegerUs, racio);
    }

    public static void main(String[] args) {
        Random r = new Random(42);
        String linha = "-----------------------------------+-----------------+-----------------+----------";

        System.out.println("Benchmark: BigInteiro vs java.math.BigInteger (tempo medio por operacao)");
        System.out.println(linha);
        System.out.printf("%-34s | %15s | %15s | %9s%n",
                "Operacao", "BigInteiro", "BigInteger", "Racio");
        System.out.println(linha);

        int[] tamanhos = {50, 200, 1000};
        int[] itersConstrutor = {10_000, 5_000, 1_000};
        int[] itersAddSub = {50_000, 20_000, 5_000};
        int[] itersMul = {20_000, 2_000, 200};

        for (int i = 0; i < tamanhos.length; i++) {
            int d = tamanhos[i];
            String sa = gerarNumero(r, d);
            BigInteiro ba = new BigInteiro(sa);
            BigInteger ja = new BigInteger(sa);
            medir("Construtor(String) (" + d + " dig)", itersConstrutor[i],
                    () -> sink = new BigInteiro(sa),
                    () -> sink = new BigInteger(sa));
            medir("toString() (" + d + " dig)", itersConstrutor[i],
                    () -> sink = ba.toString(),
                    () -> sink = ja.toString());
        }
        System.out.println(linha);

        for (int i = 0; i < tamanhos.length; i++) {
            int d = tamanhos[i];
            String sa = gerarNumero(r, d);
            String sb = gerarNumero(r, d);
            BigInteiro ba = new BigInteiro(sa);
            BigInteiro bb = new BigInteiro(sb);
            BigInteger ja = new BigInteger(sa);
            BigInteger jb = new BigInteger(sb);

            medir("add (" + d + " dig)", itersAddSub[i],
                    () -> sink = ba.add(bb),
                    () -> sink = ja.add(jb));
            medir("sub (" + d + " dig)", itersAddSub[i],
                    () -> sink = ba.sub(bb),
                    () -> sink = ja.subtract(jb));
            medir("mul (" + d + " dig)", itersMul[i],
                    () -> sink = ba.mul(bb),
                    () -> sink = ja.multiply(jb));
        }
        System.out.println(linha);

        int[][] tamanhosDiv = {{100, 50}, {200, 100}, {500, 250}};
        int[] itersDiv = {500, 200, 30};
        for (int i = 0; i < tamanhosDiv.length; i++) {
            int da = tamanhosDiv[i][0];
            int db = tamanhosDiv[i][1];
            String sa = gerarNumero(r, da);
            String sb = gerarNumero(r, db);
            BigInteiro ba = new BigInteiro(sa);
            BigInteiro bb = new BigInteiro(sb);
            BigInteger ja = new BigInteger(sa);
            BigInteger jb = new BigInteger(sb);

            medir("div (" + da + "/" + db + " dig)", itersDiv[i],
                    () -> sink = ba.div(bb),
                    () -> sink = ja.divide(jb));
            medir("mod (" + da + "/" + db + " dig)", itersDiv[i],
                    () -> sink = ba.mod(bb),
                    () -> sink = ja.remainder(jb));
        }
        System.out.println(linha);

        String sBase = gerarNumero(r, 20);
        BigInteiro bBase = new BigInteiro(sBase);
        BigInteger jBase = new BigInteger(sBase);
        int[] expoentes = {20, 50, 100};
        int[] itersPow = {500, 100, 30};
        for (int i = 0; i < expoentes.length; i++) {
            int exp = expoentes[i];
            medir("pow (20 dig ^ " + exp + ")", itersPow[i],
                    () -> sink = bBase.pow(exp),
                    () -> sink = jBase.pow(exp));
        }
        System.out.println(linha);

        int[] tamanhosGcd = {50, 100, 200};
        int[] itersGcd = {100, 50, 15};
        for (int i = 0; i < tamanhosGcd.length; i++) {
            int d = tamanhosGcd[i];
            String sa = gerarNumero(r, d);
            String sb = gerarNumero(r, d);
            BigInteiro ba = new BigInteiro(sa);
            BigInteiro bb = new BigInteiro(sb);
            BigInteger ja = new BigInteger(sa);
            BigInteger jb = new BigInteger(sb);

            medir("gcd (" + d + " dig)", itersGcd[i],
                    () -> sink = ba.gcd(bb),
                    () -> sink = ja.gcd(jb));
        }
        System.out.println(linha);

        String[] primos = {
            "1000000007",
            "2305843009213693951",
            "170141183460469231731687303715884105727"
        };
        int[] itersPrime = {200, 50, 5};
        for (int i = 0; i < primos.length; i++) {
            String sp = primos[i];
            BigInteiro bp = new BigInteiro(sp);
            BigInteger jp = new BigInteger(sp);
            medir("isPrime (" + sp.length() + " dig)", itersPrime[i],
                    () -> sink = bp.isPrime(),
                    () -> sink = jp.isProbablePrime(50));
        }
        System.out.println(linha);
        System.out.println("Racio = BigInteiro / BigInteger (>1x significa BigInteger mais rapido)");
    }
}
