package app;

import dao.AppareilDAO;
import model.Appareil;

import java.util.List;

public class TestAppareilDAO {
    public static void main(String[] args) {
        try {
            List<Appareil> liste = new AppareilDAO().trouverParMenage(1);
            System.out.println(liste.size() + " appareil(s) trouvé(s) :");
            for (Appareil a : liste) {
                System.out.println("- " + a.getNom() + " : " + a.getPuissanceW() + " W, "
                        + a.getHeuresJour() + " h/jour, " + a.getJoursMois() + " j/mois");
            }
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}