package tpfinal.scrims.demo.Scrims;

import org.junit.jupiter.api.Test;
import tpfinal.scrims.demo.domain.model.Scrim;
import tpfinal.scrims.demo.domain.model.enums.ScrimStatus;
import tpfinal.scrims.demo.domain.state.ScrimContext;
import tpfinal.scrims.demo.domain.state.StateBuscandoJugadores;
import tpfinal.scrims.demo.domain.state.StateLobbyArmado;

import static org.junit.jupiter.api.Assertions.*;

public class ScrimStateTest {

    @Test
    void estadoInicialEsBuscando() {
        Scrim scrim = new Scrim();
        ScrimContext ctx = new ScrimContext(scrim);

        assertEquals(ScrimStatus.BUSCANDO, scrim.getStatus());
        assertTrue(ctx.getState() instanceof StateBuscandoJugadores);
    }

    @Test
    void pasaDeBuscandoALobbyArmado() {
        Scrim scrim = new Scrim();
        scrim.setCupos(2);
        ScrimContext ctx = new ScrimContext(scrim);

        ctx.postular(1, "rol");
        ctx.postular(2, "rol");

        assertEquals(ScrimStatus.LOBBY_ARMADO, scrim.getStatus());
        assertTrue(ctx.getState() instanceof StateLobbyArmado);
    }

    @Test
    void pasaDeLobbyAConfirmado() {
        Scrim scrim = new Scrim();
        scrim.setCupos(2);
        scrim.getConfirmados().add(1); // ya postulados
        scrim.setStatus(ScrimStatus.LOBBY_ARMADO);

        ScrimContext ctx = new ScrimContext(scrim);
        ctx.confirmar(2);

        assertEquals(ScrimStatus.CONFIRMADO, scrim.getStatus());
    }

    @Test
    void iniciarSoloEnConfirmado() {
        Scrim scrim = new Scrim();
        scrim.setStatus(ScrimStatus.CONFIRMADO);
        ScrimContext ctx = new ScrimContext(scrim);

        ctx.iniciar();

        assertEquals(ScrimStatus.EN_JUEGO, scrim.getStatus());
    }

    @Test
    void iniciarEnBuscandoDaError() {
        Scrim scrim = new Scrim();
        ScrimContext ctx = new ScrimContext(scrim);

        assertThrows(IllegalStateException.class, ctx::iniciar);
    }

    @Test
    void cancelarDesdeCualquierEstado() {
        Scrim scrim = new Scrim();
        scrim.setStatus(ScrimStatus.CONFIRMADO);
        ScrimContext ctx = new ScrimContext(scrim);

        ctx.cancelar();

        assertEquals(ScrimStatus.CANCELADO, scrim.getStatus());
    }
}
