package com.hemolife.strategy;

import com.hemolife.model.Usuario;


public interface ValidacaoDoadorStrategy {
    boolean validar(Usuario usuario);
}


class ValidadorTipoSanguineoStrategy implements ValidacaoDoadorStrategy {
    @Override
    public boolean validar(Usuario usuario) {
        return usuario.getTipoSanguineo() != null && !usuario.getTipoSanguineo().isBlank();
    }
}
