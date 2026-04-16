import javax.swing.*;
import java.awt.*;
import java.util.Scanner;

public class FunctionPlotter extends JFrame {
    int a;
    int b;
    Scanner scanner = new Scanner(System.in);


    public FunctionPlotter() {
        System.out.print("Enter \"a\":");
        a = scanner.nextInt();
        System.out.print("Enter \"b\":");
        b = scanner.nextInt();

        this.setLayout(null);
        this.setSize(1000, 1000);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        g.setColor(Color.BLACK);
        g.drawLine(0, 500, 1000, 500);
        g.drawLine(500, 0, 500, 1000);

        int scale = 50;
        int lineHeight = 10;

        for (int x = 0; x < 1000; x += scale) {
            g.drawLine(x + scale, 500 - lineHeight, x + scale, 500 + lineHeight );
        }

        for (int y = 0; y < 1000; y += scale) {
            g.drawLine(500 - lineHeight, y, 500 + lineHeight, y);
        }

        g.setColor(Color.RED);
        //g.drawLine()


        //y = ax + b
        //x = (y - b)/a
        // намираме колко е Y при X -10 и Y при X 10
        // чертаем графиката след това
        int y1 = (a*-10) + b;
        int y2 = (a*10) + b;

        Point p1 = new Point(-10, y1);
        Point p2 = new Point(10, y2);

        int p1RealX = 500 + (scale * p1.x);
        int p1RealY = 500 - (scale * p1.y);
        int p2RealX = 500 + (scale * p2.x);
        int p2RealY = 500 - (scale * p2.y);

        g.drawLine(p1RealX, p1RealY, p2RealX, p2RealY);

    }

    static void main() {
        new FunctionPlotter();
    }

}
