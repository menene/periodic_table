public class Elemento {
    private final int numero;      // Z
    private final String simbolo;  // "H", "He"
    private final String nombre;   // "Hidrógeno"
    private final int periodo;     // 1..7
    private final int grupo;       // 1..18

    public Elemento(int numero, String simbolo, String nombre, int periodo, int grupo) {
        this.numero = numero;
        this.simbolo = simbolo;
        this.nombre = nombre;
        this.periodo = periodo;
        this.grupo = grupo;
    }

    public int getNumero()   { return numero; }
    public String getSimbolo(){ return simbolo; }
    public String getNombre(){ return nombre; }
    public int getPeriodo()  { return periodo; }
    public int getGrupo()    { return grupo; }
}
