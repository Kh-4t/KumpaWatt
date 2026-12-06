package dao;

import model.Appareil;
import util.DatabaseConnection;
import util.Validateur;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppareilDAO {

    public int ajouter(Appareil a) throws SQLException {
        Validateur.verifierAppareil(a);
        String sql = "INSERT INTO appareil (menage_id, nom, categorie, puissance_w, heures_jour, jours_mois) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, a.getMenageId());
            ps.setString(2, a.getNom());
            ps.setString(3, a.getCategorie());
            ps.setDouble(4, a.getPuissanceW());
            ps.setDouble(5, a.getHeuresJour());
            ps.setInt(6, a.getJoursMois());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    a.setId(rs.getInt(1));
                    return a.getId();
                }
            }
        }
        return -1;
    }

    public void modifier(Appareil a) throws SQLException {
        Validateur.verifierAppareil(a);
        String sql = "UPDATE appareil SET nom=?, categorie=?, puissance_w=?, heures_jour=?, jours_mois=? WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, a.getNom());
            ps.setString(2, a.getCategorie());
            ps.setDouble(3, a.getPuissanceW());
            ps.setDouble(4, a.getHeuresJour());
            ps.setInt(5, a.getJoursMois());
            ps.setInt(6, a.getId());
            ps.executeUpdate();
        }
    }

    public void supprimer(int id) throws SQLException {
        String sql = "DELETE FROM appareil WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public Appareil trouverParId(int id) throws SQLException {
        String sql = "SELECT * FROM appareil WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return construire(rs);
                }
            }
        }
        return null;
    }

    public List<Appareil> trouverParMenage(int menageId) throws SQLException {
        List<Appareil> liste = new ArrayList<>();
        String sql = "SELECT * FROM appareil WHERE menage_id=? ORDER BY nom";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, menageId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    liste.add(construire(rs));
                }
            }
        }
        return liste;
    }

    private Appareil construire(ResultSet rs) throws SQLException {
        Appareil a = new Appareil();
        a.setId(rs.getInt("id"));
        a.setMenageId(rs.getInt("menage_id"));
        a.setNom(rs.getString("nom"));
        a.setCategorie(rs.getString("categorie"));
        a.setPuissanceW(rs.getDouble("puissance_w"));
        a.setHeuresJour(rs.getDouble("heures_jour"));
        a.setJoursMois(rs.getInt("jours_mois"));
        return a;
    }
}