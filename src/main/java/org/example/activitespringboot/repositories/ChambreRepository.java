package org.example.activitespringboot.repositories; // FIXED: Changed 'repository' to 'repositories'

import org.example.activitespringboot.entity.Chambre;
import org.example.activitespringboot.entity.TypeChambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List; // FIXED: Added import for List

/**
 * Repository interface for the Chambre entity.
 */
@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {

    // --- Custom Finder Methods based on Chambre attributes ---

    /**
     * Finds a Chambre by its unique number.
     * @param numero The number of the room.
     * @return The Chambre entity, or null if not found.
     */
    Chambre findByNumeroChambre(Long numero);

    /**
     * Finds all Chambres that match a specific type (SIMPLE, DOUBLE, TRIPLE).
     * @param typeC The type of the room (Enum TypeChambre).
     * @return A list of Chambre entities matching the type.
     */
    List<Chambre> findByTypeC(TypeChambre typeC);

    // Example of a custom method returning a List, now with the correct import.
}