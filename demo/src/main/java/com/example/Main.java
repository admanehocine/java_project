package com.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // System.out.println("Hello world!");
        /*
         * int weather = 3;
         * if (weather == 1) {
         * System.out.println("Bring an umbrella");
         * } else if (weather == 2) {
         * System.out.println("Wear sunglasses");
         * } else {
         * System.out.println("Just go outside normally");
         * }
         */

        /*
         * String role = "CHEF";
         * role = "ADMIN";
         * int age = 5;
         * if (role == "ADMIN" && age > 18) {
         * System.out.println("Accès complet accordé");
         * } else if (role == "UTILISATEUR" || age <= 10) {
         * System.out.println("Accès standard accordé");
         * } else {
         * System.out.println("Role inconnu, Accès refusé");
         * 
         * }
         */
        /*
         * int i;
         * float somme = 0;
         * for (i =0; i <= 10; i++) {
         * somme = somme + i;
         * }
         * System.out.println("la somme est " + somme);
         * 
         * float moyenne=somme/10;
         * System.out.println("la moyenne est " + moyenne);
         * 
         * //avec la boucle while*
         * i=0;
         * somme=0;
         * while(i<=10){
         * somme=somme+i;
         * i++;
         * }
         * System.out.println("la somme est " + somme);
         */
        /*double x = 10.0;
        double y = 20.00;
        double m = moyenne(x, y);
        System.out.println("la moyenne est " + m);
        ArrayList<Double> listmoy = new ArrayList<>();
        listmoy.add(10.00);
        listmoy.add(12.50);
        listmoy.add(15.50);
        double moy = moyenneList(listmoy);
        System.out.println("la moyenne de la list est " + moy);
        */


        ArrayList<Integer> listage=new ArrayList<>();
        listage.add(20);listage.add(15);
        listage.add(10);listage.add(40);
        
        for(int i=0;i<listage.size();i++ ){
            verfierAgeVoid(listage.get(i));
        }
    }

    public static String verfierAge(int age) {
        if (age >= 18) {
            return "la personne est majeur";
        } else {
            return "la personne est mineur";
        }
    }

    public static void verfierAgeVoid(int age) {
        if (age >= 18) {
            System.out.println("la personne qui agé "+age+" est majeur");
        } else {
             System.out.println( "la personne qui agé "+age+" est mineur");
        }
    }

    public static double moyenneList(ArrayList<Double> ania) {
        double somme = 0;
        for (int i = 0; i < ania.size(); i++) {
            somme = somme + ania.get(i);
        }
        return somme / ania.size();
    }

    public static double moyenne(double a, double b) {
        double moy = (a + b) / 2;
        return moy;
    }

}