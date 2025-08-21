package br.com.fiap.models;

import br.com.fiap.interfaces.Notificador;

public class EmailNotificador implements Notificador {

    public void enviar(String mensagem){
        System.out.println("Enviando por E-MAIL: " + mensagem);
    }

}
