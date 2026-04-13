package oop.Level1AndLevel2;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {


        // Exercise 1 — Simple Window
        JFrame frame = new JFrame();
        frame.setTitle("Simple Window");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        // Exercise 3 — Layout Management (needed before adding components)
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 50));

        // Exercise 2 — Basic Components
        JLabel label = new JLabel("Hello, World!");
        JButton button = new JButton("Click Me");

        // Exercise 4 — Button Click Event
        button.addActionListener(e -> {
            System.out.println("Button clicked!");

            // Exercise 5 — Text Interaction (updates the label on click)
            label.setText("Button was clicked!");
        });

        frame.add(label);
        frame.add(button);

        // Exercise 6 — Counter GUI
        int[] count = {0}; // Array trick to modify inside lambda

        JLabel counterLabel = new JLabel("Count: 0");
        counterLabel.setFont(new Font("Arial", Font.BOLD, 20));

        JButton incrementBtn = new JButton("+ Increment");
        JButton decrementBtn = new JButton("- Decrement");
        JButton resetBtn     = new JButton("Reset");

        incrementBtn.addActionListener(e -> {
            count[0]++;
            counterLabel.setText("Count: " + count[0]);
        });

        decrementBtn.addActionListener(e -> {
            if (count[0] > 0) {
                count[0]--;
                counterLabel.setText("Count: " + count[0]);
            }
        });

        resetBtn.addActionListener(e -> {
            count[0] = 0;
            counterLabel.setText("Count: 0");
        });

        frame.add(counterLabel);
        frame.add(incrementBtn);
        frame.add(decrementBtn);
        frame.add(resetBtn);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}