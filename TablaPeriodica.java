import java.util.*;

public class TablaPeriodica {
    private static final int PERIODOS = 7;
    private static final int GRUPOS   = 18;

    private final Elemento[][] grid = new Elemento[PERIODOS + 1][GRUPOS + 1];
    
    private final Consola vista = new Consola();

    public TablaPeriodica() {
        this.cargarBasico();
    }

    public int periodos() { 
        return this.PERIODOS; 
    }

    public int grupos()   { 
        return this.GRUPOS; 
    }

    public Elemento get(int periodo, int grupo) {
        if (periodo < 1 || periodo > this.PERIODOS || grupo < 1 || grupo > this.GRUPOS) {
            return null;
        }

        return this.grid[periodo][grupo];
    }

    public void run() {
        this.vista.bienvenida();
        boolean run = true;

        while (run) {
            String in = this.vista.leerLinea("> ");

            if (in == null) {
                continue;
            }

            in = in.trim().toUpperCase();

            if (in.equalsIgnoreCase("SALIR")) {
                run = false;
                continue;
            } 
            
            if (in.equalsIgnoreCase("TABLA")) {
                this.vista.dibujarTabla(this);
                continue;
            }

            Elemento e = buscarPorSimboloEnGrid(in);
            if (e != null) {
                this.vista.dibujarElemento(e);
            } else {
                this.vista.mostrarMensaje("No encontré el elemento con símbolo \"" + in + "\".\n");
            }
        }
    }

    private Elemento buscarPorSimboloEnGrid(String simb) {
        for (int p = 1; p <= this.PERIODOS; p++) {
            for (int g = 1; g <= this.GRUPOS; g++) {
                Elemento e = this.grid[p][g];

                if (e != null && e.getSimbolo().toUpperCase().equals(simb)) {
                    return e;
                }
            }
        }

        return null;
    }

    private void put(Elemento e) {
        grid[e.getPeriodo()][e.getGrupo()] = e;
    }

    private void cargarBasico() {
        // Periodo 1
        put(new Elemento(1,  "H",  "Hidrógeno", 1, 1));
        put(new Elemento(2,  "He", "Helio",     1, 18));

        // Periodo 2
        put(new Elemento(3,  "Li", "Litio",     2, 1));
        put(new Elemento(4,  "Be", "Berilio",   2, 2));
        put(new Elemento(5,  "B",  "Boro",      2, 13));
        put(new Elemento(6,  "C",  "Carbono",   2, 14));
        put(new Elemento(7,  "N",  "Nitrógeno", 2, 15));
        put(new Elemento(8,  "O",  "Oxígeno",   2, 16));
        put(new Elemento(9,  "F",  "Flúor",     2, 17));
        put(new Elemento(10, "Ne", "Neón",      2, 18));

        // Periodo 3
        put(new Elemento(11, "Na", "Sodio",     3, 1));
        put(new Elemento(12, "Mg", "Magnesio",  3, 2));
        put(new Elemento(13, "Al", "Aluminio",  3, 13));
        put(new Elemento(14, "Si", "Silicio",   3, 14));
        put(new Elemento(15, "P",  "Fósforo",   3, 15));
        put(new Elemento(16, "S",  "Azufre",    3, 16));
        put(new Elemento(17, "Cl", "Cloro",     3, 17));
        put(new Elemento(18, "Ar", "Argón",     3, 18));

        // Periodo 4
        put(new Elemento(19, "K",  "Potasio",   4, 1));
        put(new Elemento(20, "Ca", "Calcio",    4, 2));
        put(new Elemento(21, "Sc", "Escandio",  4, 3));
        put(new Elemento(22, "Ti", "Titanio",   4, 4));
        put(new Elemento(23, "V",  "Vanadio",   4, 5));
        put(new Elemento(24, "Cr", "Cromo",     4, 6));
        put(new Elemento(25, "Mn", "Manganeso", 4, 7));
        put(new Elemento(26, "Fe", "Hierro",    4, 8));
        put(new Elemento(27, "Co", "Cobalto",   4, 9));
        put(new Elemento(28, "Ni", "Níquel",    4, 10));
        put(new Elemento(29, "Cu", "Cobre",     4, 11));
        put(new Elemento(30, "Zn", "Zinc",      4, 12));
        put(new Elemento(31, "Ga", "Galio",     4, 13));
        put(new Elemento(32, "Ge", "Germanio",  4, 14));
        put(new Elemento(33, "As", "Arsénico",  4, 15));
        put(new Elemento(34, "Se", "Selenio",   4, 16));
        put(new Elemento(35, "Br", "Bromo",     4, 17));
        put(new Elemento(36, "Kr", "Kriptón",   4, 18));

        // Periodo 5
        put(new Elemento(37, "Rb", "Rubidio",   5, 1));
        put(new Elemento(38, "Sr", "Estroncio", 5, 2));
        put(new Elemento(39, "Y",  "Itrio",     5, 3));
        put(new Elemento(40, "Zr", "Zirconio",  5, 4));
        put(new Elemento(41, "Nb", "Niobio",    5, 5));
        put(new Elemento(42, "Mo", "Molibdeno", 5, 6));
        put(new Elemento(43, "Tc", "Tecnecio",  5, 7));
        put(new Elemento(44, "Ru", "Rutenio",   5, 8));
        put(new Elemento(45, "Rh", "Rodio",     5, 9));
        put(new Elemento(46, "Pd", "Paladio",   5,10));
        put(new Elemento(47, "Ag", "Plata",     5,11));
        put(new Elemento(48, "Cd", "Cadmio",    5,12));
        put(new Elemento(49, "In", "Indio",     5,13));
        put(new Elemento(50, "Sn", "Estaño",    5,14));
        put(new Elemento(51, "Sb", "Antimonio", 5,15));
        put(new Elemento(52, "Te", "Telurio",   5,16));
        put(new Elemento(53, "I",  "Yodo",      5,17));
        put(new Elemento(54, "Xe", "Xenón",     5,18));

        // Periodo 6
        put(new Elemento(55, "Cs", "Cesio",     6, 1));
        put(new Elemento(56, "Ba", "Bario",     6, 2));
        put(new Elemento(57, "La", "Lantano",   6, 3));
        put(new Elemento(72, "Hf", "Hafnio",    6, 4));
        put(new Elemento(73, "Ta", "Tantalio",  6, 5));
        put(new Elemento(74, "W",  "Wolframio", 6, 6));
        put(new Elemento(75, "Re", "Renio",     6, 7));
        put(new Elemento(76, "Os", "Osmio",     6, 8));
        put(new Elemento(77, "Ir", "Iridio",    6, 9));
        put(new Elemento(78, "Pt", "Platino",   6,10));
        put(new Elemento(79, "Au", "Oro",       6,11));
        put(new Elemento(80, "Hg", "Mercurio",  6,12));
        put(new Elemento(81, "Tl", "Talio",     6,13));
        put(new Elemento(82, "Pb", "Plomo",     6,14));
        put(new Elemento(83, "Bi", "Bismuto",   6,15));
        put(new Elemento(84, "Po", "Polonio",   6,16));
        put(new Elemento(85, "At", "Astato",    6,17));
        put(new Elemento(86, "Rn", "Radón",     6,18));

        // Periodo 7
        put(new Elemento(87,  "Fr", "Francio",      7, 1));
        put(new Elemento(88,  "Ra", "Radio",        7, 2));
        put(new Elemento(89,  "Ac", "Actinio",      7, 3));
        put(new Elemento(104, "Rf", "Rutherfordio", 7, 4));
        put(new Elemento(105, "Db", "Dubnio",       7, 5));
        put(new Elemento(106, "Sg", "Seaborgio",    7, 6));
        put(new Elemento(107, "Bh", "Bohrio",       7, 7));
        put(new Elemento(108, "Hs", "Hassio",       7, 8));
        put(new Elemento(109, "Mt", "Meitnerio",    7, 9));
        put(new Elemento(110, "Ds", "Darmstadtio",  7,10));
        put(new Elemento(111, "Rg", "Roentgenio",   7,11));
        put(new Elemento(112, "Cn", "Copernicio",   7,12));
        put(new Elemento(113, "Nh", "Nihonio",      7,13));
        put(new Elemento(114, "Fl", "Flerovio",     7,14));
        put(new Elemento(115, "Mc", "Moscovio",     7,15));
        put(new Elemento(116, "Lv", "Livermorio",   7,16));
        put(new Elemento(117, "Ts", "Tenesino",     7,17));
        put(new Elemento(118, "Og", "Oganesón",     7,18));
    }
}
