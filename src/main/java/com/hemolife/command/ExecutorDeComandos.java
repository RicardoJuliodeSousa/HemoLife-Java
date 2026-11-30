package com.hemolife.command;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import com.hemolife.dto.InscricaoResponse;
import com.hemolife.service.InscricaoService;

@Component
public class ExecutorDeComandos {
    private static final Logger log = LoggerFactory.getLogger(ExecutorDeComandos.class);

    public <R> R executar(Comando<R> comando) {
        String nome = comando.getClass().getSimpleName();
        try {
            R resultado = comando.executar();
            log.info("Comando {} executado", nome);
            return resultado;
        } catch (RuntimeException e) {
            log.warn("Comando {} falhou: {}", nome, e.getClass().getSimpleName());
            throw e;
        }
    }
}