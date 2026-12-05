package org.example;

public class Lait extends DecorateurBoisson {

    public Lait(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String description() {
        // Return the wrapped drink's description + ", lait"
        return boisson.description() +", lait";
    }

    @Override
    public double cout() {
        // Return the wrapped drink's cost + 2 DH
        return boisson.cout() + 2.0 ;
    }
}