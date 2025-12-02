package org.example.builder;

public class DirectorLadrillo {

    private LadrilloBuilder builder;

    public void setBuilder(LadrilloBuilder builder) {
        this.builder = builder;
    }

    public Ladrillo construirLadrillo() {
        builder.buildTamano();
        builder.buildColor();
        builder.buildMaterial();
        return builder.getLadrillo();
    }
}