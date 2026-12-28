/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author tomas
 */
public class InteiroNaoValido extends RuntimeException {
    public InteiroNaoValido(String msg) {
        super("Inteiro não válido: " + msg);
    }
    public InteiroNaoValido() {
        super("Inteiro não válido");
    }
}
