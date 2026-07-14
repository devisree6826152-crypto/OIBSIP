package service;

import dao.ReservationDAO;
import dao.ReservationDAOImpl;
import model.Reservation;
import utils.DateValidator;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

/**
 * Service class handling business logic, validation, PNR generation,
 * and mapping train numbers to names.
 */
public class ReservationService {
    private final ReservationDAO reservationDAO;
    private static final Map<Integer, String> TRAIN_MAP = new HashMap<>();

    static {
        TRAIN_MAP.put(101, "Rajdhani Express");
        TRAIN_MAP.put(102, "Shatabdi Express");
        TRAIN_MAP.put(103, "Duronto Express");
        TRAIN_MAP.put(104, "Garib Rath");
        TRAIN_MAP.put(105, "Vande Bharat");
    }

    public ReservationService() {
        this.reservationDAO = new ReservationDAOImpl();
    }

    /**
     * Maps a train number to its corresponding name.
     * @param trainNumber the train number
     * @return the train name, or null if not found
     */
    public String getTrainName(int trainNumber) {
        return TRAIN_MAP.get(trainNumber);
    }

    /**
     * Checks if a train number exists in the predefined map.
     * @param trainNumber the train number to check
     * @return true if valid, false otherwise
     */
    public boolean isValidTrainNumber(int trainNumber) {
        return TRAIN_MAP.containsKey(trainNumber);
    }

    /**
     * Generates a unique, sequential PNR string.
     * Starts at PNR20260001 and increments the numerical suffix.
     * @return the generated PNR string
     * @throws SQLException if a database error occurs
     */
    public synchronized String generateNextPnr() throws SQLException {
        String latestPnr = reservationDAO.getLatestPnr();
        if (latestPnr != null && latestPnr.startsWith("PNR")) {
            try {
                String numericPart = latestPnr.substring(3);
                long nextNumber = Long.parseLong(numericPart) + 1;
                return "PNR" + nextNumber;
            } catch (NumberFormatException e) {
                System.err.println("Error parsing latest PNR numeric part: " + e.getMessage());
            }
        }
        return "PNR20260001";
    }

    /**
     * Validates and saves a reservation.
     * @param reservation the reservation details
     * @return the saved Reservation containing the generated PNR
     * @throws IllegalArgumentException if validation fails
     * @throws SQLException if a database error occurs
     */
    public Reservation bookTicket(Reservation reservation) throws IllegalArgumentException, SQLException {
        // 1. Validate Passenger Name
        if (reservation.getPassengerName() == null || reservation.getPassengerName().trim().isEmpty()) {
            throw new IllegalArgumentException("Passenger Name is required.");
        }

        // 2. Validate Train Number and Name
        int trainNumber = reservation.getTrainNumber();
        if (!isValidTrainNumber(trainNumber)) {
            throw new IllegalArgumentException("Invalid Train Number. Please choose a valid train (101-105).");
        }
        
        String trainName = getTrainName(trainNumber);
        reservation.setTrainName(trainName);

        // 3. Validate Class Type
        String classType = reservation.getClassType();
        if (classType == null || classType.trim().isEmpty()) {
            throw new IllegalArgumentException("Class Type is required.");
        }

        // 4. Validate Journey Date
        String journeyDate = reservation.getJourneyDate();
        if (journeyDate == null || !DateValidator.isValid(journeyDate)) {
            throw new IllegalArgumentException("Invalid Journey Date format. Use yyyy-MM-dd (e.g., 2026-08-15) and ensure it is a valid calendar date.");
        }

        // 5. Validate Source Station
        if (reservation.getSourceStation() == null || reservation.getSourceStation().trim().isEmpty()) {
            throw new IllegalArgumentException("Source Station is required.");
        }

        // 6. Validate Destination Station
        if (reservation.getDestinationStation() == null || reservation.getDestinationStation().trim().isEmpty()) {
            throw new IllegalArgumentException("Destination Station is required.");
        }

        if (reservation.getSourceStation().equalsIgnoreCase(reservation.getDestinationStation())) {
            throw new IllegalArgumentException("Source and Destination stations cannot be the same.");
        }

        // Generate PNR
        String pnr = generateNextPnr();
        reservation.setPnr(pnr);

        // Save to Database
        reservationDAO.insertReservation(reservation);
        return reservation;
    }

    /**
     * Fetches a reservation by its PNR.
     * @param pnr the PNR to search for
     * @return the Reservation record
     * @throws IllegalArgumentException if PNR is invalid
     * @throws SQLException if a database error occurs
     */
    public Reservation getReservation(String pnr) throws IllegalArgumentException, SQLException {
        if (pnr == null || pnr.trim().isEmpty()) {
            throw new IllegalArgumentException("PNR Number is required.");
        }
        Reservation reservation = reservationDAO.getReservationByPnr(pnr.trim());
        if (reservation == null) {
            throw new IllegalArgumentException("No reservation found for PNR: " + pnr);
        }
        return reservation;
    }

    /**
     * Cancels (deletes) a reservation by its PNR.
     * @param pnr the PNR of the reservation to cancel
     * @return true if successfully cancelled, false otherwise
     * @throws IllegalArgumentException if PNR is invalid
     * @throws SQLException if a database error occurs
     */
    public boolean cancelReservation(String pnr) throws IllegalArgumentException, SQLException {
        if (pnr == null || pnr.trim().isEmpty()) {
            throw new IllegalArgumentException("PNR Number is required.");
        }
        // Verify reservation exists first
        getReservation(pnr);
        return reservationDAO.deleteReservation(pnr.trim());
    }
}
