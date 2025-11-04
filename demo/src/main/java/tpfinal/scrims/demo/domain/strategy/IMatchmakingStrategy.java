package tpfinal.scrims.demo.domain.strategy;

import tpfinal.scrims.demo.domain.model.Scrim;
import tpfinal.scrims.demo.domain.model.Usuario;

import java.util.List;

public interface IMatchmakingStrategy {
    void seleccionar(List<Usuario> seleccionados, Scrim scrim);
}
