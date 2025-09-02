import java.util.*;

public class TablaPeriodica {
    private static final int PERIODOS = 7;
    private static final int GRUPOS = 18;

    // Matriz principal (solo elementos "normales")
    private final Elemento[][] grid = new Elemento[PERIODOS + 1][GRUPOS + 1]; // 1-based
    

    public TablaPeriodica() {
        cargarBasico();
    }

    public Elemento get(int periodo, int grupo) {
        if (periodo < 1 || periodo > PERIODOS || grupo < 1 || grupo > GRUPOS) {
            return null;
        }

        return grid[periodo][grupo];
    }

    // public Elemento porNumero(int z)      { return porNumero.get(z); }
    // public Elemento porSimbolo(String s)  { return s == null ? null : porSimbolo.get(s.toUpperCase()); }
    public int getPeriodos() { 
        return PERIODOS; 
    }

    public int getGrupos() { 
        return GRUPOS; 
    }

    private void put(Elemento e) {
        if (e.getSerie() == Elemento.Serie.NORMAL || e.getSerie() == Elemento.Serie.ETIQUETA) {
            grid[e.getPeriodo()][e.getGrupo()] = e;
        }
        switch (e.getSerie()) {
            case LANTANIDO -> lantanidos.add(e);
            case ACTINIDO  -> actinidos.add(e);
            default -> {}
        }
        if (e.getNumero() > 0) porNumero.put(e.getNumero(), e);
        porSimbolo.put(e.getSimbolo().toUpperCase(), e);
    }

    // Carga “corta” hasta Kr (36) + etiquetas y series (símbolos)
    private void cargarBasico() {
        // Periodo 1
        put(new Elemento(1,  "H",  "Hidrógeno", 1, 1,  Elemento.Serie.NORMAL));
        put(new Elemento(2,  "He", "Helio",     1, 18, Elemento.Serie.NORMAL));

        // Periodo 2
        put(new Elemento(3,  "Li", "Litio",     2, 1,  Elemento.Serie.NORMAL));
        put(new Elemento(4,  "Be", "Berilio",   2, 2,  Elemento.Serie.NORMAL));
        put(new Elemento(5,  "B",  "Boro",      2, 13, Elemento.Serie.NORMAL));
        put(new Elemento(6,  "C",  "Carbono",   2, 14, Elemento.Serie.NORMAL));
        put(new Elemento(7,  "N",  "Nitrógeno", 2, 15, Elemento.Serie.NORMAL));
        put(new Elemento(8,  "O",  "Oxígeno",   2, 16, Elemento.Serie.NORMAL));
        put(new Elemento(9,  "F",  "Flúor",     2, 17, Elemento.Serie.NORMAL));
        put(new Elemento(10, "Ne", "Neón",      2, 18, Elemento.Serie.NORMAL));

        // Periodo 3
        put(new Elemento(11, "Na", "Sodio",     3, 1,  Elemento.Serie.NORMAL));
        put(new Elemento(12, "Mg", "Magnesio",  3, 2,  Elemento.Serie.NORMAL));
        put(new Elemento(13, "Al", "Aluminio",  3, 13, Elemento.Serie.NORMAL));
        put(new Elemento(14, "Si", "Silicio",   3, 14, Elemento.Serie.NORMAL));
        put(new Elemento(15, "P",  "Fósforo",   3, 15, Elemento.Serie.NORMAL));
        put(new Elemento(16, "S",  "Azufre",    3, 16, Elemento.Serie.NORMAL));
        put(new Elemento(17, "Cl", "Cloro",     3, 17, Elemento.Serie.NORMAL));
        put(new Elemento(18, "Ar", "Argón",     3, 18, Elemento.Serie.NORMAL));

        // Periodo 4 (con transición 3..12)
        put(new Elemento(19, "K",  "Potasio",   4, 1,  Elemento.Serie.NORMAL));
        put(new Elemento(20, "Ca", "Calcio",    4, 2,  Elemento.Serie.NORMAL));
        put(new Elemento(21, "Sc", "Escandio",  4, 3,  Elemento.Serie.NORMAL));
        put(new Elemento(22, "Ti", "Titanio",   4, 4,  Elemento.Serie.NORMAL));
        put(new Elemento(23, "V",  "Vanadio",   4, 5,  Elemento.Serie.NORMAL));
        put(new Elemento(24, "Cr", "Cromo",     4, 6,  Elemento.Serie.NORMAL));
        put(new Elemento(25, "Mn", "Manganeso", 4, 7,  Elemento.Serie.NORMAL));
        put(new Elemento(26, "Fe", "Hierro",    4, 8,  Elemento.Serie.NORMAL));
        put(new Elemento(27, "Co", "Cobalto",   4, 9,  Elemento.Serie.NORMAL));
        put(new Elemento(28, "Ni", "Níquel",    4, 10, Elemento.Serie.NORMAL));
        put(new Elemento(29, "Cu", "Cobre",     4, 11, Elemento.Serie.NORMAL));
        put(new Elemento(30, "Zn", "Zinc",      4, 12, Elemento.Serie.NORMAL));
        put(new Elemento(31, "Ga", "Galio",     4, 13, Elemento.Serie.NORMAL));
        put(new Elemento(32, "Ge", "Germanio",  4, 14, Elemento.Serie.NORMAL));
        put(new Elemento(33, "As", "Arsénico",  4, 15, Elemento.Serie.NORMAL));
        put(new Elemento(34, "Se", "Selenio",   4, 16, Elemento.Serie.NORMAL));
        put(new Elemento(35, "Br", "Bromo",     4, 17, Elemento.Serie.NORMAL));
        put(new Elemento(36, "Kr", "Kriptón",   4, 18, Elemento.Serie.NORMAL));
    }
}
