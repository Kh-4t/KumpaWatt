package model;

public class Appareil {

        private int id;
        private int menageId;
        private String nom;
        private String categorie;
        private double puissanceW;
        private double heuresJour;
        private int joursMois;

        public Appareil() {}

        public Appareil(int menageId, String nom, String categorie,
                        double puissanceW, double heuresJour, int joursMois) {
            this.menageId = menageId;
            this.nom = nom;
            this.categorie = categorie;
            this.puissanceW = puissanceW;
            this.heuresJour = heuresJour;
            this.joursMois = joursMois;
        }

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public int getMenageId() { return menageId; }
        public void setMenageId(int menageId) { this.menageId = menageId; }
        public String getNom() { return nom; }
        public void setNom(String nom) { this.nom = nom; }
        public String getCategorie() { return categorie; }
        public void setCategorie(String categorie) { this.categorie = categorie; }
        public double getPuissanceW() { return puissanceW; }
        public void setPuissanceW(double puissanceW) { this.puissanceW = puissanceW; }
        public double getHeuresJour() { return heuresJour; }
        public void setHeuresJour(double heuresJour) { this.heuresJour = heuresJour; }
        public int getJoursMois() { return joursMois; }
        public void setJoursMois(int joursMois) { this.joursMois = joursMois; }

        @Override
        public String toString() { return nom; }
    }

