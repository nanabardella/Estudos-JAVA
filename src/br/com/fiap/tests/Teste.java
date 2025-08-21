package br.com.fiap.tests;

import br.com.fiap.models.Alerta;
import br.com.fiap.models.EmailNotificador;
import br.com.fiap.models.SMSNotificador;

public class Teste {
    public static void main(String[] args) {

        Alerta email = new Alerta(new EmailNotificador());

        Alerta sms = new Alerta(new SMSNotificador());



        email.disparar("Hello World <3");
        sms.disparar("Goodbye World <3");




    }
}
