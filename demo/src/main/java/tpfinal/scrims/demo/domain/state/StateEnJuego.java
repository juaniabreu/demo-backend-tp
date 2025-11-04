package tpfinal.scrims.demo.domain.state;

import tpfinal.scrims.demo.domain.model.Scrim;
import tpfinal.scrims.demo.domain.model.Usuario;
import tpfinal.scrims.demo.domain.model.enums.ScrimStatus;

public class StateEnJuego implements ScrimState {

    @Override
    public void postular(ScrimContext ctx, Usuario user, String rol) {
        throw new IllegalStateException("No se puede postular un jugador en un scrim que está en juego");
    }

    @Override
    public void confirmar(ScrimContext ctx, int userId) {
        System.out.println("Confirmar no tiene efecto en esta fase del scrim");
    }

    @Override
    public void iniciar(ScrimContext ctx) {
        System.out.println(" El scrim ya está en juego");
    }

    @Override
    public void finalizar(ScrimContext ctx) {
        System.out.println("Scrim finalizado. Pasando a estado FINALIZADO");
        ctx.changeState(ScrimStatus.FINALIZADO);
    }

    @Override
    public void cancelar(ScrimContext ctx) {
        System.out.println("Scrim cancelado por organizador durante el juego");
        ctx.changeState(ScrimStatus.CANCELADO);
    }
}

