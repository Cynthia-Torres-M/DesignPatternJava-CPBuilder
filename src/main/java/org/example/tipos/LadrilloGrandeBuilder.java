package org.example.tipos;

import org.example.builder.Ladrillo;
import org.example.builder.LadrilloBuilder;

public class LadrilloGrandeBuilder implements LadrilloBuilder {

    private final Ladrillo ladrillo = new Ladrillo();

    @Override
    public void buildTamano() {
        ladrillo.setTamano("Grande");
    }

    @Override
    public void buildColor() {
        ladrillo.setColor("Café");
    }

    @Override
    public void buildMaterial() {
        ladrillo.setMaterial("Hormigón");
    }

    @Override
    public Ladrillo getLadrillo() {
        return ladrillo;
    }
}
