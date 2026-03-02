package com.example;

public class Module {
    private String name;
    private double coef;
    public Module(String name,double coef){
        this.name=name;
        this.coef=coef;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getCoef() {
        return coef;
    }
    public void setCoef(double coef) {
        this.coef = coef;
    }
    
}
