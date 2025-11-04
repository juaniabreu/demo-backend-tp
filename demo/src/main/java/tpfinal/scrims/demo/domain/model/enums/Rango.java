package tpfinal.scrims.demo.domain.model.enums;

public enum Rango {
    BRONCE(1),
    PLATA(2),
    ORO(3),
    PLATINO(4),
    DIAMANTE(5);

    private final int nivel;

    Rango(int nivel) {
        this.nivel = nivel;
    }

    public int getNivel() {
        return nivel;
    }
}
