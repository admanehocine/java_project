package com.example;

import java.util.ArrayList;

public class Etudiant {
    private String nom, prenom;
    private boolean isAdmis;
    private double noteFinale;
    private ArrayList<Examen> listExamens;

    public Etudiant(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
        this.isAdmis = false;
        this.noteFinale = 0;
        listExamens = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public boolean isAdmis() {
        return isAdmis;
    }

    public void setAdmis(boolean isAdmis) {
        this.isAdmis = isAdmis;
    }

    public double getNoteFinale() {
        return noteFinale;
    }

    public void setNoteFinale(double noteFinale) {
        this.noteFinale = noteFinale;
    }

    public ArrayList<Examen> getListExamens() {
        return listExamens;
    }

    public void setListExamens(ArrayList<Examen> listExamens) {
        this.listExamens = listExamens;
    }

    public void addExamen(Examen ex) {
        this.listExamens.add(ex);
    }

    public double calculemoyen() {
        // calculer la somme des coef
        double sommeCoef = 0;
        for (int i = 0; i < this.listExamens.size(); i++) {
            sommeCoef += this.listExamens.get(i).getModule().getCoef();
        }
        // calcule la somme de multiplication
        double sommeCoefNote = 0;
        for (int i = 0; i < this.listExamens.size(); i++) {
            double coef = this.listExamens.get(i).getModule().getCoef();
            double note_ = this.listExamens.get(i).getNote();
            sommeCoefNote += coef * note_;
        }
        this.noteFinale = sommeCoefNote / sommeCoef;
        return this.noteFinale;
    }

    public String VerfierISAdmis() {
        if (calculemoyen() >= 10)
            return "est admis";// this.isAdmis=true;
        else
            return "n'est  pas admis";
    }

    public void printEtudiant() {

        System.out.println("l'etudiant nomé " + this.nom + " " + this.prenom
                + " qui a la note " + this.noteFinale + " qui est " + VerfierISAdmis());
    }

}
