import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizApp extends JFrame implements ActionListener {
    String[][] questions = {
        {"Which company developed Java?", "Microsoft", "Sun Microsystems", "Oracle", "IBM", "B"},
        {"Which of the following is not a Java feature?", "Object-Oriented", "Use of pointers", "Portable", "Robust", "B"},
        {"Which keyword is used to inherit a class in Java?", "super", "this", "extends", "implements", "C"},
        {"Which method is the entry point of a Java program?", "start()", "main()", "init()", "run()", "B"},
        {"Which of these is not a Java IDE?", "Eclipse", "NetBeans", "Turbo C++", "IntelliJ IDEA", "C"}
    };

    int index = 0, correct = 0;
    int total = questions.length;

    JLabel questionLabel, titleLabel, footerLabel;
    JRadioButton optA, optB, optC, optD;
    ButtonGroup optionsGroup;
    JButton nextBtn;

    QuizApp() {
        setTitle("Java Quiz Application");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        // Background panel
        JPanel bgPanel = new JPanel();
        bgPanel.setLayout(null);
        bgPanel.setBackground(new Color(240, 247, 255));
        setContentPane(bgPanel);

        // Title
        titleLabel = new JLabel("💡 Java Quiz Challenge");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setForeground(new Color(25, 118, 210));
        titleLabel.setBounds(150, 15, 400, 40);
        bgPanel.add(titleLabel);

        // Question Label
        questionLabel = new JLabel();
        questionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        questionLabel.setForeground(new Color(33, 33, 33));
        questionLabel.setBounds(50, 80, 520, 30);
        bgPanel.add(questionLabel);

        // Options
        optA = createOption(70, 120);
        optB = createOption(70, 150);
        optC = createOption(70, 180);
        optD = createOption(70, 210);

        bgPanel.add(optA);
        bgPanel.add(optB);
        bgPanel.add(optC);
        bgPanel.add(optD);

        optionsGroup = new ButtonGroup();
        optionsGroup.add(optA);
        optionsGroup.add(optB);
        optionsGroup.add(optC);
        optionsGroup.add(optD);

        // Next Button
        nextBtn = new JButton("Next ➜");
        nextBtn.setBounds(230, 270, 140, 40);
        nextBtn.setBackground(new Color(25, 118, 210));
        nextBtn.setForeground(Color.WHITE);
        nextBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        nextBtn.setBorderPainted(false);
        nextBtn.setFocusPainted(false);
        nextBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nextBtn.addActionListener(this);
        bgPanel.add(nextBtn);

        // Footer
        footerLabel = new JLabel("© 2025 QuizApp | Made in Java");
        footerLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        footerLabel.setForeground(new Color(120, 120, 120));
        footerLabel.setBounds(210, 330, 200, 20);
        bgPanel.add(footerLabel);

        loadQuestion();
        setVisible(true);
    }

    private JRadioButton createOption(int x, int y) {
        JRadioButton opt = new JRadioButton();
        opt.setBounds(x, y, 400, 25);
        opt.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        opt.setBackground(new Color(240, 247, 255));
        opt.setForeground(new Color(51, 51, 51));
        opt.setFocusPainted(false);
        return opt;
    }

    public void loadQuestion() {
        if (index < total) {
            questionLabel.setText("Q" + (index + 1) + ": " + questions[index][0]);
            optA.setText(questions[index][1]);
            optB.setText(questions[index][2]);
            optC.setText(questions[index][3]);
            optD.setText(questions[index][4]);
            optionsGroup.clearSelection();
        } else {
            showResult();
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == nextBtn) {
            String selected = "";
            if (optA.isSelected()) selected = "A";
            else if (optB.isSelected()) selected = "B";
            else if (optC.isSelected()) selected = "C";
            else if (optD.isSelected()) selected = "D";

            if (index < total && selected.equals(questions[index][5])) {
                correct++;
            }

            index++;
            loadQuestion();
        }
    }

    public void showResult() {
        getContentPane().setBackground(new Color(230, 245, 255));
        int score = (correct * 100) / total;

        JOptionPane.showMessageDialog(this,
                "🎯 Quiz Completed!\n\nCorrect Answers: " + correct + "/" + total +
                "\nYour Score: " + score + "%",
                "Result",
                JOptionPane.INFORMATION_MESSAGE);

        int choice = JOptionPane.showConfirmDialog(this, "Do you want to restart?", "Restart Quiz", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            index = 0;
            correct = 0;
            loadQuestion();
        } else {
            JOptionPane.showMessageDialog(this, "Thanks for playing! 👋");
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new QuizApp();
    }
}
