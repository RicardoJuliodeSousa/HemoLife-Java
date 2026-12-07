package com.hemolife.strategy;

import com.hemolife.model.Usuario;

public class ValidacaoTipoSanguineoStrategy implements ValidacaoDoadorStrategy {
    @Override
    public boolean validar(Usuario usuario) {
        return usuario.getTipoSanguineo() != null && !usuario.getTipoSanguineo().isBlank();
    }
}


