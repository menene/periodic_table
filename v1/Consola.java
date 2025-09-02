import java.util.Locale;

public class Consola {
    // Solo I/O
    public void mostrarBienvenida() {
        println("=== Tabla Periódica (ASCII) ===");
        println("Comandos:");
        println("  TABLA          -> ver tabla simple");
        println("  E <simbolo|Z>  -> ver un elemento (cuadro)");
        println("  SALIR          -> terminar\n");
    }

    public void dibujarTablaSimple(TablaPeriodica t) {
        // Encabezado de grupos (1..18)
        final int cell = 3; // ancho símbolo
        print("    ");
        for (int g = 1; g <= t.grupos(); g++) print(pad(String.valueOf(g), cell) + " ");
        println("");

        // Separador superior
        print("   +");
        for (int g = 1; g <= t.grupos(); g++) print("---+");
        println("");

        for (int p = 1; p <= t.periodos(); p++) {
            print(p + "  |");
            for (int g = 1; g <= t.grupos(); g++) {
                Elemento e = t.get(p, g);
                String sym = e == null ? "" : e.getSimbolo();
                print(pad(sym, cell) + "|");
            }
            println("");
            print("   +");
            for (int g = 1; g <= t.grupos(); g++) print("---+");
            println("");
        }

        // Series
        println("");
        println("Lantánidos:");
        dibujarSerie(t.getLantanidos(), 15, cell);
        println("Actínidos:");
        dibujarSerie(t.getActinidos(), 15, cell);
        println("");
    }

    private void dibujarSerie(java.util.List<Elemento> serie, int columnas, int cell) {
        if (serie.isEmpty()) { println("(vacío)"); return; }
        // Borde superior
        print("   +");
        for (int i = 0; i < columnas; i++) print("---+");
        println("");
        // Fila única
        print("   |");
        for (int i = 0; i < columnas; i++) {
            String sym = i < serie.size() ? serie.get(i).getSimbolo() : "";
            print(pad(sym, cell) + "|");
        }
        println("");
        // Borde inferior
        print("   +");
        for (int i = 0; i < columnas; i++) print("---+");
        println("");
    }

    public void dibujarElemento(Elemento e) {
        if (e == null) { println("Elemento no encontrado.\n"); return; }

        // Cuadro sin “letras extra”: solo número y nombre
        String nombre = e.getNombre();
        String numero = (e.getNumero() > 0) ? String.valueOf(e.getNumero()) : "?";

        int width = Math.max(12, Math.max(nombre.length() + 2, numero.length() + 4));
        linea('+', '-', '+', width);
        // Número atómico alineado a la izquierda
        println("| " + numero + pad("", width - numero.length() - 2) + "|");
        // Línea en blanco
        println("|" + pad("", width) + "|");
        // Nombre centrado
        int spaces = (width - nombre.length()) / 2;
        println("|" + pad("", spaces) + nombre + pad("", width - spaces - nombre.length()) + "|");
        linea('+', '-', '+', width);
        println("");
    }

    // Entrada
    public String leerLinea(String prompt) {
        System.out.print(prompt);
        try {
            byte[] buf = new byte[1024];
            int n = System.in.read(buf);
            if (n <= 0) return null;
            return new String(buf, 0, n).trim();
        } catch (Exception e) {
            return null;
        }
    }

    // Helpers
    private String pad(String s, int w) {
        if (s == null) s = "";
        if (s.length() >= w) return s.substring(0, Math.min(w, s.length()));
        return s + " ".repeat(w - s.length());
    }
    private void linea(char l, char m, char r, int w) {
        System.out.print(l);
        for (int i = 0; i < w; i++) System.out.print(m);
        System.out.println(r);
    }
    private void print(String s) { System.out.print(s); }
    private void println(String s) { System.out.println(s); }
}
