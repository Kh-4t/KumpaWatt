package dao;

import model.Recommandation;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecommandationDAO {

    public void enregistrer(Recommandation r) throws SQLException {
        String sql = "INSERT INTO recommandation (menage_id, appareil_id, message, priorite, statut) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, r.getMenageId());
            if (r.getAppareilId() == null) {
                ps.setNull(2, Types.INTEGER);
            } else {
                ps.setInt(2, r.getAppareilId());
            }
            ps.setString(3, r.getMessage());
            ps.setString(4, r.getPriorite());
            ps.setString(5, r.getStatut() == null ? "NOUVELLE" : r.getStatut());
            ps.executeUpdate();
        }
    }

    public List<Recommandation> trouverParMenage(int menageId) throws SQLException {
        List<Recommandation> liste = new ArrayList<>();
        String sql = "SELECT * FROM recommandation WHERE menage_id=? ORDER BY id DESC";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, menageId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Recommandation r = new Recommandation();
                    r.setId(rs.getInt("id"));
                    r.setMenageId(rs.getInt("menage_id"));
                    int appId = rs.getInt("appareil_id");
                    r.setAppareilId(rs.wasNull() ? null : appId);
                    r.setMessage(rs.getString("message"));
                    r.setPriorite(rs.getString("priorite"));
                    r.setStatut(rs.getString("statut"));
                    Timestamp t = rs.getTimestamp("date_creation");
                    if (t != null) {
                        r.setDateCreation(t.toLocalDateTime());
                    }
                    liste.add(r);
                }
            }
        }
        return liste;
    }
}