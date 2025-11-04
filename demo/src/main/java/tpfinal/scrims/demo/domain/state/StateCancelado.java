package tpfinal.scrims.demo.domain.state;

import tpfinal.scrims.demo.domain.model.Scrim;
import tpfinal.scrims.demo.domain.model.Usuario;

public class StateCancelado implements ScrimState {

    @Override
    public void postular(ScrimContext ctx, Usuario user, String rol) {
        throw new IllegalStateException("El scrim está cancelado. No se aceptan postulaciones.");
    }

    @Override
    public void confirmar(ScrimContext ctx, int userId) {
        throw new IllegalStateException("El scrim está cancelado. No se puede confirmar participación.");
    }

    @Override
    public void iniciar(ScrimContext ctx) {
        throw new IllegalStateException("El scrim está cancelado. No se puede iniciar.");
    }

    @Override
    public void finalizar(ScrimContext ctx) {
        throw new IllegalStateException("El scrim está cancelado. No se puede finalizar.");
    }

    @Override
    public void cancelar(ScrimContext ctx) {
        System.out.println("⚠️ El scrim ya estaba cancelado. No se realizaron cambios.");
    }
}
