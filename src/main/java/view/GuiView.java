package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class GuiView extends JFrame {
    private JTextArea textArea;
    private JButton btnEredeti;
    private JButton btnHosszu;
    private JButton btnGeneral;
    private JSpinner spinner;

    public GuiView() {
        setTitle("Betű keverő");
        setSize(400, 240);

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                super.windowClosing(e);
                kilepes();
            }
        });

        setLocationRelativeTo(null);
        setLayout(new GridLayout(1, 0, 5, 5));
        setLayout(new GridLayout(0, 1, 5, 5));

        textArea = new JTextArea();
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        JPanel balPanel = new JPanel();
        balPanel.setLayout(new GridLayout(5, 1));

        btnEredeti = new JButton("Eredeti");
        btnHosszu = new JButton("Hosszú szó");
        btnGeneral = new JButton("Generál");

        spinner = new JSpinner(new SpinnerNumberModel(2, 2, 100, 1));

        balPanel.add(btnEredeti);
        balPanel.add(btnHosszu);
        balPanel.add(btnGeneral);
        balPanel.add(new JLabel("Sorok száma: "));
        balPanel.add(spinner);

        add(balPanel, BorderLayout.WEST);

    }

    public JTextArea getTextArea() {
        return textArea;
    }

    public JButton getBtnEredeti() {
        return btnEredeti;
    }

    public JButton getBtnHosszu() {
        return btnHosszu;
    }

    public JButton getBtnGeneral() {
        return btnGeneral;
    }

    public int getSpinnerValue() {
        return (int) spinner.getValue();
    }

    private void kilepes() {
        String m = "Biztos kilépsz?";
        String c = "KILÉPÉS";
        int t = JOptionPane.YES_NO_OPTION;
        int v = JOptionPane.showConfirmDialog(GuiView.this, m, c, t);
        if (v == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}

