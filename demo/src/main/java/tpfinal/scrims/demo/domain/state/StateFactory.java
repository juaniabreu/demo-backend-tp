package tpfinal.scrims.demo.domain.state;

import tpfinal.scrims.demo.domain.model.enums.ScrimStatus;

// StateFactory.java
public final class StateFactory {
    private StateFactory() {}
    public static ScrimState from(ScrimStatus s) {
        return switch (s) {
            case BUSCANDO -> new StateBuscandoJugadores();
            case LOBBY_ARMADO -> new StateLobbyArmado();
            case CONFIRMADO -> new StateConfirmado();
            case EN_JUEGO -> new StateEnJuego();
            case FINALIZADO -> new StateFinalizado();
            case CANCELADO -> new StateCancelado();
        };
    }
}

