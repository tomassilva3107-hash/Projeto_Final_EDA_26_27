/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author tomas
 */
public class BigInteiro {

    private int[] num;  // mag[0] = ultimos 9 digitos, mag[1] = os 9 seguintes, ....
    private int sinal; // -1 ou 0 ou +1
    private static final int BASE = 1_000_000_000;

    public BigInteiro() {
        this.num = new int[0];
        this.sinal = 0;
    }

    public BigInteiro(String value) {

        if (value == null || value.trim().equals("")) {
            throw new InteiroNaoValido();
        }

        String limpo = value.trim();
        for (int i = 0; i < limpo.length(); i++) { // Se um caracter da string for diferente de um número(digit) em toda a String, ele lança uma exception de InteiroNaoValido
            if (!Character.isDigit(limpo.charAt(i))) { // Character é o tipo primitivo dos caracteres, se o char naquela posição não é digito envia o erro
                throw new InteiroNaoValido();
            }
        }
    }
}
