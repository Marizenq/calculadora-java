import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculadoraApp extends JFrame {
    private JTextField num1, num2, resultado;
    private Calculadora calc;

    public CalculadoraApp() {
        super("Calculadora");
        calc = new Calculadora();

        setLayout(new GridLayout(5, 2, 5, 5));

        add(new JLabel("Número 1:"));
        num1 = new JTextField();
        add(num1);

        add(new JLabel("Número 2:"));
        num2 = new JTextField();
        add(num2);

        add(new JLabel("Resultado:"));
        resultado = new JTextField();
        resultado.setEditable(false);
        add(resultado);

        JButton somarBtn = new JButton("Somar");
        JButton subtrairBtn = new JButton("Subtrair");
        JButton multiplicarBtn = new JButton("Multiplicar");
        JButton dividirBtn = new JButton("Dividir");

        add(somarBtn);
        add(subtrairBtn);
        add(multiplicarBtn);
        add(dividirBtn);

        // Ações dos botões
        somarBtn.addActionListener(e -> calcular('+'));
        subtrairBtn.addActionListener(e -> calcular('-'));
        multiplicarBtn.addActionListener(e -> calcular('*'));
        dividirBtn.addActionListener(e -> calcular('/'));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 200);
        setLocationRelativeTo(null); // centralizar tela
        setVisible(true);
    }

    private void calcular(char operacao) {
        try {
            double a = Double.parseDouble(num1.getText());
            double b = Double.parseDouble(num2.getText());
            double res = 0;

            switch (operacao) {
                case '+': res = calc.somar(a, b); break;
                case '-': res = calc.subtrair(a, b); break;
                case '*': res = calc.multiplicar(a, b); break;
                case '/': res = calc.dividir(a, b); break;
            }
            resultado.setText(String.valueOf(res));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite números válidos!", "Erro", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculadoraApp());
    }
}
