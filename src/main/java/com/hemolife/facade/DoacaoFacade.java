package com.hemolife.facade;

import com.hemolife.dto.ExameResponse;
import com.hemolife.service.ExameService;
import com.hemolife.service.InscricaoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class DoacaoFacade {
    private final InscricaoService inscricaoService;
    private final ExameService exameService;

    public DoacaoFacade(InscricaoService inscricaoService, ExameService exameService) {
        this.inscricaoService = inscricaoService;
        this.exameService = exameService;
    }

    @Transactional
    public ExameResponse inscreverEAgendar(Long usuarioId, Long ongId, Long unidadeId,
                                           LocalDate dataExame, String horario) {
        inscricaoService.inscrever(usuarioId, ongId);
        return exameService.agendar(usuarioId, ongId, unidadeId, dataExame, horario);
    }
}