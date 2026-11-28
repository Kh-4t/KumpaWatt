package model;
import java.time.LocalDateTime;
public class Consommation {




        private int id;
        private int appareilId;
        private String periode;
        private double energieKwh;
        private double coutEstimeFcfa;
        private LocalDateTime dateCalcul;

        public Consommation() {}

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public int getAppareilId() { return appareilId; }
        public void setAppareilId(int appareilId) { this.appareilId = appareilId; }
        public String getPeriode() { return periode; }
        public void setPeriode(String periode) { this.periode = periode; }
        public double getEnergieKwh() { return energieKwh; }
        public void setEnergieKwh(double energieKwh) { this.energieKwh = energieKwh; }
        public double getCoutEstimeFcfa() { return coutEstimeFcfa; }
        public void setCoutEstimeFcfa(double coutEstimeFcfa) { this.coutEstimeFcfa = coutEstimeFcfa; }
        public LocalDateTime getDateCalcul() { return dateCalcul; }
        public void setDateCalcul(LocalDateTime dateCalcul) { this.dateCalcul = dateCalcul; }
    }

