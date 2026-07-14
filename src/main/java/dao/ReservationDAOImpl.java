package dao;

import database.DatabaseHelper;
import model.Reservation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Implementation of ReservationDAO using JDBC and SQLite.
 */
public class ReservationDAOImpl implements ReservationDAO {

    @Override
    public void insertReservation(Reservation reservation) throws SQLException {
        String sql = "INSERT INTO reservations (pnr, passenger_name, train_number, train_name, " +
                "class_type, journey_date, source_station, destination_station) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, reservation.getPnr());
            pstmt.setString(2, reservation.getPassengerName());
            pstmt.setInt(3, reservation.getTrainNumber());
            pstmt.setString(4, reservation.getTrainName());
            pstmt.setString(5, reservation.getClassType());
            pstmt.setString(6, reservation.getJourneyDate());
            pstmt.setString(7, reservation.getSourceStation());
            pstmt.setString(8, reservation.getDestinationStation());
            
            pstmt.executeUpdate();
        }
    }

    @Override
    public Reservation getReservationByPnr(String pnr) throws SQLException {
        String sql = "SELECT id, pnr, passenger_name, train_number, train_name, " +
                "class_type, journey_date, source_station, destination_station " +
                "FROM reservations WHERE pnr = ?";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, pnr);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Reservation(
                            rs.getInt("id"),
                            rs.getString("pnr"),
                            rs.getString("passenger_name"),
                            rs.getInt("train_number"),
                            rs.getString("train_name"),
                            rs.getString("class_type"),
                            rs.getString("journey_date"),
                            rs.getString("source_station"),
                            rs.getString("destination_station")
                    );
                }
            }
        }
        return null;
    }

    @Override
    public boolean deleteReservation(String pnr) throws SQLException {
        String sql = "DELETE FROM reservations WHERE pnr = ?";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, pnr);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        }
    }

    @Override
    public String getLatestPnr() throws SQLException {
        String sql = "SELECT pnr FROM reservations ORDER BY id DESC LIMIT 1";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            if (rs.next()) {
                return rs.getString("pnr");
            }
        }
        return null;
    }
}
