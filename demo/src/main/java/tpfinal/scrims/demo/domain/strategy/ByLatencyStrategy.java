package tpfinal.scrims.demo.domain.strategy;

import tpfinal.scrims.demo.domain.model.Scrim;
import tpfinal.scrims.demo.domain.model.Usuario;

import java.util.List;

public class ByLatencyStrategy implements IMatchmakingStrategy{
    @Override
    public void seleccionar(List<Usuario> seleccionados, Scrim scrim) {

    }
}
