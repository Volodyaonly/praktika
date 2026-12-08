package ru.mirea.lab5.practice22.task02;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import ru.mirea.lab5.practice22.task01.Calculator;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Calculator model = new Calculator();
            View view = new View();
            new Controller(model, view);
            view.frame.setVisible(true);
        });
    }
}

// View: окно и кнопки. Model: Calculator из первого задания.
class View {
    JFrame frame = new JFrame("RPN Calculator");
    JTextField input = new JTextField();
    JLabel result = new JLabel("Числа разделяйте пробелами");
    String[] labels = {"7", "8", "9", "/", "4", "5", "6", "*",
            "1", "2", "3", "-", "0", ".", "Пробел", "+", "C", "="};
    JButton[] buttons = new JButton[labels.length];

    View() {
        JPanel panel = new JPanel(new GridLayout(0, 4));
        for (int i = 0; i < labels.length; i++) {
            buttons[i] = new JButton(labels[i]);
            panel.add(buttons[i]);
        }
        frame.add(input, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);
        frame.add(result, BorderLayout.SOUTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);
    }
}

// Controller: получает действие пользователя и вызывает модель.
class Controller implements ActionListener {
    private Calculator model;
    private View view;

    Controller(Calculator model, View view) {
        this.model = model;
        this.view = view;
        for (JButton button : view.buttons) {
            button.addActionListener(this);
        }
        view.input.setActionCommand("=");
        view.input.addActionListener(this);
    }

    public void actionPerformed(ActionEvent event) {
        String key = event.getActionCommand();
        if (key.equals("C")) {
            view.input.setText("");
            view.result.setText(" ");
        } else if (key.equals("=")) {
            try {
                view.result.setText("Ответ: " + model.calculate(view.input.getText()));
            } catch (RuntimeException e) {
                view.result.setText(e.getMessage());
            }
        } else {
            if (key.equals("Пробел")) key = " ";
            view.input.setText(view.input.getText() + key);
        }
    }
}
