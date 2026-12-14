import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaPalillos {
    private JPanel ventana;
    private JComboBox comboEmpieza;
    private JSpinner spinnerPalillos;
    private JButton nuevaPartidaButton;
    private JLabel lblTurno;
    private JLabel lblPalillos;
    private JLabel lblQuedan;
    private JButton quitar1Button;
    private JButton quitar2Button;
    private JButton quitar3Button;
    private JTextArea textHistorial;

    private int palillos = 0;               // palillos que quedan en la partida
    private boolean partidaActiva = false;  // true mientras se está jugando

    public VentanaPalillos() {
        spinnerPalillos.setValue(7);
        lblPalillos.setFont(new Font("Monospaced", Font.BOLD, 30));
        lblTurno.setFont(new Font("SansSerif", Font.BOLD, 20));

        // Empezar una partida nueva
        nuevaPartidaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    palillos = leerPalillos();
                    partidaActiva = true;
                    textHistorial.setText("Nueva partida con " + palillos + " palillos\n");
                    actualizarPalillos();
                    if (comboEmpieza.getSelectedItem().toString().equals("La computadora")) {
                        jugarComputadora();
                    }
                    if (partidaActiva) {
                        lblTurno.setText("Te toca a ti");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Debe ingresar un número entero");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });

        // Botones para quitar 1, 2 o 3 palillos
        quitar1Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jugarHumano(1);
            }
        });
        quitar2Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jugarHumano(2);
            }
        });
        quitar3Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jugarHumano(3);
            }
        });
    }

    // Lee el spinner y valida que esté entre 1 y 15
    private int leerPalillos() throws Exception {
        int cantidad = Integer.parseInt(spinnerPalillos.getValue().toString());
        if (cantidad < 1 || cantidad > 15) {
            throw new Exception("La cantidad de palillos debe estar entre 1 y 15");
        }
        return cantidad;
    }

    // Turno del humano: valida, quita los palillos y le pasa el turno a la computadora
    private void jugarHumano(int quitar) {
        try {
            validarJugada(quitar);
            palillos = palillos - quitar;
            textHistorial.append("\nQuitaste " + quitar + " -> quedan " + palillos + "\n");
            actualizarPalillos();
            if (palillos == 0) {
                terminarPartida("Quitaste el último palillo. ¡Ganaste!");
            } else {
                jugarComputadora();
            }
            if (partidaActiva) {
                lblTurno.setText("Te toca a ti");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }

    // Revisa que la jugada del humano sea válida
    private void validarJugada(int quitar) throws Exception {
        if (!partidaActiva) {
            throw new Exception("Primero presione Nueva partida");
        }
        if (quitar > palillos) {
            throw new Exception("Solo quedan " + palillos + " palillo(s)");
        }
    }

    // Turno de la computadora: arma el árbol de juego desde la situación actual,
    // usa Minimax para darle un valor a cada jugada y escoge la mejor
    private void jugarComputadora() {
        ArbolJuego arbol = new ArbolJuego(palillos, true);
        int quitar = arbol.mejorJugada();
        textHistorial.append("\nLa computadora imaginó " + arbol.contarNodos() + " situaciones posibles (nodos del árbol) y pensó:\n");
        textHistorial.append(arbol.opciones());
        palillos = palillos - quitar;
        textHistorial.append("La computadora quitó " + quitar + " -> quedan " + palillos + "\n");
        actualizarPalillos();
        if (palillos == 0) {
            terminarPartida("La computadora quitó el último palillo. ¡Ganó la computadora!");
        }
    }

    // Dibuja los palillos que quedan, por ejemplo: | | | |
    private void actualizarPalillos() {
        String dibujo = "";
        for (int i = 0; i < palillos; i++) {
            dibujo = dibujo + "| ";
        }
        if (palillos == 0) {
            dibujo = " ";   // un espacio para que la fila no se encoja
        }
        lblPalillos.setText(dibujo);
        lblQuedan.setText("Quedan " + palillos + " palillo(s)");
    }

    // Termina la partida y muestra quién ganó
    private void terminarPartida(String mensaje) {
        partidaActiva = false;
        lblTurno.setText(mensaje);
        textHistorial.append("\n" + mensaje + "\n");
        JOptionPane.showMessageDialog(null, mensaje);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Árboles de juego - Juego de los palillos");
        frame.setContentPane(new VentanaPalillos().ventana);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
