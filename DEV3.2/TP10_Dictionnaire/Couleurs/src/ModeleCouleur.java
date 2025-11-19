package TP10_Dictionnaire.Couleurs.src;
import java.util.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ModeleCouleur {
    private Map<String, Color> couleurs;  // Association nom → couleur
    private String cheminFichier;         // Nom ou chemin du fichier rgb.txt


    public ModeleCouleur(String src){
        this.cheminFichier = src;
        this.chargerCouleurs();
    }

    public void chargerCouleurs(){
        try{
            FileReader fr =new FileReader(cheminFichier); // lit un fichier et place des donne dans le buffer
            BufferedReader br =new BufferedReader(fr); // lit dans le buffer et place les donnees dans le programe 
            String ligne;
            try {
                while ((ligne = br.readLine()) != null) {
                    // netoiyage
                    ligne.trim();
                    if (ligne.isEmpty()) {
                        continue;
                    }else{
                        this.traiter_ligne(ligne);
                    }
                }
            } catch(IOException e) {
                System.err.println("Erreur de lecture dans rgb.txt !");
            }
            try {
                br.close();
            } catch(IOException e) {
                System.err.println("Erreur de fermeture de rgb.txt !");
            }
        } catch(FileNotFoundException e) {
            System.err.println("Erreur d'ouverture de rgb.txt !");
        }
    }

    public void traiter_ligne(String ligne){
        String[] tab;
        tab = ligne.split("\\S+");

        // verication: est ce qu'on a toute les info
        if (tab.length >= 4) {
            int r,g,b;
            String nom = "";
            Color couleur;
            r = Integer.parseInt(tab[0]);
            b = Integer.parseInt(tab[1]);
            g = Integer.parseInt(tab[2]);
            for (int i = 3; i < tab.length; i++) {
                nom += tab[i]+" ";
            }

            couleur =new Color(r, g, b);
            this.couleurs.put(nom, couleur);        
        }else{ // so non  j'ignore la ligne 
            System.err.println("Ligne ignorée : " + ligne);
        }
    }

    public Set<String> getNomsCouleurs(){
        return this.couleurs.keySet();
    }

    public Color getCouleur(String nom){
        return this.couleurs.get(nom);
    }
}
