/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author tomas
 */
public class BigInteiro implements Comparable<BigInteiro> {

    private int[] num;  // num[0] = ultimos 9 digitos, num[1] = os 9 seguintes, ....
    private int sinal; // -1 ou 0 ou +1
    private static final int BASE = 1_000_000_000;
    private static final int[] MAX_LONG_MAG = {854_775_807, 223_372_036, 9};
    private static final int[] MIN_LONG_MAG = {854_775_808, 223_372_036, 9};
    private static final int[] PRIMOS_PEQUENOS = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37};

    public BigInteiro() {
        this.num = new int[0];
        this.sinal = 0;
    }

    // Construtor privado: recebe o módulo já normalizado e o sinal
    private BigInteiro(int[] num, int sinal) {
        this.num = num;
        this.sinal = (num.length == 0) ? 0 : sinal;
    }

    public BigInteiro(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new InteiroNaoValido("String vazia");
        }

        String limpo = value.trim();
        char primeiro = limpo.charAt(0);

        // Validar sinal opcional no início e garantir que existem dígitos
        int inicioDigitos = 0;
        int sinalLido = 1;

        switch (primeiro) {
            case '-':
                sinalLido = -1;
                inicioDigitos = 1;
                break;
            case '+':
                sinalLido = 1;
                inicioDigitos = 1;
                break;
            default:
                // Para recusar unicode não-ASCII(ao invés de Character.isDigit())
                if (primeiro < '0' || primeiro > '9') {
                    throw new InteiroNaoValido("Caractere fora dos limites de base decimal");
                }
                break;
        }

        // Se tinha apenas '+' ou '-' sem dígitos a seguir
        if (inicioDigitos == limpo.length()) {
            throw new InteiroNaoValido("String sem número");
        }

        // Validar que todos os restantes caracteres são dígitos
        for (int i = inicioDigitos; i < limpo.length(); i++) {
            char c = limpo.charAt(i);
            if (c < '0' || c > '9') {
                throw new InteiroNaoValido("Caractere fora dos limites de base decimal");
            }
        }

        // Ignorar zeros à esquerda
        while (inicioDigitos < limpo.length() && limpo.charAt(inicioDigitos) == '0') {
            inicioDigitos++;
        }

        // Se todos os dígitos eram '0' (ex: "0", "000", "-0")
        if (inicioDigitos == limpo.length()) {
            this.num = new int[0];
            this.sinal = 0;
            return;
        }

        this.sinal = sinalLido;
        int numDigitos = limpo.length() - inicioDigitos;
        int tamanhoArray = (numDigitos + 8) / 9;
        this.num = new int[tamanhoArray];

        int indiceArray = 0;
        int fim = limpo.length();
        while (fim > inicioDigitos) {
            int inicio = Math.max(inicioDigitos, fim - 9);
            int bloco = 0;
            for (int i = inicio; i < fim; i++) {
                bloco = bloco * 10 + (limpo.charAt(i) - '0');
            }
            this.num[indiceArray++] = bloco;
            fim = inicio;
        }
    }

    public BigInteiro abs() {
        BigInteiro bint = new BigInteiro();
        bint.num = this.num.clone();
        bint.sinal = this.sinal;
        if (bint.sinal == -1) {
            bint.sinal = 1;
        }
        return bint;
    }

    // Retira os blocos a 0 no topo
    private static int[] normalizar(int[] val) {
        int n = val.length;
        while (n > 0 && val[n - 1] == 0) {
            n--;
        }
        return (n == val.length) ? val : java.util.Arrays.copyOf(val, n);
    }

    // Comparar os modulos já normalizados 
    private static int compMag(int[] valA, int[] valB) {
        if (valA.length != valB.length) {
            return valA.length < valB.length ? -1 : 1;
        }
        for (int i = valA.length - 1; i >= 0; i--) {
            if (valA[i] != valB[i]) {
                return valA[i] < valB[i] ? -1 : 1;
            }
        }
        return 0;
    }

    // abs(a) + abs(b)
    private static int[] somaMag(int[] valA, int[] valB) {
        int n = Math.max(valA.length, valB.length);
        int[] r = new int[n + 1];
        int carry = 0;
        for (int i = 0; i < n; i++) {
            int s = carry;
            if (i < valA.length) {
                s += valA[i];
            }
            if (i < valB.length) {
                s += valB[i];
            }
            if (s >= BASE) {
                s -= BASE;
                carry = 1;
            } else {
                carry = 0;
            }
            r[i] = s;
        }
        r[n] = carry;
        return normalizar(r);
    }

    // abs(a) - abs(b)
    private static int[] subMag(int[] valA, int[] valB) {
        int[] r = new int[valA.length];
        int borrow = 0;
        for (int i = 0; i < valA.length; i++) {
            int d = valA[i] - borrow - (i < valB.length ? valB[i] : 0);
            if (d < 0) {
                d += BASE;
                borrow = 1;
            } else {
                borrow = 0;
            }
            r[i] = d;
        }
        return normalizar(r);
    }

    // O negate é literalmente negar o sinal
    public BigInteiro negate() {
        return new BigInteiro(this.num, -this.sinal);
    }

    public BigInteiro add(BigInteiro val) {
        int soma_sinais = this.sinal + val.sinal;
        switch (soma_sinais) {
            case 1:
            case -1:
                // um dos dois é zero
                return (this.sinal == 0) ? val : this;

            case 2:
            case -2:
                // Aqui ou são os dois 1 ou -1
                return new BigInteiro(somaMag(this.num, val.num), this.sinal);

            default:
                // case 0; -1 + 1
                if (this.sinal == 0) {
                    return new BigInteiro();
                }
                // Sinais opostos: subtrai o menor módulo ao maior
                int cmp = compMag(this.num, val.num);
                if (cmp == 0) {
                    return new BigInteiro();
                } else if (cmp > 0) {
                    return new BigInteiro(subMag(this.num, val.num), this.sinal);
                } else {
                    return new BigInteiro(subMag(val.num, this.num), val.sinal);
                }
        }
    }

    public BigInteiro sub(BigInteiro val) {
        return this.add(val.negate());
    }

    private static int[] divMagInt(int[] a, int d, int[] res) {
        int[] q = new int[a.length];
        long r = 0;
        for (int i = a.length - 1; i >= 0; i--) {
            long cur = r * BASE + a[i];
            q[i] = (int) (cur / d);
            r = cur % d;
        }
        res[0] = (int) r;
        return normalizar(q);
    }

    private static int[][] divModMag(int[] a, int[] b) {
        int cmp = compMag(a, b);
        if (cmp < 0) {
            return new int[][]{new int[0], a};
        }
        if (cmp == 0) {
            return new int[][]{new int[]{1}, new int[0]};
        }
        if (b.length == 1) {
            int[] res = new int[1];
            int[] q = divMagInt(a, b[0], res);
            return new int[][]{q, normalizar(new int[]{res[0]})};
        }

        // Algoritmo D de Knuth (base 10^9)
        int m = a.length;
        int n = b.length;
        int f = BASE / (b[n - 1] + 1);

        int[] u = new int[m + 1];
        int[] v = new int[n];
        if (f == 1) {
            System.arraycopy(a, 0, u, 0, m);
            System.arraycopy(b, 0, v, 0, n);
        } else {
            long carry = 0;
            for (int i = 0; i < m; i++) {
                long cur = (long) a[i] * f + carry;
                carry = cur / BASE;
                u[i] = (int) (cur - carry * BASE);
            }
            u[m] = (int) carry;

            carry = 0;
            for (int i = 0; i < n; i++) {
                long cur = (long) b[i] * f + carry;
                carry = cur / BASE;
                v[i] = (int) (cur - carry * BASE);
            }
        }

        int[] q = new int[m - n + 1];
        int vn1 = v[n - 1];
        int vn2 = v[n - 2];

        for (int j = m - n; j >= 0; j--) {
            long u2 = (long) u[j + n] * BASE + u[j + n - 1];
            long qhat = u2 / vn1;
            long rhat = u2 - qhat * vn1;
            if (qhat >= BASE) {
                qhat = BASE - 1;
                rhat = u2 - qhat * vn1;
            }
            while (rhat < BASE && qhat * vn2 > rhat * BASE + u[j + n - 2]) {
                qhat--;
                rhat += vn1;
            }

            if (qhat == 0) {
                continue;
            }

            long borrow = 0;
            for (int i = 0; i < n; i++) {
                long sub = qhat * v[i] + borrow;
                borrow = sub / BASE;
                int lo = (int) (sub - borrow * BASE);
                int diff = u[j + i] - lo;
                if (diff < 0) {
                    diff += BASE;
                    borrow++;
                }
                u[j + i] = diff;
            }
            long diffTop = u[j + n] - borrow;

            if (diffTop < 0) {
                qhat--;
                int carry = 0;
                for (int i = 0; i < n; i++) {
                    int sum = u[j + i] + v[i] + carry;
                    if (sum >= BASE) {
                        u[j + i] = sum - BASE;
                        carry = 1;
                    } else {
                        u[j + i] = sum;
                        carry = 0;
                    }
                }
                u[j + n] = (int) (diffTop + carry);
            } else {
                u[j + n] = (int) diffTop;
            }
            q[j] = (int) qhat;
        }

        int[] restoNorm = java.util.Arrays.copyOf(u, n);
        int[] resto = (f == 1) ? normalizar(restoNorm) : divMagInt(restoNorm, f, new int[1]);
        return new int[][]{normalizar(q), resto};
    }

    public BigInteiro mod(BigInteiro val) {
        if (val.sinal == 0) {
            throw new ArithmeticException("Divisão por zero");
        }
        if (this.sinal == 0) {
            return new BigInteiro();
        }
        int[][] qr = divModMag(this.num, val.num);
        return new BigInteiro(qr[1], this.sinal);
    }

    public BigInteiro div(BigInteiro val) {
        if (val.sinal == 0) {
            throw new ArithmeticException("Divisão por zero");
        }
        if (this.sinal == 0) {
            return new BigInteiro();
        }
        int[][] qr = divModMag(this.num, val.num);
        return new BigInteiro(qr[0], this.sinal * val.sinal);
    }

    private static int[] mulMag(int[] a, int[] b) {
        if (a.length == 0 || b.length == 0) {
            return new int[0];
        }
        int[] r = new int[a.length + b.length];
        for (int i = 0; i < a.length; i++) {
            long ai = a[i];
            if (ai == 0) {
                continue;
            }
            long carry = 0;
            for (int j = 0; j < b.length; j++) {
                long cur = r[i + j] + ai * b[j] + carry;
                carry = cur / BASE;
                r[i + j] = (int) (cur - carry * BASE);
            }
            r[i + b.length] = (int) carry;
        }
        return normalizar(r);
    }

    public BigInteiro mul(BigInteiro val) {
        if (this.sinal == 0 || val.sinal == 0) {
            return new BigInteiro();
        }
        return new BigInteiro(mulMag(this.num, val.num), this.sinal * val.sinal);
    }

    public BigInteiro pow(int expoente) {
        if (expoente < 0) {
            throw new ArithmeticException("Expoente negativo");
        }
        if (expoente == 0) {
            return new BigInteiro(new int[]{1}, 1);
        }
        if (this.sinal == 0) {
            return new BigInteiro();
        }
        int sinalResultado = (this.sinal < 0 && (expoente & 1) == 1) ? -1 : 1;
        if (this.num.length == 1 && this.num[0] == 1) {
            return new BigInteiro(new int[]{1}, sinalResultado);
        }

        int[] resultado = new int[]{1};
        int[] base = this.num;
        int e = expoente;
        while (e > 0) {
            if ((e & 1) == 1) {
                resultado = mulMag(resultado, base);
            }
            e >>>= 1;
            if (e > 0) {
                base = mulMag(base, base);
            }
        }
        return new BigInteiro(resultado, sinalResultado);
    }

    public int intValue() {
        if (this.sinal == 0) {
            return 0;
        }
        if (this.num.length > 2) {
            throw new InteiroNaoValido("O valor não cabe num int");
        }
        long valor = (this.num.length == 2)
                ? (long) this.num[1] * BASE + this.num[0]
                : this.num[0];
        valor *= this.sinal;
        if (valor < Integer.MIN_VALUE || valor > Integer.MAX_VALUE) {
            throw new InteiroNaoValido("O valor não cabe num int");
        }
        return (int) valor;
    }

    public long longValue() {
        if (this.sinal == 0) {
            return 0L;
        }
        int[] limite = (this.sinal > 0) ? MAX_LONG_MAG : MIN_LONG_MAG;
        if (compMag(this.num, limite) > 0) {
            throw new InteiroNaoValido("O valor não cabe num long");
        }
        long valor = 0;
        for (int i = this.num.length - 1; i >= 0; i--) {
            valor = valor * BASE + (long) this.sinal * this.num[i];
        }
        return valor;
    }

    private static int modMagInt(int[] a, int d) {
        long r = 0;
        for (int i = a.length - 1; i >= 0; i--) {
            r = (r * BASE + a[i]) % d;
        }
        return (int) r;
    }

    private static int[] modPowMag(int[] base, int[] exp, int[] mod) {
        int[] resultado = new int[]{1};
        int[] b = divModMag(base, mod)[1];
        int[] e = exp;
        int[] res = new int[1];
        while (e.length > 0) {
            if ((e[0] & 1) == 1) {
                resultado = divModMag(mulMag(resultado, b), mod)[1];
            }
            e = divMagInt(e, 2, res);
            if (e.length > 0) {
                b = divModMag(mulMag(b, b), mod)[1];
            }
        }
        return resultado;
    }

    public boolean isPrime() {
        // Casos base e filtro rápido
        if (this.sinal <= 0) {
            return false;
        }
        if (this.num.length == 1 && this.num[0] == 1) {
            return false;
        }
        for (int p : PRIMOS_PEQUENOS) {
            if (this.num.length == 1 && this.num[0] == p) {
                return true;
            }
            if (modMagInt(this.num, p) == 0) {
                return false;
            }
        }
        if (this.num.length == 1 && this.num[0] < 41 * 41) {
            return true;
        }
        
        // n − 1 = d ⋅ 2^s
        int[] um = new int[]{1};
        int[] nMenosUm = subMag(this.num, um);
        int[] d = nMenosUm;
        int s = 0;
        int[] res = new int[1];
        while ((d[0] & 1) == 0) {
            d = divMagInt(d, 2, res);
            s++;
        }
        
        // Teste Miller-Rabin para cada base
        for (int a : PRIMOS_PEQUENOS) {
            int[] x = modPowMag(new int[]{a}, d, this.num);
            if (compMag(x, um) == 0 || compMag(x, nMenosUm) == 0) {
                continue;
            }
            boolean composto = true;
            for (int r = 1; r < s; r++) {
                x = divModMag(mulMag(x, x), this.num)[1];
                if (compMag(x, nMenosUm) == 0) {
                    composto = false;
                    break;
                }
                if (compMag(x, um) == 0) {
                    break;
                }
            }
            if (composto) {
                return false;
            }
        }
        return true;
    }
    
    // É par
    public boolean isEven() {
        return this.sinal == 0 || (this.num[0] & 1) == 0;
    }
    
    // É ímpar
    public boolean isOdd() {
        return !isEven();
    }

    // Máximo divisor comum ( Algoritmo de Euclides)
    public BigInteiro gcd(BigInteiro val) {
        if (this.sinal == 0) {
            return val.abs();
        }
        if (val.sinal == 0) {
            return this.abs();
        }
        int[] a = this.num;
        int[] b = val.num;
        while (b.length > 0 && (a.length > 2 || b.length > 2)) {
            int[] resto = divModMag(a, b)[1];
            a = b;
            b = resto;
        }
        if (b.length == 0) {
            return new BigInteiro(a.clone(), 1);
        }
        long la = (a.length == 2) ? (long) a[1] * BASE + a[0] : a[0];
        long lb = (b.length == 2) ? (long) b[1] * BASE + b[0] : b[0];
        while (lb != 0) {
            long t = la % lb;
            la = lb;
            lb = t;
        }
        if (la < BASE) {
            return new BigInteiro(new int[]{(int) la}, 1);
        }
        return new BigInteiro(new int[]{(int) (la % BASE), (int) (la / BASE)}, 1);
    }

    // Mínimo múltiplo comum
    public BigInteiro lcm(BigInteiro val) {
        if (this.sinal == 0 || val.sinal == 0) {
            return new BigInteiro();
        }
        return this.div(this.gcd(val)).mul(val).abs();
    }

    @Override
    public int compareTo(BigInteiro val) {
        if (this.sinal != val.sinal) {
            return Integer.compare(this.sinal, val.sinal);
        }
        int c = compMag(this.num, val.num);
        return this.sinal >= 0 ? c : -c;
    }

    @Override
    public boolean equals(Object x) {
        if (this == x) {
            return true;
        }
        if (!(x instanceof BigInteiro)) {
            return false;
        }
        BigInteiro o = (BigInteiro) x;
        return this.sinal == o.sinal && java.util.Arrays.equals(this.num, o.num);
    }

    @Override
    public int hashCode() {
        return 31 * sinal + java.util.Arrays.hashCode(num);
    }

    @Override
    public String toString() {
        if (sinal == 0) {
            return "0";
        }
        StringBuilder sb = new StringBuilder(num.length * 9 + 1);
        if (sinal < 0) {
            sb.append('-');
        }
        sb.append(num[num.length - 1]);
        char[] buf = new char[9];
        for (int i = num.length - 2; i >= 0; i--) {
            int bloco = num[i];
            for (int k = 8; k >= 0; k--) {
                buf[k] = (char) ('0' + (bloco % 10));
                bloco /= 10;
            }
            sb.append(buf);
        }
        return sb.toString();
    }
    
}
