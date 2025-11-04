package tpfinal.scrims.demo.domain.state;


import tpfinal.scrims.demo.domain.model.Scrim;
import tpfinal.scrims.demo.domain.model.Usuario;
import tpfinal.scrims.demo.domain.model.enums.ScrimStatus;

public class StateLobbyArmado implements ScrimState {


    @Override
    public void confirmar(ScrimContext ctx, int userId) {
        Scrim scrim = ctx.getScrim();
        scrim.confirmarJugador(userId);

        if (scrim.todosConfirmados()) {
            System.out.println("Todos confirmaron → Cambiando a CONFIRMADO");
            ctx.changeState(ScrimStatus.CONFIRMADO); // con esto basta
        }
    }

    @Override public void postular(ScrimContext ctx, Usuario user, String rol) {
        throw new IllegalStateException("Lobby completo, no se aceptan más postulaciones");
    }

    @Override public void iniciar(ScrimContext ctx) { throw new IllegalStateException("No se puede iniciar aún"); }

    @Override public void finalizar(ScrimContext ctx) { throw new IllegalStateException("No se puede finalizar"); }

    @Override public void cancelar(ScrimContext ctx) {
        ctx.changeState(ScrimStatus.CANCELADO);
    }
}
