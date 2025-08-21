package br.com.fiap.models;

import br.com.fiap.interfaces.Notificador;

public class SMSNotificador implements Notificador {

    public void enviar(String mensagem){
        System.out.println("Enviando por SMS: " + mensagem);
    }
}
/*Basicamente o metodo enviar é usado na classe Teste, por meio do "email" e do "sms"*/