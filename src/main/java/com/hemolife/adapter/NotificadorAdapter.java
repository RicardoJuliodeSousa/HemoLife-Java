package com.hemolife.adapter;

class EmailServiceLegado {
    public void dispararEmail(String para, String remetente, String texto) {
        System.out.println("Enviando e-mail para " + para);
    }
}

public interface NotificadorAdapter {
    void enviarNotificacao(String destinatario, String mensagem);
}

class EmailServiceAdapter implements NotificadorAdapter {
    private final EmailServiceLegado emailLegado = new EmailServiceLegado();

    @Override
    public void enviarNotificacao(String destinatario, String mensagem) {
        emailLegado.dispararEmail(destinatario, "HemoLife", mensagem);
    }
}