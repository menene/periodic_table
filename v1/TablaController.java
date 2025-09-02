public class TablaController {
    private final TablaPeriodica tabla = new TablaPeriodica();
    private final Consola vista = new Consola();

    public void run() {
        vista.mostrarBienvenida();

        while (true) {
            String in = vista.leerLinea("> ");
            if (in == null) continue;
            in = in.trim();

            if (in.equalsIgnoreCase("SALIR")) {
                break;
            } else if (in.equalsIgnoreCase("TABLA")) {
                vista.dibujarTablaSimple(tabla);
            } else if (in.toUpperCase().startsWith("E ")) {
                String arg = in.substring(2).trim();
                Elemento e = parseElemento(arg);
                vista.dibujarElemento(e);
            } else {
                // intento directo: símbolo o número
                Elemento e = parseElemento(in);
                if (e != null) {
                    vista.dibujarElemento(e);
                } else {
                    System.out.println("Comando inválido. Usa: TABLA | E <simbolo|Z> | SALIR");
                }
            }
        }
    }

    private Elemento parseElemento(String token) {
        if (token == null || token.isEmpty()) return null;
        try {
            int z = Integer.parseInt(token);
            return tabla.porNumero(z);
        } catch (NumberFormatException ignore) {
            return tabla.porSimbolo(token);
        }
    }
}
