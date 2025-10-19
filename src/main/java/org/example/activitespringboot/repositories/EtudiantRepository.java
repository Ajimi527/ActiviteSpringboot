package org.example.activitespringboot.repositories;

import org.example.activitespringboot.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for the Etudiant entity.
 */
@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    // Standard CRUD operations are inherited.
    // Long corresponds to the data type of the Etudiant's primary key (idEtudiant).

    // --- Custom Finder Methods based on Etudiant attributes ---

    /**
     * Finds an Etudiant by their unique CIN (Carte d'Identité Nationale).
     * @param cin The student's CIN number.
     * @return An Optional containing the Etudiant, or empty if not found.
     */
    Optional<Etudiant> findByCin(String cin);

    /**
     * Finds all Etudiants from a specific school.
     * @param ecole The name of the school.
     * @return A list of Etudiant entities.
     */
    List<Etudiant> findByEcole(String ecole);

    /**
     * Finds an Etudiant by their first and last name.
     * @param nomEt The student's last name.
     * @param prenomEt The student's first name.
     * @return A list of Etudiant entities matching the name.
     */
    List<Etudiant> findByNomEtAndPrenomEt(String nomEt, String prenomEt);


    // --- Custom Finder Methods based on Relationships (e.g., Reservation) ---

    // The diagram shows a 1:* relationship between Etudiant and Reservation.
    /**
     * Finds all Etudiants that have a valid reservation.
     * @param isValid The validity status of the reservation (true or false).
     * @return A list of Etudiant entities.
     */
    // Assuming the Etudiant entity has a Set<Reservation> named 'reservations':
    // List<Etudiant> findByReservations_EstValide(boolean isValid);
}