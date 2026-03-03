package com.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Module m1 = new Module("selenium", 3);
        Module m2 = new Module("cypress", 2);

        //etudiant avec  aucun examen
        Etudiant etudiant1 = new Etudiant("Ahmed", "ALi");
        Etudiant etudiant2 = new Etudiant("Sara", "Ben");
        Etudiant etudiant3 = new Etudiant("Youssef", "Karim");


        //creer examen  pour e1 avec note 0 par default
        Examen ex1_e1 = new Examen(m1);
        //gener  la note de l'examen
        ex1_e1.generateRandomNote();
        Examen ex2_e1 = new Examen(m2);
        ex2_e1.generateRandomNote();

        etudiant1.addExamen(ex1_e1);
        etudiant1.addExamen(ex2_e1);


        //Etudiant 2me
        //creer examen  pour e1 avec note 0 par default
        Examen ex1_e2 = new Examen(m1);
        //gener  la note de l'examen
        ex1_e2.generateRandomNote();
        Examen ex2_e2 = new Examen(m2);
        //gener la note 
        ex2_e1.generateRandomNote();

        etudiant2.addExamen(ex1_e2);
        etudiant2.addExamen(ex2_e2);
        



         //Etudiant 3me
        //creer examen  pour e1 avec note 0 par default
        Examen ex1_e3 = new Examen(m1);
        //gener  la note de l'examen
        ex1_e3.generateRandomNote();
        Examen ex2_e3 = new Examen(m2);
        //gener la note 
        ex2_e3.generateRandomNote();

        etudiant3.addExamen(ex1_e3);
        etudiant3.addExamen(ex2_e3);
        
        etudiant1.calculemoyen();
        etudiant2.calculemoyen();
        etudiant3.calculemoyen();

        etudiant1.printEtudiant();
        etudiant2.printEtudiant();
        etudiant3.printEtudiant();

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
        /*
         * double x = 10.0;
         * double y = 20.00;
         * double m = moyenne(x, y);
         * System.out.println("la moyenne est " + m);
         * ArrayList<Double> listmoy = new ArrayList<>();
         * listmoy.add(10.00);
         * listmoy.add(12.50);
         * listmoy.add(15.50);
         * double moy = moyenneList(listmoy);
         * System.out.println("la moyenne de la list est " + moy);
         */
        /*
         * ArrayList<Integer> listage = new ArrayList<>();
         * listage.add(20);
         * listage.add(15);
         * listage.add(40);
         * listage.add(13);
         * listage.add(40);
         * //int element = 40;
         * //int number = calculeElement(listage, element);
         * //System.out.println("l'emlement " + element + " est trouvé  " + number +
         * " fois");
         * int positionimpaire=getimpaire(listage);
         * System.out.println("la position est "+positionimpaire);
         */

        /*
         * for (int i = 0; i < listage.size(); i++) {
         * // verfierAgeVoid(listage.get(i));
         * String msg = verfierAge(listage.get(i));
         * System.out.println(msg);
         * }
         */

        // verifierAgeList(listage);
        // creer une fonction qui cherche un element(entier) dans une list
        // si elle le trouve le return sinon return -1

    }

    public static int getimpaire(ArrayList<Integer> l1) {
        for (int j = 0; j < l1.size(); j++) {
            if (l1.get(j) % 2 != 0)
                return j;
        }
        return -1;
    }

    public static int searchelement(ArrayList<Integer> l1, int element) {
        for (int i = 0; i < l1.size(); i++) {
            if (l1.get(i) == element) {
                return i;
            }
        }
        return -1;
    }

    public static int searchelementByFlag(ArrayList<Integer> l1, int element) {
        int position = -1;
        for (int i = 0; i < l1.size(); i++) {
            if (l1.get(i) == element) {
                position = i;
            }
        }
        return position;
    }

    // chercher combien de fois l'element est dans la list
    public static int calculeElement(ArrayList<Integer> l1, int element) {
        int compteur = 0;
        for (int i = 0; i < l1.size(); i++) {
            if (l1.get(i) == element) {
                compteur++;// compteur=compteur+1
            }
        }
        return compteur;
    }

    public static String verfierAge(int age) {
        if (age >= 18) {
            return "la personne qui agé " + age + " est majeur";
        } else {
            return "la personne qui agé " + age + " est mineur";
        }
    }

    public static void verifierAgeList(ArrayList<Integer> list) {
        for (int i = 0; i < list.size(); i++) {
            verfierAgeVoid(list.get(i));
        }

    }

    public static void verfierAgeVoid(int age) {
        if (age >= 18) {
            System.out.println("la personne qui agé " + age + " est majeur");
        } else {
            System.out.println("la personne qui agé " + age + " est mineur");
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



    //de verifier est la une liste est  impaire.
    //boolean  mais  la condtion  (de un element  qui paire)
    public static boolean veriferImpaire(ArrayList<Integer> list){
        int i=0;
    
        while(i<list.size()){
            if(list.get(i)%2==0){
                return false;
            }
            i++;
        }
        return true;

    }
   
    public static int doublenumber(int a, int b){
        int c=a*b;
        return c;
    }
   
    //calculer  combien d'element (x) exist  dans kla list 
    public static int getNumberElement(ArrayList<Examen> list,int note){
        int i=0;
        int compteur=0;
        while(i<list.size()){
            if(list.get(i).getNote()>=note){
                compteur++;
            }
            i++;
        }
        return compteur;

    }
}