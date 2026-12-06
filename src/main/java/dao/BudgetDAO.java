package dao;

import model.budget;
import util.DatabaseConnection;
import util.Validateur;

import java.sql.*;

public class BudgetDAO {

    public void enregistrer(budget b) throws SQLException {
        Validateur.verifierBudget(b.getBudgetFcfa());
        Validateur.verifierTarif(b.getTarifKwh());
        String sql = "INSERT INTO budget (menage_id, periode, budget_fcfa, seuil_alerte_pct, tarif_kwh) "
                + "VALUES (?, ?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE budget_fcfa=VALUES(budget_fcfa), "
                + "seuil_alerte_pct=VALUES(seuil_alerte_pct), tarif_kwh=VALUES(tarif_kwh)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, b.getMenageId());
            ps.setString(2, b.getPeriode());
            ps.setDouble(3, b.getBudgetFcfa());
            ps.setDouble(4, b.getSeuilAlertePct());
            ps.setDouble(5, b.getTarifKwh());
            ps.executeUpdate();
        }
    }

    public budget trouverParMenageEtPeriode(int menageId, String periode) throws SQLException {
        String sql = "SELECT * FROM budget WHERE menage_id=? AND periode=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, menageId);
            ps.setString(2, periode);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    budget b = new budget();
                    b.setId(rs.getInt("id"));
                    b.setMenageId(rs.getInt("menage_id"));
                    b.setPeriode(rs.getString("periode"));
                    b.setBudgetFcfa(rs.getDouble("budget_fcfa"));
                    b.setSeuilAlertePct(rs.getDouble("seuil_alerte_pct"));
                    b.setTarifKwh(rs.getDouble("tarif_kwh"));
                    return b;
                }
            }
        }
        return null;
    }
}