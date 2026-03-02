package com.example;

public class Examen {
    private Module module;
    private double note;

    public Examen(Module module) {
        this.module = module;
        this.note = 0;
    }

    public Module getModule() {
        return module;
    }

    public void setModule(Module module) {
        this.module = module;
    }

    public double getNote() {
        return note;
    }

    public void setNote(double note) {
        this.note = note;
    }

    public void generateRandomNote() {
        // Math.random() return une valeur entre 0 et 1 ,1 n'est pas inclus.
        // intervale [10 - 20] => Math.random()*(21-10)+10
        // Math.floor
        // salaire entre 500 et 2500 ==> Math.random()*(2501-500)+500
        double newnote = Math.floor(Math.random() * (21 - 0) + 0);
        //System.out.println("newnote  ====>" + newnote);
        this.setNote(newnote);
    }
}
