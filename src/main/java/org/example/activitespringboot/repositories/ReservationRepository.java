package org.example.activitespringboot.repositories;

import org.example.activitespringboot.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for the Reservation entity.
 */
@Repository
public interface ReservationRepository extends JpaRepository<Reservation, String> {
    // The second generic type is String, matching the idReservation type.

    // --- Custom Finder Methods based on Reservation attributes ---

    /**
     * Finds a Reservation by its unique ID.
     * (Provided by JpaRepository, but explicitly returning Optional<Reservation> is good practice)
     * @param idReservation The unique identifier of the reservation.
     * @return An Optional containing the Reservation, or empty if not found.
     */
    Optional<Reservation> findById(String idReservation);

    /**
     * Finds all Reservations that are currently valid or invalid.
     * @param estValide The validity status (true or false).
     * @return A list of Reservation entities matching the validity status.
     */
    List<Reservation> findByEstValide(boolean estValide);

    /**
     * Finds all Reservations for a specific academic year.
     * @param anneeUniversitaire The academic year (Date type in the entity).
     * @return A list of Reservation entities.
     */
    List<Reservation> findByAnneeUniversitaire(Date anneeUniversitaire);

    // --- Custom Finder Methods based on Relationships (Chambre, Etudiant) ---

    /**
     * Finds all valid Reservations associated with a specific Student (Etudiant).
     * (Assuming the Reservation entity has a field named 'etudiant' referencing the Etudiant entity).
     * @param idEtudiant The ID of the associated student.
     * @param estValide The validity status (e.g., true).
     * @return A list of Reservation entities.
     */
    List<Reservation> findByEtudiant_IdEtudiantAndEstValide(Long idEtudiant, boolean estValide);

    /**
     * Finds all Reservations made for a specific Room (Chambre).
     * (Assuming the Reservation entity has a field named 'chambre' referencing the Chambre entity).
     * @param idChambre The ID of the associated room.
     * @return A list of Reservation entities.
     */
    List<Reservation> findByChambre_IdChambre(Long idChambre);
}