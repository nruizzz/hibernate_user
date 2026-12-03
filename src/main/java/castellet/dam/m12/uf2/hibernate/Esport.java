package castellet.dam.m12.uf2.hibernate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "deportes")

public class Esport {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "cod")

    private int cod;

    @Column(name = "nom")
    private String nom;

   
    public Esport() {}

    public Esport(String nom) {
        this.nom = nom;
    }

    //Getters i Setters.
    public int getId() {
        return cod;
    }

    public void setId(int id) {
        this.cod = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
}