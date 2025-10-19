package org.example.activitespringboot.repositories;

import org.example.activitespringboot.entity.Universite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository interface for the Universite entity.
 */
@Repository
public interface UniversiteRepository extends JpaRepository<Universite, Long> {

    // --- Custom Finder Methods based on Universite attributes ---

    /**
     * Finds a Universite by its unique name.
     * @param nomUniversite The name of the university.
     * @return The Universite entity, or null if not found.
     */
    Universite findByNomUniversite(String nomUniversite);

    /**
     * Finds all Universites located at a specific address.
     * @param adresse The address of the university.
     * @return A list of Universite entities.
     */
    List<Universite> findByAdresse(String adresse);

    // --- Custom Finder Methods based on Relationships (Foyer) ---

    // The Universite entity is linked to Foyer (1:1).


    /**
     * Finds the University associated with a specific Foyer ID.
     * (Assuming the Foyer entity has a field named 'universite' referencing the Universite entity).
     * @param idFoyer The ID of the associated Foyer.
     * @return The Universite entity, or null if not found.
     */
    Universite findByFoyer_IdFoyer(Long idFoyer);
}