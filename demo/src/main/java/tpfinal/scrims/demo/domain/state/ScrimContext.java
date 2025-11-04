package tpfinal.scrims.demo.domain.state;

import tpfinal.scrims.demo.domain.model.Scrim;
import tpfinal.scrims.demo.domain.model.Usuario;
import tpfinal.scrims.demo.domain.model.enums.ScrimStatus;

public class ScrimContext {
    private final Scrim scrim;
    private ScrimState state;

    public ScrimContext(Scrim scrim) {
        this.scrim = scrim;
        this.state = StateFactory.from(scrim.getStatus());
    }

    public Scrim getScrim() { return scrim; }
    public ScrimState getState() { return state; }

    public void changeState(ScrimStatus next) {
        scrim.setStatus(next);
        this.state = StateFactory.from(next);
    }

    // Delegaciones
    public void postular(Usuario user, String rol) { state.postular(this, user, rol); }
    public void confirmar(int userId) { state.confirmar(this, userId); }
    public void iniciar() { state.iniciar(this); }
    public void finalizar() { state.finalizar(this); }
    public void cancelar() { state.cancelar(this); }
}
