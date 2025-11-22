import javax.swing.*;
import java.awt.*;

public class AppCwiczenie extends JFrame {
    private int counter;
    private JLabel lbl;
    private JButton btn;
    AppCwiczenie() {
        super("Ćwiczenie counter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout(FlowLayout.CENTER));
        setSize(200,100);
        counter = 0;

        lbl = new JLabel("");
        btn = new JButton("Kliknij MNIE!");
        btn.addActionListener(e -> {
            counter += 1;
            lbl.setText(String.valueOf(counter));
        });

        add(btn);
        add(lbl);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new AppCwiczenie();
    }

}