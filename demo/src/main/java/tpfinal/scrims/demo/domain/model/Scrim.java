package tpfinal.scrims.demo.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tpfinal.scrims.demo.domain.model.enums.*;
import tpfinal.scrims.demo.domain.state.ScrimState;
import tpfinal.scrims.demo.domain.state.StateLobbyArmado;
import tpfinal.scrims.demo.domain.strategy.IMatchmakingStrategy;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.stream.Collectors;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Scrim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ScrimStatus status = ScrimStatus.BUSCANDO;
    @Enumerated(EnumType.STRING)
    private Juegos juego;
    @Enumerated(EnumType.STRING)
    private Formatos formato;
    @Enumerated(EnumType.STRING)
    private Rango rangoMin;
    @Enumerated(EnumType.STRING)
    private Rango rangoMax;
    @Transient
    private Queue<Postulacion> listaEspera = new LinkedList<>();
    private String region;
    private int cupos=10;
    private LocalDate fecha;
    private double latenciaMax;
    @ManyToOne
    @JoinColumn(name = "organizador_id", nullable = false)
    private Usuario organizador;
    @OneToMany
    private List<Equipo> equipos = new ArrayList<>();
    @ElementCollection
    private List<Integer> confirmados = new ArrayList<>();
    @Transient
    private IMatchmakingStrategy strategy;
    @OneToMany(mappedBy = "scrim", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Postulacion> postulaciones = new ArrayList<>();


    public boolean estaCompleto() { return confirmados.size() >= cupos; }
    public boolean todosConfirmados() { return confirmados.size() == cupos && cupos > 0; }
    public void confirmarJugador(int userId) {
        if (!confirmados.contains(userId)) confirmados.add(userId);
    }
    public void setFormato(Formatos formato) {
        this.formato = formato;
        this.cupos = formato.getCuposTotales();  // ¡Se autoconfigura!
    }

    public void agregarPostulacion(Postulacion postulacion) {
        this.postulaciones.add(postulacion);

        if (this.postulaciones.size() == this.cupos) {
            this.status = ScrimStatus.LOBBY_ARMADO; // transición automática
            System.out.println("Scrim completo. Estado → LOBBY ARMADO");
        }
    }

    public void confirmarJugador(Usuario u) {
    }
    public void rechazarPostulacion(Usuario u) {
    }

    public void iniciar() {
    }

    public void finalizar() {

    }

    public void cancelar() {

    }

    // ✅ Verifica si un usuario ya está postulado o en espera
    public boolean estaPostulado(int userId) {
        return postulaciones.stream().anyMatch(p -> p.getUsuario().getId() == userId)
                || listaEspera.stream().anyMatch(p -> p.getUsuario().getId() == userId);
    }

    // ✅ Verifica si el usuario cumple con el rango permitido
    public boolean rangoPermitido(Usuario usuario) {
        int nivelUser = usuario.getRango().getNivel();
        return nivelUser >= rangoMin.getNivel() && nivelUser <= rangoMax.getNivel();
    }

    // ✅ Obtiene solo las postulaciones que ocupan cupo real (aceptadas/pending)
    public List<Postulacion> getPostulacionesActivas() {
        return postulaciones.stream()
                .filter(p -> p.getEstado() == EstadoPostulacion.PENDIENTE
                        || p.getEstado() == EstadoPostulacion.ACEPTADA)
                .collect(Collectors.toList());
    }

    // ✅ Acepta todas las postulaciones activas cuando se completa el cupo
    public void aceptarTodasPostulaciones() {
        postulaciones.forEach(p -> {
            if (p.getEstado() == EstadoPostulacion.PENDIENTE) {
                p.setEstado(EstadoPostulacion.ACEPTADA);
            }
        });
    }
}