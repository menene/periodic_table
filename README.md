# Tabla Periódica (Java, MVC)

Console-based periodic table for teaching **multidimensional arrays** with a clean **MVC** separation. The app renders a simple ASCII table (periods 1–7, groups 1–18) and a "single element" view (square with atomic number and name).

> Commands and UI are in Spanish to match the course exercises.

---

## What this project demonstrates

* 2D array modeling of a grid (`Elemento[][]` positions via `periodo` and `grupo`).
* **MVC** with a minimal controller loop:

  * **Modelo:** `Elemento` (atom data), `TablaPeriodica` (grid + data loading).
  * **Vista:** `Consola` (only class that performs I/O).
  * **Controlador:** command loop inside `TablaPeriodica.run()` (no I/O outside the view).
* Robust string formatting for console rendering using two helpers: `pad` and `linea`.
* Case-insensitive symbol lookup performed by **scanning the grid** (no maps), as requested.

---

## Project structure

```
.
├── Elemento.java        # Model: atomic number, symbol, name, period, group
├── TablaPeriodica.java  # Model + tiny controller: grid, loader, run() loop
├── Consola.java         # View: the only class that prints/reads from console
└── Main.java            # Entry point: new TablaPeriodica().run()
```

---

## How it works

### Commands (Spanish)

* `TABLA` → prints the ASCII periodic table.
* `<símbolo>` → prints a single-element view. Examples: `mn`, `O`, `he`. Case-insensitive.
* `SALIR` → exits.

### Rendering helpers (used by `Consola`)

```java
private String pad(String s, int w) {
    if (s == null) s = "";
    if (s.length() >= w) return s.substring(0, Math.min(w, s.length()));
    return s + " ".repeat(w - s.length());
}

private void linea(char l, char m, char r, int w) {
    print(l);
    for (int i = 0; i < w; i++) print(m);
    println(r);
}
```

* `pad` ensures a cell is **exactly** width `w` by truncating or right-padding with spaces.
* `linea` draws horizontal borders like `+-----+` using a left border `l`, fill `m`, right border `r`, and inner width `w`.

### Data

* Elements are positioned by their **period** (row 1..7) and **group** (column 1..18).
* Only **normal elements** are rendered in the grid. No special LAN/ACT rows.
* The initial dataset includes at least 1–36 (H..Kr). You can paste the provided blocks for **periods 5, 6, 7** to complete up to 118.

---

## Example output

**Table (excerpt):**

```
    1   2   3   4   5   6   7   8   9  10  11  12  13  14  15  16  17  18
   +---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+
1  | H |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   | He|
   +---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+
2  | Li| Be|   |   |   |   |   |   |   |   |   |   | B | C | N | O | F | Ne|
   +---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+
3  | Na| Mg|   |   |   |   |   |   |   |   |   |   | Al| Si| P | S | Cl| Ar|
   +---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+
4  | K | Ca| Sc| Ti| V | Cr| Mn| Fe| Co| Ni| Cu| Zn| Ga| Ge| As| Se| Br| Kr|
   +---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+
```

**Single-element view:**

```
+------------+
| 8          |
|            |
|   Oxígeno  |
+------------+
```

---

## Class responsibilities

### Elemento

* Immutable data holder for: atomic number (`numero`), `simbolo`, `nombre`, `periodo`, `grupo`.

### TablaPeriodica

* Holds the `Elemento[][]` grid (1-based indices for readability).
* Loads element data in `cargarBasico()` and can be extended with more `put(...)` entries.
* Exposes getters: `get(periodo, grupo)`, `periodos()`, `grupos()`.
* Implements the **controller loop** in `run()`:

  * Reads a command from `Consola`.
  * On `TABLA`, asks `Consola` to draw the table.
  * Otherwise treats input as a **symbol**, scans the grid, and either draws the element or shows a message.

### Consola

* The only class that reads input and writes output.
* Renders the ASCII table and the single-element box.
* Uses `pad` and `linea` to keep the layout aligned and consistent.

---

## Build & Run

Requirements: JDK 11+ (for `String.repeat`).

```bash
javac *.java
java Main
```

`Main.java` is intentionally minimal:

```java
public class Main {
    public static void main(String[] args) {
        TablaPeriodica t = new TablaPeriodica();
        t.run();
    }
}
```

---

## Extending the dataset

* Add more elements by inserting additional `put(new Elemento(Z, "Sym", "Nombre", periodo, grupo));` entries in `cargarBasico()`.
* We’ve provided ready-to-paste blocks for **periods 5, 6, and 7** in the chat history.

---

## License

Add your preferred license (e.g., MIT).
