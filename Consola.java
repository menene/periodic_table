import java.util.Scanner;

public class Consola {
    private final Scanner sc;

    public Consola() {
        this.sc = new Scanner(System.in);
    }

    public void bienvenida() {
        println("=== Tabla Periódica 🧪 ===");
        println("Comandos:");
        println("  TABLA            -> ver tabla simple");
        println("  SIMBOLO_ELEMENTO -> ver un elemento");
        println("  SALIR            -> terminar\n");
    }

    public void dibujarTabla(TablaPeriodica t) {
        final int cell = 3;

        // encabezado
        print("    ");
        for (int g = 1; g <= t.grupos(); g++) {
            print(pad(String.valueOf(g), cell) + " ");
        }
        println("");

        // borde superior
        print("   +");
        for (int g = 1; g <= t.grupos(); g++) {
            print("---+");
        }
        println("");

        // elementos
        for (int p = 1; p <= t.periodos(); p++) {
            print(p + "  |");
            for (int g = 1; g <= t.grupos(); g++) {
                Elemento e = t.get(p, g);
                String sym = e == null ? "" : e.getSimbolo();

                print(pad(sym, cell) + "|");
            }
            println("");
            print("   +");

            for (int g = 1; g <= t.grupos(); g++) {
                print("---+");
            }
            println("");
        }

        println("");
    }

    public void mostrarMensaje(String s) { 
        println(s); 
    }

    public void dibujarElemento(Elemento e) {
        String numero = String.valueOf(e.getNumero());
        String nombre = e.getNombre();
        int width = Math.max(12, Math.max(numero.length() + 4, nombre.length() + 2));

        linea('+', '-', '+', width);
        println("| " + numero + pad("", width - 2 - numero.length()) + "|");
        println("|" + pad("", width) + "|");
        int left = (width - nombre.length()) / 2;
        println("|" + pad("", left) + nombre + pad("", width - left - nombre.length()) + "|");
        linea('+', '-', '+', width);
        println("");
    }

    public String leerLinea(String prompt) {
        print(prompt);
        return sc.nextLine();
    }

    // helpers
    private String pad(String s, int w) {
        if (s == null) {
            s = "";
        }

        if (s.length() >= w) {
            return s.substring(0, Math.min(w, s.length()));
        }

        return s + " ".repeat(w - s.length());
    }

    private void linea(char l, char m, char r, int w) {
        print(l);

        for (int i = 0; i < w; i++) {
            print(m);
        }

        println(r);
    }

    private void print(String s) { 
        System.out.print(s); 
    }

    private void println(String s) { 
        System.out.println(s); 
    }
}
