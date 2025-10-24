package ui;

import javax.swing.*;
import java.awt.*;

public class TrafficLightPanel extends JPanel {
    private int activeLightIndex = 0;

    public void setActiveLightIndex(int index) {
        this.activeLightIndex = index;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);
        int width = getWidth();
        int height = getHeight();
        int lightDiameter = Math.min(width, height / 5);
        int x = (width - lightDiameter) / 2;
        int y = height / 8;
        Color[] colors = {Color.RED, Color.ORANGE, Color.GREEN,Color.BLUE};

        for (int i = 0; i < 4; i++) {
            g.setColor(Color.DARK_GRAY);
            g.fillOval(x, y + i * (lightDiameter + 10), lightDiameter, lightDiameter);
            if (i == activeLightIndex) {
                g.setColor(colors[i]);
                g.fillOval(x, y + i * (lightDiameter + 10), lightDiameter, lightDiameter);
            }
        }
        // Parpadeo para verde acabándose
        if (activeLightIndex == 3) {
            g.setColor(Color.GREEN);
            g.drawOval(x, y + 2 * (lightDiameter + 10), lightDiameter, lightDiameter);
        }
    }
}

