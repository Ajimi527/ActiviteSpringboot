package org.example.activitespringboot.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Chambre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idChambre;

    private Long numeroChambre;

    @Enumerated(EnumType.STRING)
    private TypeChambre typeC; // SIMPLE, DOUBLE, or TRIPLE

    @ManyToOne
    @JoinColumn(name = "bloc_id")
    private Bloc bloc; // Each Chambre belongs to one Bloc

    @OneToMany(mappedBy = "chambre", cascade = CascadeType.ALL)
    private List<Reservation> reservations; // A Chambre can have multiple Reservations
}
