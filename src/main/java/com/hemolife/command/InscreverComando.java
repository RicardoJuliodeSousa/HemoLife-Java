package com.hemolife.command;

import com.hemolife.dto.InscricaoResponse;
import com.hemolife.service.InscricaoService;

public class InscreverComando implements ComandoDesfazivel<InscricaoResponse> {
    private final InscricaoService inscricaoService;
    private final Long usuarioId, ongId;

    public InscreverComando(InscricaoService inscricaoService, Long usuarioId, Long ongId) {
        this.inscricaoService = inscricaoService;
        this.usuarioId = usuarioId;
        this.ongId = ongId;
    }

    @Override
    public InscricaoResponse executar() {
        return inscricaoService.inscrever(usuarioId, ongId);
    }

    @Override
    public void desfazer() {
        inscricaoService.cancelar(usuarioId, ongId);
    }
}