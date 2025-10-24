package ui;

import core.TrafficLightContext;
import states.*;
import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Rutas de sonido (puedes cambiar los nombres de los archivos según tus sonidos)
            String redSound = "sound/rojo.wav";
            String amberSound = "sound/ambar.wav";
            String greenSound = "sound/verde.wav";
            String greenEndingSound = "sound/verde_acabando.wav";

            // Crear instancias de los estados sin enlazar
            RedLightState red = new RedLightState(null, redSound);
            AmberLightState amber = new AmberLightState(null, amberSound);
            GreenLightState green = new GreenLightState(null, greenSound);
            GreenEndingState greenEnding = new GreenEndingState(null, greenEndingSound);
            BlueLightState blue = new BlueLightState(null, greenSound);

            // Enlazar los estados correctamente
            red.setNextState(amber);
            amber.setNextState(green);
            green.setNextState(greenEnding);
            greenEnding.setNextState(red);

            // Contexto
            TrafficLightContext context = new TrafficLightContext(red);

            // Panel de semáforo
            TrafficLightPanel panel = new TrafficLightPanel();
            panel.setPreferredSize(new Dimension(120, 300));

            // Ventana principal
            JFrame frame = new JFrame("Semáforo State Pattern");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(panel);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            // Hilo para cambiar de estado automáticamente
            new Thread(() -> {
                while (true) {

                    TrafficLightState state = context.getState();

                    int idx = state.getActiveLightIndex();

                    if (state instanceof GreenEndingState) {
                        for (int i = 0; i < 3; i++) {
                            panel.setActiveLightIndex(2); // verde encendido
                            state.play(state.getPulseDuration() * 250);
                            panel.setActiveLightIndex(-1); // apagado
                            try {
                                Thread.sleep(state.getPulseDuration() * 250);
                            }
                            catch (InterruptedException e) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    }

                    else {
                        panel.setActiveLightIndex(idx);
                        state.play(state.getDuration() * 250);
                    }
                    context.next(blue);
                }
            }).start();
        });
    }
}
