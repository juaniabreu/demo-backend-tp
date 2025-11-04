package tpfinal.scrims.demo.domain.state;

import tpfinal.scrims.demo.domain.model.Scrim;
import tpfinal.scrims.demo.domain.model.Usuario;

public class StateFinalizado implements ScrimState {

    @Override
    public void postular(ScrimContext ctx, Usuario user, String rol) {
        throw new IllegalStateException("El scrim ya finalizó. No se aceptan nuevas postulaciones");
    }

    @Override
    public void confirmar(ScrimContext ctx, int userId) {
        System.out.println("Confirmar no tiene efecto: el scrim ya finalizó");
    }

    @Override
    public void iniciar(ScrimContext ctx) {
        throw new IllegalStateException("No puede iniciar un scrim finalizado");
    }

    @Override
    public void finalizar(ScrimContext ctx) {
        System.out.println("Scrim ya estaba finalizado. No se hicieron cambios");
    }

    @Override
    public void cancelar(ScrimContext ctx) {
        System.out.println("No se puede cancelar un scrim finalizado");
    }
}

