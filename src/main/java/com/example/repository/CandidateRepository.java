package com.example.repository;

import com.example.util.DBConnection;
import com.example.model.*;
import org.springframework.stereotype.Repository;

import java.sql.*;

@Repository
public class CandidateRepository {

    public boolean saveExperience(ExperienceCandidate expCandidate) {
        Connection conn = DBConnection.getConnection();
        if (conn == null) return false;

        String sqlBase = "INSERT INTO candidates (candidate_type, full_name, birth_date, address, home_town, phone, email) VALUES (?, ?, ?, ?, ?, ?, ?)";
        String sqlSub = "INSERT INTO experience_candidates (candidate_id, exp_in_year, pro_skill, last_highest_vocation) VALUES (?, ?, ?, ?)";

        try {
            conn.setAutoCommit(false);

            try (PreparedStatement psBase = conn.prepareStatement(sqlBase, Statement.RETURN_GENERATED_KEYS)) {
                Candidate base = expCandidate.getBaseCandidate();
                psBase.setInt(1, 1);
                psBase.setString(2, base.getFullName());
                psBase.setString(3, base.getBirthDate());
                psBase.setString(4, base.getAddress());
                psBase.setString(5, base.getHomeTown());
                psBase.setString(6, base.getPhone());
                psBase.setString(7, base.getEmail());
                psBase.executeUpdate();

                int insertedId = 0;
                try (ResultSet rs = psBase.getGeneratedKeys()) {
                    if (rs.next()) {
                        insertedId = rs.getInt(1);
                    }
                }

                try (PreparedStatement psSub = conn.prepareStatement(sqlSub)) {
                    psSub.setInt(1, insertedId);
                    psSub.setDouble(2, expCandidate.getExpInYear());
                    psSub.setString(3, expCandidate.getProSkill());
                    psSub.setString(4, expCandidate.getLastHighestVocation());
                    psSub.executeUpdate();
                }
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            try { conn.rollback(); } catch (SQLException ex) { System.err.println("Rollback failed: " + ex.getMessage()); }
            System.err.println("SQL Error in saveExperience: " + e.getMessage());
            return false;
        } finally {
            try { conn.close(); } catch (SQLException e) { System.err.println("Close connection failed: " + e.getMessage()); }
        }
    }

    public boolean saveFresher(FresherCandidate fresherCandidate) {
        Connection conn = DBConnection.getConnection();
        if (conn == null) return false;

        String sqlBase = "INSERT INTO candidates (candidate_type, full_name, birth_date, address, home_town, phone, email) VALUES (?, ?, ?, ?, ?, ?, ?)";
        String sqlSub = "INSERT INTO fresher_candidates (candidate_id, graduation_date, graduation_rank, education) VALUES (?, ?, ?, ?)";

        try {
            conn.setAutoCommit(false);

            try (PreparedStatement psBase = conn.prepareStatement(sqlBase, Statement.RETURN_GENERATED_KEYS)) {
                Candidate base = fresherCandidate.getBaseCandidate();
                psBase.setInt(1, 2);
                psBase.setString(2, base.getFullName());
                psBase.setString(3, base.getBirthDate());
                psBase.setString(4, base.getAddress());
                psBase.setString(5, base.getHomeTown());
                psBase.setString(6, base.getPhone());
                psBase.setString(7, base.getEmail());
                psBase.executeUpdate();

                int insertedId = 0;
                try (ResultSet rs = psBase.getGeneratedKeys()) {
                    if (rs.next()) {
                        insertedId = rs.getInt(1);
                    }
                }

                try (PreparedStatement psSub = conn.prepareStatement(sqlSub)) {
                    psSub.setInt(1, insertedId);
                    psSub.setString(2, fresherCandidate.getGraduationDate());
                    psSub.setString(3, fresherCandidate.getGraduationRank());
                    psSub.setString(4, fresherCandidate.getEducation());
                    psSub.executeUpdate();
                }
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            try { conn.rollback(); } catch (SQLException ex) { System.err.println("Rollback failed: " + ex.getMessage()); }
            System.err.println("SQL Error in saveFresher: " + e.getMessage());
            return false;
        } finally {
            try { conn.close(); } catch (SQLException e) { System.err.println("Close connection failed: " + e.getMessage()); }
        }
    }

    public boolean saveIntern(InternCandidate internCandidate) {
        Connection conn = DBConnection.getConnection();
        if (conn == null) return false;

        String sqlBase = "INSERT INTO candidates (candidate_type, full_name, birth_date, address, home_town, phone, email) VALUES (?, ?, ?, ?, ?, ?, ?)";
        String sqlSub = "INSERT INTO intern_candidates (candidate_id, major, semester, university_name, expected_graduation_date) VALUES (?, ?, ?, ?, ?)";

        try {
            conn.setAutoCommit(false);

            try (PreparedStatement psBase = conn.prepareStatement(sqlBase, Statement.RETURN_GENERATED_KEYS)) {
                Candidate base = internCandidate.getBaseCandidate();
                psBase.setInt(1, 3);
                psBase.setString(2, base.getFullName());
                psBase.setString(3, base.getBirthDate());
                psBase.setString(4, base.getAddress());
                psBase.setString(5, base.getHomeTown());
                psBase.setString(6, base.getPhone());
                psBase.setString(7, base.getEmail());
                psBase.executeUpdate();

                int insertedId = 0;
                try (ResultSet rs = psBase.getGeneratedKeys()) {
                    if (rs.next()) {
                        insertedId = rs.getInt(1);
                    }
                }

                try (PreparedStatement psSub = conn.prepareStatement(sqlSub)) {
                    psSub.setInt(1, insertedId);
                    psSub.setString(2, internCandidate.getMajor());
                    psSub.setInt(3, internCandidate.getSemester());
                    psSub.setString(4, internCandidate.getUniversityName());
                    psSub.setString(5, internCandidate.getExpectedGraduationDate());
                    psSub.executeUpdate();
                }
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            try { conn.rollback(); } catch (SQLException ex) { System.err.println("Rollback failed: " + ex.getMessage()); }
            System.err.println("SQL Error in saveIntern: " + e.getMessage());
            return false;
        } finally {
            try { conn.close(); } catch (SQLException e) { System.err.println("Close connection failed: " + e.getMessage()); }
        }
    }
}