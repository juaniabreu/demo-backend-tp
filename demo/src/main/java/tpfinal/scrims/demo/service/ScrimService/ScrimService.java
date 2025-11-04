package tpfinal.scrims.demo.service.ScrimService;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tpfinal.scrims.demo.domain.model.Postulacion;
import tpfinal.scrims.demo.domain.model.Scrim;
import tpfinal.scrims.demo.domain.model.Usuario;
import tpfinal.scrims.demo.domain.model.enums.EstadoPostulacion;
import tpfinal.scrims.demo.domain.model.enums.ScrimStatus;
import tpfinal.scrims.demo.domain.state.ScrimContext;
import tpfinal.scrims.demo.repository.IPostulacionRepository;
import tpfinal.scrims.demo.repository.IScrimRepository;
import tpfinal.scrims.demo.repository.IUsuarioRepository;
import tpfinal.scrims.demo.view.CrearScrimDTO;

import java.util.Optional;

@Service
public class ScrimService {
    @Autowired
    private IScrimRepository scrimRepo;
    @Autowired
    private  IUsuarioRepository userRepo;
    @Autowired
    IPostulacionRepository postulacionRepo;


    public Scrim crearScrim(CrearScrimDTO dto) {
        Scrim scrim = new Scrim();
        scrim.setJuego(dto.getJuego());
        scrim.setFormato(dto.getFormato());
        scrim.setRangoMin(dto.getRangoMin());
        scrim.setRangoMax(dto.getRangoMax());

        Usuario organizador = userRepo.findById(dto.getOrganizadorId())
                .orElseThrow(() -> new RuntimeException("Organizador no encontrado"));
        scrim.setOrganizador(organizador);

        return scrimRepo.save(scrim);
    }


    public void postular(int scrimId, int userId, String rol) {
        Scrim scrim = scrimRepo.findById(scrimId)
                .orElseThrow(() -> new RuntimeException("Scrim no encontrado"));

        Usuario usuario = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        ScrimContext ctx = new ScrimContext(scrim);
        ctx.postular(usuario, rol);  // ✅ pasás objeto Usuario, no userId

        scrimRepo.save(scrim); // ✅ persiste el nuevo estado del Scrim
    }

    @Transactional
    public void confirmar(int scrimId, int userId) {
        Scrim scrim = scrimRepo.findById(scrimId).orElseThrow();
        ScrimContext ctx = new ScrimContext(scrim);
        ctx.confirmar(userId);
        scrimRepo.save(scrim);
    }

    @Transactional
    public void iniciar(int scrimId) {
        Scrim scrim = scrimRepo.findById(scrimId).orElseThrow();
        ScrimContext ctx = new ScrimContext(scrim);
        ctx.iniciar();
        scrimRepo.save(scrim);
    }

    @Transactional
    public void finalizar(int scrimId) {
        Scrim scrim = scrimRepo.findById(scrimId).orElseThrow();
        ScrimContext ctx = new ScrimContext(scrim);
        ctx.finalizar();
        scrimRepo.save(scrim);
    }

    public void cancelarPostulacion(int scrimId, int userId) {
        Scrim scrim = scrimRepo.findById(scrimId)
                .orElseThrow(() -> new RuntimeException("Scrim no encontrado"));

        // Cancelar en postulaciones activas
        Optional<Postulacion> op = scrim.getPostulaciones().stream()
                .filter(p -> p.getUsuario().getId() == userId)
                .findFirst();

        if (op.isPresent()) {
            Postulacion p = op.get();
            p.setEstado(EstadoPostulacion.CANCELADA);
            scrim.getPostulaciones().remove(p);

            // Si hay suplentes → entra el primero
            if (!scrim.getListaEspera().isEmpty()) {
                Postulacion suplente = scrim.getListaEspera().poll();
                suplente.setEstado(EstadoPostulacion.ACEPTADA);
                scrim.getPostulaciones().add(suplente);
                System.out.println("Reemplazo automático con suplente");
            }

            scrimRepo.save(scrim);
            return;
        }

        throw new RuntimeException("El usuario no tiene postulación activa en este scrim");
    }

}
