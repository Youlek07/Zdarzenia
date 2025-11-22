package Zadanie;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;

public class App extends JFrame {

    JToolBar toolBar;
    JScrollPane scrollPane;
    JTextArea logArea;
    JButton dellogBtn, saveBtn;

    HashMap<Character, Integer> charCount = new HashMap<>();

    public App() {
        super("Aplikacja Diagnostyczna Zdarzeń (Loger)");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout());
        setSize(500,400);

        logArea = new JTextArea();
        logArea.setEditable(true);
        scrollPane = new JScrollPane(logArea);

        toolBar = new JToolBar();
        dellogBtn = new JButton("Wyczyść logi");
        saveBtn = new JButton("Zapisz logi");

        toolBar.add(dellogBtn);
        toolBar.add(saveBtn);

        dellogBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logArea.setText("");
            }
        });

        saveBtn.addActionListener(e -> {
            try {
                Files.writeString(Path.of("logi.txt"), logArea.getText());
                JOptionPane.showMessageDialog(this, "Zapisano logi do logi.txt");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Błąd zapisu pliku!");
            }
        });

        logArea.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String typ = "";
                if (SwingUtilities.isLeftMouseButton(e)) typ = "Lewy Przycisk";
                else if (SwingUtilities.isRightMouseButton(e)) typ = "Prawy Przycisk";
                else if (SwingUtilities.isMiddleMouseButton(e)) typ = "Scroll";

                log("MYSZ: Kliknięto " + typ + " w: " + e.getX() + ", " + e.getY());
            }
        });

        logArea.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                charCount.put(c, charCount.getOrDefault(c, 0) + 1);
                log("KLAWISZ: '" + c + "' wpisano: " + charCount.get(c) + " razy");
            }

            @Override
            public void keyPressed(KeyEvent e) {

            }

            @Override
            public void keyReleased(KeyEvent e) {

            }
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int opcja = JOptionPane.showConfirmDialog(
                        App.this,
                        "Czy na pewno chcesz zamknąć aplikację?",
                        "Potwierdzenie",
                        JOptionPane.YES_NO_OPTION
                );

                if (opcja == JOptionPane.YES_OPTION) {
                    dispose();
                }
            }
        });

        add(scrollPane, BorderLayout.CENTER);
        add(toolBar, BorderLayout.NORTH);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void log(String text) {
        logArea.append("\n" + text);
    }

    public static void main(String[] args) {
        new App();
    }
}
