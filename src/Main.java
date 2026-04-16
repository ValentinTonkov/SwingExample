import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

public class Main extends JFrame {

    private static final String USERNAME = "admin";
    private static final String PASSWORD = "admin";

    public Main() {
        this.setLayout(null);
        this.setSize(800, 600);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(Color.GREEN);
        panel.setBounds(0, 0, 800, 600);
        panel.setLayout(null);

        JLabel userNameLabel = new JLabel("Username:");
        userNameLabel.setBounds(280, 50, 100, 30);
        panel.add(userNameLabel);
        JTextField userName = new JTextField();
        userName.setBounds(350, 50, 100, 30);
        panel.add(userName);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(280, 100, 100, 30);
        panel.add(passwordLabel);
        JPasswordField password = new JPasswordField();
        password.setBounds(350, 100, 100, 30);
        panel.add(password);

        JButton submit = new JButton("Submit");
        submit.setBounds(350, 200, 100, 30);
        submit.setBackground(Color.GRAY);

        submit.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                super.mouseMoved(e);
                if (e.getX() < 50) {
                    submit.setBackground(Color.BLUE);
                } else {
                    submit.setBackground(Color.RED);
                }
            }
        });
        panel.add(submit);

        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = userName.getText();
                String pwd = new String(password.getPassword());
                if (username.equals(USERNAME) && pwd.equals(PASSWORD)) {
                    JOptionPane.showMessageDialog(Main.this, "Welcome " + USERNAME);
                } else {
                    JOptionPane.showMessageDialog(Main.this, "Invalid username or password");
                }
            }
        });

        this.add(panel);
        this.setVisible(true);
    }


    static void main() {
        new Main();
    }
}