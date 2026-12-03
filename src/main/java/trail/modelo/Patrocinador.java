package trail.modelo;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "patrocinador")
public class Patrocinador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idpatrocinador")
    private Integer id;

    private String nombre;
    private String telefono;

    // Borrar un patrocinador borra sus patrocinios, pero no las carreras
    @OneToMany(mappedBy = "patrocinador", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Patrocinio> patrocinios = new ArrayList<>();

    public Patrocinador() { }

    public Patrocinador(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public Integer getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public List<Patrocinio> getPatrocinios() { return patrocinios; }
}
