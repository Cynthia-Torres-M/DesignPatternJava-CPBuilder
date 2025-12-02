package org.example.tipos;

import org.example.builder.Ladrillo;
import org.example.builder.LadrilloBuilder;

public class LadrilloPequenoBuilder implements LadrilloBuilder {

    private final Ladrillo ladrillo = new Ladrillo();

    @Override
    public void buildTamano() {
        ladrillo.setTamano("Pequeño");
    }

    @Override
    public void buildColor() {
        ladrillo.setColor("Rojo");
    }

    @Override
    public void buildMaterial() {
        ladrillo.setMaterial("Arcilla");
    }

    @Override
    public Ladrillo getLadrillo() {
        return ladrillo;
    }
}
