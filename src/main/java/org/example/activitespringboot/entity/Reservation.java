package org.example.activitespringboot.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Reservation {

    @Id
    private String idReservation; // Unique reservation ID, can be custom-generated

    @Temporal(TemporalType.DATE)
    private Date anneeUniversitaire; // Academic year (e.g., 2025-09-01)

    private boolean estValide; // Indicates if the reservation is active/approved

    // Many Reservations can belong to one Chambre
    @ManyToOne
    @JoinColumn(name = "chambre_id")
    private Chambre chambre;

    // Many Reservations can belong to one Etudiant
    @ManyToOne
    @JoinColumn(name = "etudiant_id")
    private Etudiant etudiant;
}

