package model;
import java.time.LocalDateTime;
public class menage {

        private int id;
        private String nom;
        private String adresse;
        private LocalDateTime dateCreation;

        public menage() {}

        public menage(String nom, String adresse) {
            this.nom = nom;
            this.adresse = adresse;
        }

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getNom() { return nom; }
        public void setNom(String nom) { this.nom = nom; }
        public String getAdresse() { return adresse; }
        public void setAdresse(String adresse) { this.adresse = adresse; }
        public LocalDateTime getDateCreation() { return dateCreation; }
        public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }

        @Override
        public String toString() { return nom; }
    }

