package org.example;

public class Sucre extends DecorateurBoisson {

    public Sucre(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String description() {
        return boisson.description() + ", sucre";
    }

    @Override
    public double cout() {
        return boisson.cout() + 1.0;
    }
}