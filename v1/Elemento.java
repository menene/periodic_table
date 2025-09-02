// modelo

public class Elemento {
    private final int numero;      // Z (número atómico)
    private final String simbolo;  // "H", "He", ...
    private final String nombre;   // "Hidrógeno", ...
    private final int periodo;     // 1..7 (0 para series)
    private final int grupo;       // 1..18 (0 para series)
    private final Serie serie;

    public enum Serie { NORMAL, LANTANIDO, ACTINIDO, ETIQUETA }

    public Elemento(int numero, String simbolo, String nombre, int periodo, int grupo, Serie serie) {
        this.numero = numero;
        this.simbolo = simbolo;
        this.nombre = nombre;
        this.periodo = periodo;
        this.grupo = grupo;
        this.serie  = serie;
    }

    public int getNumero() { return numero; }
    public String getSimbolo() { return simbolo; }
    public String getNombre() { return nombre; }
    public int getPeriodo() { return periodo; }
    public int getGrupo() { return grupo; }
    public Serie getSerie() { return serie; }
}
