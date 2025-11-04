package tpfinal.scrims.demo.domain.state;

import tpfinal.scrims.demo.domain.model.Scrim;
import tpfinal.scrims.demo.domain.model.Usuario;
import tpfinal.scrims.demo.domain.model.enums.ScrimStatus;

public class StateConfirmado implements ScrimState {

        @Override
        public void postular(ScrimContext ctx, Usuario user, String rol) {
            throw new IllegalStateException("Cupo cerrado");
        }

        @Override
        public void confirmar(ScrimContext ctx, int userId) {
            // Nada: todos ya confirmaron si entramos aquí
        }

        @Override
        public void iniciar(ScrimContext ctx) {
            ctx.changeState(ScrimStatus.EN_JUEGO);
        }

        @Override
        public void finalizar(ScrimContext ctx) {
            throw new IllegalStateException("Debe iniciar antes");
        }

        @Override
        public void cancelar(ScrimContext ctx) {
            ctx.changeState(ScrimStatus.CANCELADO);
        }
}