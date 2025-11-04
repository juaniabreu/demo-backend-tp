package tpfinal.scrims.demo.domain.model.enums;

public enum Formatos {
    UNO_VS_UNO(1),
    TRES_VS_TRES(3),
    CINCO_VS_CINCO(5);

    private final int jugadoresPorEquipo;

    Formatos(int jugadoresPorEquipo) {
        this.jugadoresPorEquipo = jugadoresPorEquipo;
    }

    public int getJugadoresPorEquipo() {
        return jugadoresPorEquipo;
    }

    public int getCuposTotales() {
        return jugadoresPorEquipo * 2; // ejemplo estándar PvP 2 equipos
    }
}
