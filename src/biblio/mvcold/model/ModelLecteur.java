package biblio.mvcold.model;

import biblio.metier.Lecteur;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static biblio.utilitaires.Utilitaire.getDate;

public class ModelLecteur extends DAO<Lecteur> implements DAOSpecialLecteur {
    private List<Lecteur> listLecteurDatas = new ArrayList<>();

    @Override
    public Lecteur add(Lecteur l) {
        boolean present = listLecteurDatas.contains(l);

        if (!present) {
            listLecteurDatas.add(l);
            notifyObservers();

            return l;
        } else return null;
    }

    @Override
    public boolean remove(Lecteur l) {
        boolean ok = listLecteurDatas.remove(l);
        notifyObservers();

        return ok;
    }

    @Override
    public Lecteur update(Lecteur l) {
        int p = listLecteurDatas.indexOf(l);

        if (p < 0) return null;

        listLecteurDatas.set(p, l);
        notifyObservers();

        return l;
    }

    @Override
    public Lecteur read(Lecteur rechLecteur) {
        int p = listLecteurDatas.indexOf(rechLecteur);

        if (p < 0) return null;

        return listLecteurDatas.get(p);
    }

    @Override
    public List<Lecteur> getAll() {
        return listLecteurDatas;
    }

    @Override
    public void ajoutChargementParFichier() {
        /* Enoncé V7
        2.Créez manuellement(avec notepad) un fichier "nouveaux_lecteurs.txt" contenant les informations d'une série de nouveaux lecteurs.
         */
        File f = new File("C:\\Ugur Kulaksiz Condorcet Mons Cours\\BAC 2 2023-2024 Ugur Kulaksiz\\Q2\\POO 2\\nouveaux_lecteurs.txt");
        try (FileReader fr = new FileReader(f)) {
            Scanner sc = new Scanner(fr);

            while (sc.hasNext()) {
                // Lire chaque ligne du fichier
                String ligne = sc.nextLine();

                // Séparer les informations du lecteur
                String[] infos = ligne.split(", ");

                String nom = infos[0];
                String prenom = infos[1];
                String dns = infos[2];
                LocalDate dn = getDate(dns);
                String adresse = infos[3];
                String mail = infos[4];
                String tel = infos[5];

                // Ajouter le nouveau lecteur à la liste des lecteurs
                add(new Lecteur(nom, prenom, dn, adresse, mail, tel));
            }
        } catch (FileNotFoundException e) {
            System.err.println("Erreur de fichier : " + e);
        } catch (IOException e) {
            System.err.println("Erreur de fichier : " + e);
        } catch (Exception e) {
            System.err.println("Erreur de fichier : " + e);
        }

    }
}
