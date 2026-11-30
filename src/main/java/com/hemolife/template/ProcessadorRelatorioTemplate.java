package com.hemolife.template;

public abstract class ProcessadorRelatorioTemplate {
    public final void gerarRelatorio() {
        carregarDados();
        processarDados();
        salvarOuExportar();
    }

    protected abstract void carregarDados();
    protected abstract void processarDados();

    // Passo comum opcional ou obrigatório
    protected void salvarOuExportar() {
        System.out.println("Relatório gerado com sucesso.");
    }
}
