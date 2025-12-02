package org.example.tipos;

import org.example.builder.Ladrillo;
import org.example.builder.LadrilloBuilder;

public class LadrilloMedianoBuilder implements LadrilloBuilder {

    private final Ladrillo ladrillo = new Ladrillo();

    @Override
    public void buildTamano() {
        ladrillo.setTamano("Mediano");
    }

    @Override
    public void buildColor() {
        ladrillo.setColor("Gris");
    }

    @Override
    public void buildMaterial() {
        ladrillo.setMaterial("Cemento");
    }

    @Override
    public Ladrillo getLadrillo() {
        return ladrillo;
    }
}