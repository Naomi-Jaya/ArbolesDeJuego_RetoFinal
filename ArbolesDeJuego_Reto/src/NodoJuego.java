import java.util.ArrayList;
import java.util.List;

// Un NODO del árbol de juego = cómo está la partida en un momento
public class NodoJuego {
    private int palillos;              // cuántos palillos quedan en la mesa
    private boolean turnoComputadora;  // true = juega la computadora (MAX), false = juega el humano (MIN)
    private int jugada;                // cuántos palillos se quitaron para llegar a este nodo (0 en la raíz)
    private int valor;                 // el puntaje que le da Minimax: +1 gana la computadora, -1 gana el humano
    private List<NodoJuego> hijos;     // las jugadas posibles desde aquí (máximo 3)

    public NodoJuego(int palillos, boolean turnoComputadora, int jugada) {
        this.palillos = palillos;
        this.turnoComputadora = turnoComputadora;
        this.jugada = jugada;
        this.valor = 0;
        this.hijos = new ArrayList<NodoJuego>();
    }

    // Es HOJA cuando ya no quedan palillos: la partida terminó
    public boolean esHoja() {
        return palillos == 0;
    }

    public void agregarHijo(NodoJuego hijo) {
        hijos.add(hijo);
    }

    public int getPalillos() {
        return palillos;
    }

    public boolean isTurnoComputadora() {
        return turnoComputadora;
    }

    public int getJugada() {
        return jugada;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public List<NodoJuego> getHijos() {
        return hijos;
    }
}
