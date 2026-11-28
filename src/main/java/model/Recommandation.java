package model;

import java.time.LocalDateTime;

public class Recommandation {
    private int id;
    private int menageId;
    private Integer appareilId;   // peut être null
    private String message;
    private String priorite;      // "BASSE", "MOYENNE", "HAUTE"
    private LocalDateTime dateCreation;
    private String statut;

    public Recommandation() {}

    public Recommandation(int menageId, Integer appareilId, String message, String priorite) {
        this.menageId = menageId;
        this.appareilId = appareilId;
        this.message = message;
        this.priorite = priorite;
        this.statut = "NOUVELLE";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getMenageId() { return menageId; }
    public void setMenageId(int menageId) { this.menageId = menageId; }
    public Integer getAppareilId() { return appareilId; }
    public void setAppareilId(Integer appareilId) { this.appareilId = appareilId; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getPriorite() { return priorite; }
    public void setPriorite(String priorite) { this.priorite = priorite; }
    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
}


