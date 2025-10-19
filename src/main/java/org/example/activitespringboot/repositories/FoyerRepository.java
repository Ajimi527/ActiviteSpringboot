package org.example.activitespringboot.repositories;

import org.example.activitespringboot.entity.Foyer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository interface for the Foyer entity.
 */
@Repository
public interface FoyerRepository extends JpaRepository<Foyer, Long> {

    // --- Custom Finder Methods based on Foyer attributes ---

    /**
     * Finds a Foyer by its name.
     * @param nomFoyer The name of the foyer.
     * @return The Foyer entity, or null if not found.
     */
    Foyer findByNomFoyer(String nomFoyer);

    /**
     * Finds all Foyers with a capacity greater than or equal to the specified value.
     * @param capaciteFoyer The minimum required capacity.
     * @return A list of Foyer entities.
     */
    List<Foyer> findByCapaciteFoyerGreaterThanEqual(Long capaciteFoyer);

    // --- Custom Finder Methods based on Relationships (e.g., Universite) ---

    // The Foyer entity is linked to Universite (1:1) and Bloc (1:*).

    /**
     * Finds a Foyer associated with a specific University ID.
     * Since the relationship is 1:1, this should return at most one Foyer.
     * (Assuming the Foyer entity has a field named 'universite' referencing the Universite entity).
     * @param idUniversite The ID of the associated university.
     * @return The Foyer entity, or null if not found.
     */
    Foyer findByUniversite_IdUniversite(Long idUniversite);

    /**
     * Finds all Foyers that contain at least one Bloc with a specific capacity.
     * (Assuming the Foyer entity has a collection of Bloc named 'blocs').
     * @param capaciteBloc The capacity to search for in the associated blocs.
     * @return A list of Foyer entities.
     */
    // List<Foyer> findByBlocs_CapaciteBloc(Long capaciteBloc);
}