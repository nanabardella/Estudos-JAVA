package br.com.fiap.models;

import br.com.fiap.interfaces.Notificador;

public class Alerta {
    private Notificador notificador;


    public Alerta (Notificador notificador){
        this.notificador = notificador;
    }

    public void disparar(String mensagem){
        notificador.enviar(mensagem);
    }

}
