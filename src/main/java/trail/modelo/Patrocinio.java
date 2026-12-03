package trail.modelo;

import jakarta.persistence.*;

// Entidad intermedia entre Carrera y Patrocinador, con datos propios
@Entity
@Table(name = "patrocinio")
public class Patrocinio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idpatrocinio")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idcarrera")
    private Carrera carrera;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idpatrocinador")
    private Patrocinador patrocinador;

    private int importe;     // euros, sin decimales
    private String tipo;     // principal, colaborador...

    public Patrocinio() { }

    public Patrocinio(Carrera carrera, Patrocinador patrocinador, int importe, String tipo) {
        this.carrera = carrera;
        this.patrocinador = patrocinador;
        this.importe = importe;
        this.tipo = tipo;
    }

    public Integer getId() { return id; }
    public Carrera getCarrera() { return carrera; }
    public Patrocinador getPatrocinador() { return patrocinador; }
    public int getImporte() { return importe; }
    public void setImporte(int importe) { this.importe = importe; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}
