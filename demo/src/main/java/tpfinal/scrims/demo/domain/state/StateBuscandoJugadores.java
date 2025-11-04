package tpfinal.scrims.demo.domain.state;

import tpfinal.scrims.demo.domain.model.Postulacion;
import tpfinal.scrims.demo.domain.model.Scrim;
import tpfinal.scrims.demo.domain.model.Usuario;
import tpfinal.scrims.demo.domain.model.enums.EstadoPostulacion;
import tpfinal.scrims.demo.domain.model.enums.ScrimStatus;

// BuscandoState.java
public class StateBuscandoJugadores implements ScrimState {

    @Override
    public void postular(ScrimContext ctx, Usuario usuario, String rol) {
        Scrim scrim = ctx.getScrim();

        // Verificar duplicados
        if (scrim.estaPostulado(usuario.getId())) {
            throw new IllegalStateException("El usuario ya está postulado");
        }

        // Validar rango
        if (!scrim.rangoPermitido(usuario)) {
            throw new IllegalArgumentException("No cumple el rango permitido");
        }

        Postulacion postulacion = new Postulacion(usuario, scrim, rol);

        // Contar cupos activos
        long ocupados = scrim.getPostulacionesActivas().size();

        if (ocupados >= scrim.getCupos()) {
            // Lista de espera
            postulacion.setEstado(EstadoPostulacion.EN_ESPERA);
            scrim.getListaEspera().add(postulacion);
            System.out.println("Enviado a lista de espera");
        } else {
            // Al lobby principal
            postulacion.setEstado(EstadoPostulacion.PENDIENTE);
            scrim.getPostulaciones().add(postulacion);
            ocupados++;

            if (ocupados == scrim.getCupos()) {
                scrim.setStatus(ScrimStatus.LOBBY_ARMADO);
                scrim.aceptarTodasPostulaciones();
                System.out.println("CUPOS COMPLETOS → LOBBY ARMADO");
            }
        }
    }

    @Override
    public void confirmar(ScrimContext ctx, int userId) {
        throw new IllegalStateException("No se puede confirmar en estado BUSCANDO");
    }

    @Override public void iniciar(ScrimContext ctx) { throw new IllegalStateException("Aún no se puede iniciar"); }

    @Override public void finalizar(ScrimContext ctx) { throw new IllegalStateException("No ha iniciado"); }

    @Override public void cancelar(ScrimContext ctx) { ctx.changeState(ScrimStatus.CANCELADO); }
}
