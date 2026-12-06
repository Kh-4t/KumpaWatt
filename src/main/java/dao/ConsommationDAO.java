package dao;

import model.Consommation;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConsommationDAO {

    public void enregistrer(Consommation c) throws SQLException {
        String sql = "INSERT INTO consommation (appareil_id, periode, energie_kwh, cout_estime_fcfa) "
                + "VALUES (?, ?, ?, ?)";
        try (Connection cn = DatabaseConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, c.getAppareilId());
            ps.setString(2, c.getPeriode());
            ps.setDouble(3, c.getEnergieKwh());
            ps.setDouble(4, c.getCoutEstimeFcfa());
            ps.executeUpdate();
        }
    }

    public List<Consommation> trouverParPeriode(int menageId, String periode) throws SQLException {
        List<Consommation> liste = new ArrayList<>();
        String sql = "SELECT c.* FROM consommation c "
                + "JOIN appareil a ON a.id = c.appareil_id "
                + "WHERE a.menage_id = ? AND c.periode = ? ORDER BY c.date_calcul";
        try (Connection cn = DatabaseConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, menageId);
            ps.setString(2, periode);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Consommation c = new Consommation();
                    c.setId(rs.getInt("id"));
                    c.setAppareilId(rs.getInt("appareil_id"));
                    c.setPeriode(rs.getString("periode"));
                    c.setEnergieKwh(rs.getDouble("energie_kwh"));
                    c.setCoutEstimeFcfa(rs.getDouble("cout_estime_fcfa"));
                    Timestamp t = rs.getTimestamp("date_calcul");
                    if (t != null) {
                        c.setDateCalcul(t.toLocalDateTime());
                    }
                    liste.add(c);
                }
            }
        }
        return liste;
    }
}