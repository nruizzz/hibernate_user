package castellet.dam.m12.uf2.hibernate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table(name = "deportistas") 
public class Atleta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod")
    private int cod;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @ManyToOne
    @JoinColumn(name = "cod_deporte") 
    private Esport deporte;

   
    public Atleta() {}

    public Atleta(int cod, String nombre, Esport deporte) {
        this.cod = cod;
        this.nombre = nombre;
        this.deporte = deporte;
    }

   
    public Atleta(String nombre, Esport deporte) {
        this.nombre = nombre;
        this.deporte = deporte;
    }

    public int getCod() {
        return cod;
    }

    public void setCod(int cod) {
        this.cod = cod;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Esport getDeporte() {
        return deporte;
    }

    public void setDeporte(Esport deporte) {
        this.deporte = deporte;
    }
}
