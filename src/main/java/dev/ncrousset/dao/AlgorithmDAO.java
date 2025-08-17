package dev.ncrousset.dao;

import dev.ncrousset.db.DatabaseConnection;
import dev.ncrousset.model.Algorithm;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AlgorithmDAO {

    public List<Algorithm> getAllAlgorithms() {
        List<Algorithm> algorithms = new ArrayList<>();
        String sql = "SELECT id, title, description, known, last_practice FROM algorithms";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Algorithm algo = new Algorithm();
                algo.setId(rs.getInt("id"));
                algo.setTitle(rs.getString("title"));
                algo.setDescription(rs.getString("description"));
                algo.setKnown(rs.getBoolean("known"));
                Timestamp ts = rs.getTimestamp("last_practice");
                if (ts != null) {
                    algo.setLastPractice(ts.toLocalDateTime());
                }
                algorithms.add(algo);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return algorithms;
    }

    public Optional<Algorithm> getRandomUnknown() {
        String sql = "SELECT id, title, description, known, last_practice " +
                "FROM algorithms WHERE known = FALSE ORDER BY RAND() LIMIT 1";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                Algorithm a = new Algorithm();
                a.setId(rs.getInt("id"));
                a.setTitle(rs.getString("title"));
                a.setDescription(rs.getString("description"));
                a.setKnown(rs.getBoolean("known"));
                Timestamp ts = rs.getTimestamp("last_practice");
                if (ts != null) a.setLastPractice(ts.toLocalDateTime());
                return Optional.of(a);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    public boolean updateLastPracticeNow(int id) {
        String sql = "UPDATE algorithms SET last_practice = NOW() WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean markKnownAndStampNow(int id) {
        String sql = "UPDATE algorithms SET known = TRUE, last_practice = NOW() WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
