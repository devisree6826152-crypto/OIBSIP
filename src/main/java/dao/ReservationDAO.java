package dao;

import model.Reservation;
import java.sql.SQLException;

/**
 * Interface defining Data Access Object operations for Reservations.
 */
public interface ReservationDAO {
    
    /**
     * Inserts a new reservation record into the database.
     * @param reservation the reservation details
     * @throws SQLException if a database access error occurs
     */
    void insertReservation(Reservation reservation) throws SQLException;
    
    /**
     * Retrieves a reservation record from the database by its PNR.
     * @param pnr the passenger name record identifier
     * @return the Reservation record, or null if not found
     * @throws SQLException if a database access error occurs
     */
    Reservation getReservationByPnr(String pnr) throws SQLException;
    
    /**
     * Deletes a reservation record from the database by its PNR.
     * @param pnr the passenger name record identifier
     * @return true if a record was deleted, false otherwise
     * @throws SQLException if a database access error occurs
     */
    boolean deleteReservation(String pnr) throws SQLException;
    
    /**
     * Fetches the latest generated PNR value from the database to assist in sequential generation.
     * @return the latest PNR String, or null if no records exist
     * @throws SQLException if a database access error occurs
     */
    String getLatestPnr() throws SQLException;
}
