import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizGameKBCSwing extends JFrame implements ActionListener {

    String[] questions = {
            "What is the capital of India?",
            "Which planet is known as the Red Planet?",
            "Who wrote 'Romeo and Juliet'?",
            "What is the chemical symbol for Water?",
            "Which animal is known as the 'Ship of the Desert'?",
            "In which year did India gain independence?",
            "Which is the largest mammal?",
            "How many sides does a hexagon have?",
            "Which continent is known as the 'Dark Continent'?",
            "Who invented the computer?"
    };

    String[][] options = {
            {"Mumbai", "New Delhi", "Kolkata", "Chennai"},
            {"Venus", "Mars", "Jupiter", "Saturn"},
            {"Charles Dickens", "William Shakespeare", "Mark Twain", "J.K. Rowling"},
            {"O2", "H2", "H2O", "HO"},
            {"Horse", "Elephant", "Camel", "Donkey"},
            {"1945", "1950", "1947", "1952"},
            {"Elephant", "Blue Whale", "Giraffe", "Shark"},
            {"5", "6", "7", "8"},
            {"Asia", "Africa", "Europe", "Australia"},
            {"Charles Babbage", "Alan Turing", "Steve Jobs", "Bill Gates"}
    };

    int[] correct = {2,2,2,3,3,3,2,2,2,1};
    int[] rewards = {1000,2000,3000,5000,10000,20000,40000,80000,160000,320000};

    int index = 0;
    int totalMoney = 0;
    boolean lifelineAvailable = true;

    JLabel questionLabel, moneyLabel;
    JButton[] optionButtons = new JButton[4];
    JButton lifelineBtn;

    public QuizGameKBCSwing() {

        setTitle("KBC Quiz Game");
        setSize(600, 400);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        questionLabel = new JLabel("", JLabel.CENTER);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(questionLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JButton();
            optionButtons[i].addActionListener(this);
            centerPanel.add(optionButtons[i]);
        }
        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        moneyLabel = new JLabel("Money: 0");
        lifelineBtn = new JButton("Lifeline");
        lifelineBtn.addActionListener(this);

        bottomPanel.add(moneyLabel);
        bottomPanel.add(lifelineBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        loadQuestion();
        setVisible(true);
    }

    void loadQuestion() {
        questionLabel.setText("Q" + (index + 1) + ": " + questions[index]);
        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText((i + 1) + ") " + options[index][i]);
            optionButtons[i].setEnabled(true);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // Lifeline
        if (e.getSource() == lifelineBtn) {
            if (!lifelineAvailable || index == 9) {
                JOptionPane.showMessageDialog(this, "Lifeline not available!");
                return;
            }

            String[] choices = {"Audience Poll", "50-50"};
            int choice = JOptionPane.showOptionDialog(this,
                    "Choose Lifeline", "Lifeline",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                    null, choices, choices[0]);

            if (choice == 0) {
                JOptionPane.showMessageDialog(this,
                        "Audience says Option " + correct[index] + " is most likely!");
            } else {
                for (int i = 0; i < 4; i++) {
                    if (i != correct[index] - 1 && i != (correct[index] % 4)) {
                        optionButtons[i].setEnabled(false);
                    }
                }
            }
            lifelineAvailable = false;
            return;
        }

        // Answer Buttons
        for (int i = 0; i < 4; i++) {
            if (e.getSource() == optionButtons[i]) {
                if (i + 1 == correct[index]) {
                    totalMoney += rewards[index];
                    moneyLabel.setText("Money: " + totalMoney);
                    index++;

                    if (index == questions.length) {
                        JOptionPane.showMessageDialog(this,
                                "Congratulations!\nFinal Prize: " + totalMoney);
                        System.exit(0);
                    }
                    loadQuestion();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Wrong Answer!\nCorrect Option: " + correct[index] +
                                    "\nMoney Won: " + totalMoney);
                    System.exit(0);
                }
            }
        }
    }

    public static void main(String[] args) {
        new QuizGameKBCSwing();
    }
}
