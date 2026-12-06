package dao;

import model.Simulation;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SimulationDAO {

    public void enregistrer(Simulation s) throws SQLException {
        String sql = "INSERT INTO simulation (appareil_id, periode, anciennes_heures, nouvelles_heures, "
                + "energie_avant, energie_apres, economie_kwh) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, s.getAppareilId());
            ps.setString(2, s.getPeriode());
            ps.setDouble(3, s.getAnciennesHeures());
            ps.setDouble(4, s.getNouvellesHeures());
            ps.setDouble(5, s.getEnergieAvant());
            ps.setDouble(6, s.getEnergieApres());
            ps.setDouble(7, s.getEconomieKwh());
            ps.executeUpdate();
        }
    }

    public List<Simulation> trouverParAppareil(int appareilId) throws SQLException {
        return lire("SELECT * FROM simulation WHERE appareil_id=? ORDER BY id DESC", appareilId);
    }

    public List<Simulation> trouverParMenage(int menageId) throws SQLException {
        return lire("SELECT s.* FROM simulation s JOIN appareil a ON a.id = s.appareil_id "
                + "WHERE a.menage_id=? ORDER BY s.id DESC", menageId);
    }

    private List<Simulation> lire(String sql, int param) throws SQLException {
        List<Simulation> liste = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, param);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Simulation s = new Simulation();
                    s.setId(rs.getInt("id"));
                    s.setAppareilId(rs.getInt("appareil_id"));
                    s.setPeriode(rs.getString("periode"));
                    s.setAnciennesHeures(rs.getDouble("anciennes_heures"));
                    s.setNouvellesHeures(rs.getDouble("nouvelles_heures"));
                    s.setEnergieAvant(rs.getDouble("energie_avant"));
                    s.setEnergieApres(rs.getDouble("energie_apres"));
                    s.setEconomieKwh(rs.getDouble("economie_kwh"));
                    liste.add(s);
                }
            }
        }
        return liste;
    }
}