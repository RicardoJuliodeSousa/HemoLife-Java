package com.hemolife.adapter;

class EmailServiceAdapter implements NotificadorAdapter {
    private final EmailServiceLegado emailLegado = new EmailServiceLegado();

    @Override
    public void enviarNotificacao(String destinatario, String mensagem) {
        emailLegado.dispararEmail(destinatario, "HemoLife", mensagem);
    }
}
