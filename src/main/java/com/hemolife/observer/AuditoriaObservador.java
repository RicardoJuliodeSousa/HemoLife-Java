package com.hemolife.observer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class AuditoriaObservador implements Observador {
    private static final Logger log = LoggerFactory.getLogger(AuditoriaObservador.class);

    @Override
    public void atualizar(EventoHemolife evento) {
        log.info("[AUDITORIA] {} usuario={} - {}", evento.tipo(), evento.usuarioId(), evento.mensagem());
    }
}
