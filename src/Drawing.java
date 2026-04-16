import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

public class Drawing extends JFrame {
    private int lastX = 0;
    private int lastY = 0;
    private int currentX = 0;
    private int currentY = 0;

    public Drawing() {
        this.setLayout(null);
        this.setSize(1200, 1000);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        this.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                super.mouseDragged(e);
                currentX = e.getX();
                currentY = e.getY();
                repaint();
            }
        });

        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                super.mouseClicked(e);
                lastX = e.getX();
                lastY = e.getY();

                System.out.println(currentX + " " + currentY);

            }
        });

        this.setVisible(true);

    }

    @Override
    public void paint(Graphics g) {
        g.setColor(Color.RED);
        g.drawLine(lastX, lastY, currentX, currentY);
        lastX = currentX;
        lastY = currentY;
    }

    static void main() {
        new Drawing();
    }
}
