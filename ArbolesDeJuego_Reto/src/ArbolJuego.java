// El ÁRBOL DE JUEGO: guarda la raíz y tiene los métodos para construirlo, decidir y mostrarlo
public class ArbolJuego {
    private NodoJuego raiz;

    // Crea el árbol completo a partir de los palillos que hay ahora en la mesa
    public ArbolJuego(int palillos, boolean turnoComputadora) {
        raiz = new NodoJuego(palillos, turnoComputadora, 0);
        construir(raiz);
        minimax(raiz);
    }

    // ---------------------------------------------------------------
    // 1. CONSTRUIR EL ÁRBOL (recursivo)
    // Por cada jugada posible (quitar 1, 2 o 3) se crea un hijo,
    // y se vuelve a llamar al método con ese hijo.
    // ---------------------------------------------------------------
    private void construir(NodoJuego nodo) {
        // CASO BASE: si es hoja, no tiene hijos
        if (nodo.esHoja()) {
            return;
        }
        // CASO RECURSIVO: probar quitar 1, 2 y 3 palillos
        for (int quitar = 1; quitar <= 3; quitar++) {
            if (quitar <= nodo.getPalillos()) {
                // el hijo tiene menos palillos y el turno pasa al otro jugador
                NodoJuego hijo = new NodoJuego(nodo.getPalillos() - quitar, !nodo.isTurnoComputadora(), quitar);
                nodo.agregarHijo(hijo);
                construir(hijo);
            }
        }
    }

    // ---------------------------------------------------------------
    // 2. MINIMAX: "pensar como el rival" (recursivo)
    // Regla 1: si es hoja, su valor es quién ganó.
    // Regla 2: si juega la computadora (MAX), se queda con el MAYOR valor de sus hijos.
    // Regla 3: si juega el humano (MIN), se queda con el MENOR valor de sus hijos.
    // ---------------------------------------------------------------
    private int minimax(NodoJuego nodo) {
        // REGLA 1 (caso base): la partida terminó
        if (nodo.esHoja()) {
            nodo.setValor(quienGano(nodo));
            return nodo.getValor();
        }

        if (nodo.isTurnoComputadora()) {
            // REGLA 2: la computadora escoge el MAYOR
            int mayor = -100;
            for (NodoJuego hijo : nodo.getHijos()) {
                int valorHijo = minimax(hijo);
                if (valorHijo > mayor) {
                    mayor = valorHijo;
                }
            }
            nodo.setValor(mayor);
        } else {
            // REGLA 3: el humano escoge el MENOR
            int menor = 100;
            for (NodoJuego hijo : nodo.getHijos()) {
                int valorHijo = minimax(hijo);
                if (valorHijo < menor) {
                    menor = valorHijo;
                }
            }
            nodo.setValor(menor);
        }
        return nodo.getValor();
    }

    // Puntaje de una hoja.
    // Si en la hoja "le toca" a la computadora, es porque el humano quitó el último palillo.
    private int quienGano(NodoJuego hoja) {
        if (hoja.isTurnoComputadora()) {
            return -1;   // ganó el humano
        } else {
            return 1;    // ganó la computadora
        }
    }

    // ---------------------------------------------------------------
    // 3. DECIDIR: la computadora mira a sus hijos y escoge el de MAYOR valor
    // ---------------------------------------------------------------
    public int mejorJugada() {
        NodoJuego mejor = raiz.getHijos().get(0);
        for (NodoJuego hijo : raiz.getHijos()) {
            if (hijo.getValor() < mejor.getValor()) {
                mejor = hijo;
            }
        }
        return mejor.getJugada();
    }

    public int valorRaiz() {

        return raiz.getValor();
    }

    // ---------------------------------------------------------------
    // 4. CONTAR NODOS (recursivo): el nodo actual + los nodos de cada hijo
    // ---------------------------------------------------------------
    public int contarNodos() {
        return contarNodosRecursivo(raiz);
    }

    private int contarNodosRecursivo(NodoJuego nodo) {
        int total = 1;
        for (NodoJuego hijo : nodo.getHijos()) {
            total = total + contarNodosRecursivo(hijo);
        }
        return total;
    }

    // ---------------------------------------------------------------
    // 5. MOSTRAR LO QUE "PENSÓ" LA COMPUTADORA
    // Por cada jugada posible escribe qué significa su valor, por ejemplo:
    //    quitar 1 -> puedo perder (-1)
    //    quitar 2 -> gano seguro (+1)
    // ---------------------------------------------------------------
    public String opciones() {
        String texto = "";
        for (NodoJuego hijo : raiz.getHijos()) {
            if (hijo.getValor() == 1) {
                texto = texto + "   quitar " + hijo.getJugada() + " -> gano seguro (+1)\n";
            } else {
                texto = texto + "   quitar " + hijo.getJugada() + " -> puedo perder (-1)\n";
            }
        }
        return texto;
    }
}
