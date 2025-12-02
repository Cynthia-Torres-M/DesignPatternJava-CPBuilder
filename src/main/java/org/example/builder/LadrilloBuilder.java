package org.example.builder;

public interface LadrilloBuilder {

    void buildTamano();
    void buildColor();
    void buildMaterial();

    Ladrillo getLadrillo();
}