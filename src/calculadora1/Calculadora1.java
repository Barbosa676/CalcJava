package calculadora1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.script.ScriptEngineManager;
import javax.script.ScriptEngine;
import javax.script.ScriptException;

public class Calculadora1 {
    private static JTextField display1;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Calculadora1");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(320, 250);
        frame.setLayout(new BorderLayout());

        // Painel do topo (visor)
        JPanel painelTopo = new JPanel(new FlowLayout());
        JLabel display = new JLabel("Display");
        display1 = new JTextField();
        display1.setPreferredSize(new Dimension(200, 30));
        JLabel display2 = new JLabel("Display2", SwingConstants.RIGHT);
        painelTopo.setFont(new Font("Arial", Font.BOLD, 20));
        painelTopo.add(display);
        painelTopo.add(display1);
        painelTopo.add(display2);

        // Painel central (botões)
        JPanel painelCentro = new JPanel(new GridLayout(5, 4, 5, 5));
        String[] botoes = {
            "1", "2", "3", "+",
            "4", "5", "6", "-",
            "7", "8", "9", "*",
            "0", ".", "C", "/",
            "(", ")", "=", "←"
        };

        for (String texto : botoes) {
            JButton botao = new JButton(texto);
            botao.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    String comando = ((JButton) e.getSource()).getText();
                    switch (comando) {
                        case "C":
                            display1.setText("");
                            break;
                        case "=":
                            calcularExpressao();
                            break;
                        case "←":
                            String atual = display1.getText();
                            if (!atual.isEmpty()) {
                                display1.setText(atual.substring(0, atual.length() - 1));
                            }
                            break;
                        default:
                            display1.setText(display1.getText() + comando);
                    }
                }
            });
            painelCentro.add(botao);
        }

        frame.add(painelTopo, BorderLayout.NORTH);
        frame.add(painelCentro, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    // Método para calcular a expressão usando JavaScript Engine
    private static void calcularExpressao() {
        String expressao = display1.getText();
        ScriptEngine engine = new ScriptEngineManager().getEngineByName("JavaScript");
        try {
            Object resultado = engine.eval(expressao);
            display1.setText(resultado.toString());
        } catch (ScriptException e) {
            display1.setText("Erro");
        }
    }
}