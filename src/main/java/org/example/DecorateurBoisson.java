package org.example;

public abstract class DecorateurBoisson implements Boisson {

    protected final Boisson boisson;

    public DecorateurBoisson(Boisson boisson) {
        this.boisson = boisson;
    }
}