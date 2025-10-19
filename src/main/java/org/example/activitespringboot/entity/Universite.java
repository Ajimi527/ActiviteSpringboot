package org.example.activitespringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToOne; // Changed from OneToMany
import jakarta.persistence.CascadeType; // Optional, but recommended for 1:1

@Entity
public class Universite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUniversite;

    private String nomUniversite;

    private String adresse;

    // --- Relationship Fix: Universite (1) to Foyer (1) ---
    // The diagram shows a strict 1:1 association.
    // 'mappedBy' indicates that the Foyer entity owns the foreign key (Foyer.universite).
    // Use a single Foyer object, not a Set.
    @OneToOne(mappedBy = "universite", cascade = CascadeType.ALL)
    private Foyer foyer; // Changed from 'Set<Foyer> foyers'

    // --- Constructors ---

    public Universite() {
    }

    public Universite(String nomUniversite, String adresse) {
        this.nomUniversite = nomUniversite;
        this.adresse = adresse;
    }

    // --- Getters and Setters ---

    public Long getIdUniversite() {
        return idUniversite;
    }

    public void setIdUniversite(Long idUniversite) {
        this.idUniversite = idUniversite;
    }

    public String getNomUniversite() {
        return nomUniversite;
    }

    public void setNomUniversite(String nomUniversite) {
        this.nomUniversite = nomUniversite;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    // Getter and Setter for the 'foyer' relationship (updated)
    public Foyer getFoyer() { // Changed method name
        return foyer;
    }

    public void setFoyer(Foyer foyer) { // Changed method name and parameter type
        this.foyer = foyer;
    }

    // --- Optional: toString() for logging/debugging ---

    @Override
    public String toString() {
        return "Universite{" +
                "idUniversite=" + idUniversite +
                ", nomUniversite='" + nomUniversite + '\'' +
                ", adresse='" + adresse + '\'' +
                '}';
    }
}