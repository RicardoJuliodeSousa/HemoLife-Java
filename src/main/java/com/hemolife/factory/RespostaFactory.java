package com.hemolife.factory;

import com.hemolife.dto.MensagemResponse;

public class RespostaFactory {
    public static MensagemResponse criarMensagem(String tipo, String texto) {
        if ("SUCESSO".equalsIgnoreCase(tipo)) {
            return new MensagemResponse("Sucesso: " + texto);
        } else {
            return new MensagemResponse("Alerta: " + texto);
        }
    }
}