package tpfinal.scrims.demo.domain.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tpfinal.scrims.demo.domain.model.enums.Rango;

import java.util.List;
import java.util.Map;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter@Setter
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String username;
    private String email;
    private String passwordHash;
    private String region;
    private String rol;
    @Enumerated(EnumType.STRING)
    private Rango rango;
    //private PreferenciasUsuario preferencias;
    //private EstadoVerificacion estadoEmail;

    public void registrar() {
        // TODO: registrar usuario en el sistema
    }

    public void editarPerfil(Usuario datos) {
        // TODO: actualizar datos del usuario
    }

    public void verificarEmail(String token) {
        // TODO: lógica para validar el token de confirmación
    }

    public void postularseScrim(Scrim scrim, String rol) {
        // TODO: asociar usuario a postulación de scrim
    }

    public void confirmarParticipacion(Scrim scrim, String rol) {
        // TODO: mover usuario a lista de confirmados
    }

    public void recibirNotification(Notificacion notification) {
        // TODO: consumir notificación según preferencias
    }

}
