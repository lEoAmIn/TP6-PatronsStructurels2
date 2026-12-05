package org.example;

public class Cafe implements Boisson{
    @Override
    public String description(){
        return "cafe simple";
    }
    @Override
    public double cout(){
        return 10.0;
    }
}
