package org.example;

public class Chocolat extends DecorateurBoisson {

    public Chocolat(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String description() {
        return boisson.description() + ", chocolat";
    }

    @Override
    public double cout() {
        return boisson.cout() + 3.0;
    }
}