package com.hemolife.command;

import com.hemolife.dto.ExameResponse;
import com.hemolife.service.ExameService;

import java.time.LocalDate;

public class AgendarExameComando implements ComandoDesfazivel<ExameResponse> {
    private final ExameService exameService;
    private final Long usuarioId, ongId, unidadeId;
    private final LocalDate dataExame;
    private final String horario;
    private ExameResponse resultado;


    public AgendarExameComando(ExameService exameService, Long usuarioId, Long ongId, Long unidadeId, LocalDate dataExame, String horario){
        this.exameService = exameService;
        this.usuarioId = usuarioId;
        this.ongId = ongId;
        this.unidadeId = unidadeId;
        this.dataExame = dataExame;
        this.horario = horario;
    }

    @Override
    public ExameResponse executar() {
        resultado = exameService.agendar(usuarioId, ongId, unidadeId, dataExame, horario);
        return resultado;
    }

    @Override
    public void desfazer() {
        if (resultado != null) {
            exameService.cancelar(usuarioId, resultado.id());
        }
    }
}
