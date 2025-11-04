package tpfinal.scrims.demo.view;

import lombok.Getter;
import lombok.Setter;
import tpfinal.scrims.demo.domain.model.enums.Formatos;
import tpfinal.scrims.demo.domain.model.enums.Juegos;
import tpfinal.scrims.demo.domain.model.enums.Rango;

@Getter@Setter
public class CrearScrimDTO {

    private Juegos juego;
    private Formatos formato;
    private Rango rangoMin;
    private Rango rangoMax;
    private int organizadorId;
}
