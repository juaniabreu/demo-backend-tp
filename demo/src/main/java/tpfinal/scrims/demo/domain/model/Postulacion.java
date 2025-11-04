package tpfinal.scrims.demo.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tpfinal.scrims.demo.domain.model.enums.EstadoPostulacion;
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter@Setter
public class Postulacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;
    @ManyToOne
    @JoinColumn(name = "scrim_id")
    private Scrim scrim;
    private String rolDeseado;
    @Enumerated(EnumType.STRING)
    private EstadoPostulacion estado;

    public Postulacion (Usuario usuario, Scrim scrim, String rol){
        this.usuario = usuario;
        this.scrim = scrim;
        this.rolDeseado = rol;
        this.estado = EstadoPostulacion.PENDIENTE;
    }




    public void aceptar() {
        this.estado = EstadoPostulacion.ACEPTADA;
    }

    public void rechazar() {
        this.estado = EstadoPostulacion.RECHAZADA;
    }

    public void cancelar() {
        this.estado = EstadoPostulacion.CANCELADA;
    }

}