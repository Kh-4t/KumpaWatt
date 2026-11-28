
package model;

public class Simmulation {
    private int id;
    private int appareilId;
    private String periode;
    private double anciennesHeures;
    private double nouvellesHeures;
    private double energieAvant;
    private double energieApres;
    private double economieKwh;

    public Simmulation() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getAppareilId() { return appareilId; }
    public void setAppareilId(int appareilId) { this.appareilId = appareilId; }
    public String getPeriode() { return periode; }
    public void setPeriode(String periode) { this.periode = periode; }
    public double getAnciennesHeures() { return anciennesHeures; }
    public void setAnciennesHeures(double anciennesHeures) { this.anciennesHeures = anciennesHeures; }
    public double getNouvellesHeures() { return nouvellesHeures; }
    public void setNouvellesHeures(double nouvellesHeures) { this.nouvellesHeures = nouvellesHeures; }
    public double getEnergieAvant() { return energieAvant; }
    public void setEnergieAvant(double energieAvant) { this.energieAvant = energieAvant; }
    public double getEnergieApres() { return energieApres; }
    public void setEnergieApres(double energieApres) { this.energieApres = energieApres; }
    public double getEconomieKwh() { return economieKwh; }
    public void setEconomieKwh(double economieKwh) { this.economieKwh = economieKwh; }
}