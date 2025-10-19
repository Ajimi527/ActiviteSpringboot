package org.example.activitespringboot.repositories;

import org.example.activitespringboot.entity.Bloc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for the Bloc entity, providing standard CRUD operations
 * and custom finder methods using Spring Data JPA conventions.
 */
@Repository
public interface BlocRepository extends JpaRepository<Bloc, Long> {

    // Spring Data JPA automatically implements methods defined here.
    // The Long type corresponds to the data type of the Bloc's primary key (idBloc).

    /**
     * Finds a Bloc by its unique name (nomBloc).
     * @param nomBloc The name of the bloc.
     * @return The Bloc entity found, or null if no bloc with that name exists.
     */
    Bloc findByNomBloc(String nomBloc);

    /**
     * Finds all Blocs whose capacity is greater than or equal to the specified value.
     * @param capaciteBloc The minimum required capacity.
     * @return A list of Bloc entities matching the criteria.
     */
    // List<Bloc> findByCapaciteBlocGreaterThanEqual(Long capaciteBloc);
    // Uncomment and ensure the return type is 'List<Bloc>' if needed
}
