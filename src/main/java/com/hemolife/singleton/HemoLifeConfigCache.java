package com.hemolife.singleton;

public class HemoLifeConfigCache {
    private static HemoLifeConfigCache instancia;
    private String ambiente;

    private HemoLifeConfigCache() {
        this.ambiente = "PRODUCAO";
    }

    public static synchronized HemoLifeConfigCache getInstancia() {
        if (instancia == null) {
            instancia = new HemoLifeConfigCache();
        }
        return instancia;
    }

    public String getAmbiente() { return ambiente; }
}

