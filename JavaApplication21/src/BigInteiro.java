/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author tomas
 */
public class BigInteiro {

    public BigInteiro() {
        this.num = new int[0];
        this.sinal = 0;
    }

    private int[] num;  // num[0] = ultimos 9 digitos, num[1] = os 9 seguintes, ....
    private int sinal; // -1 ou 0 ou +1
    private static final int BASE = 1_000_000_000;

    public BigInteiro(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new InteiroNaoValido();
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
                if (!Character.isDigit(primeiro)) {
                    throw new InteiroNaoValido();
                }
                break;
        }

        // Se tinha apenas '+' ou '-' sem dígitos a seguir
        if (inicioDigitos == limpo.length()) {
            throw new InteiroNaoValido();
        }

        // Validar que todos os restantes caracteres são dígitos
        for (int i = inicioDigitos; i < limpo.length(); i++) {
            if (!Character.isDigit(limpo.charAt(i))) {
                throw new InteiroNaoValido();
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
        String digitos = limpo.substring(inicioDigitos);  // Parte a string para ficar com a parte do numero sem o "-", "+" e sem os "0"s.

        // Calcular quantos blocos de 9 dígitos são necessários
        int tamanhoArray = (digitos.length() + 8) / 9;
        this.num = new int[tamanhoArray];

        // Preencher num[0] com os últimos 9 dígitos, num[1] com os 9 anteriores, etc.
        int indiceArray = 0;
        int fim = digitos.length();

        while (fim > 0) {
            int inicio = Math.max(0, fim - 9);
            String bloco = digitos.substring(inicio, fim);
            this.num[indiceArray] = Integer.parseInt(bloco);
            indiceArray++;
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

    public BigInteiro add(BigInteiro val) {
        BigInteiro resu = new BigInteiro();
        resu.num = new int[Math.max(this.num.length, val.num.length) + 1];
        int soma_sinais = this.sinal + val.sinal;
        switch (soma_sinais) {
            case 0:  // se forem sinais diferentes
                if (this.sinal == -1) {
                    val.sub(this);
                } else if (val.sinal == -1) {
                    this.sub(val);
                }
                break;
            case -2:
                
            case -1:
            case 1:
            case 2:
                return resu;
        }
    }
