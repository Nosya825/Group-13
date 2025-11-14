import java.awt.*;
import javax.swing.*;

// Simple OOP: Interface for abstraction
interface BMICalculable {
    double computeBMI();
    String getBMICategory();
}

// Encapsulation: Person class
class Person {
    private double heightFeet;
    private double weightKg;
    private String gender;

    public Person(double heightFeet, double weightKg, String gender) {
        this.heightFeet = heightFeet;
        this.weightKg = weightKg;
        this.gender = gender;
    }

    public double getHeightFeet() { return heightFeet; }
    public double getWeightKg() { return weightKg; }
    public String getGender() { return gender; }
}

// Inheritance + Polymorphism
class AdultUser extends Person implements BMICalculable {
    public AdultUser(double heightFeet, double weightKg, String gender) {
        super(heightFeet, weightKg, gender);
    }

    @Override
    public double computeBMI() {
        double heightMeters = getHeightFeet() * 0.3048;
        return getWeightKg() / (heightMeters * heightMeters);
    }

    @Override
    public String getBMICategory() {
        double bmi = computeBMI();
        String gender = getGender().toLowerCase();

        if (gender.equals("male")) {
            if (bmi < 20) return "Underweight";
            else if (bmi < 26) return "Normal weight";
            else if (bmi < 31) return "Overweight";
            else return "Obese";
        } else if (gender.equals("female")) {
            if (bmi < 19) return "Underweight";
            else if (bmi < 25) return "Normal weight";
            else if (bmi < 30) return "Overweight";
            else return "Obese";
        } else {
            return "Unknown gender";
        }
    }
}

public class SimpleBMICalculator {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Simple BMI Calculator");
        frame.setSize(400, 280);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 10));

        JTextField heightField = new JTextField(15);
        JTextField weightField = new JTextField(15);
        JComboBox<String> genderBox = new JComboBox<>(new String[]{"Male", "Female"});
        genderBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        genderBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, genderBox.getPreferredSize().height));

        JLabel resultLabel = new JLabel(" ");
        resultLabel.setFont(new Font("Serif", Font.ITALIC, 14));

        JButton calcButton = new JButton("Compute BMI");
        JButton clearButton = new JButton("Clear");
        JButton exitButton = new JButton("Exit");

        panel.add(new JLabel("Height (ft):"));
        panel.add(heightField);
        panel.add(new JLabel("Weight (kg):"));
        panel.add(weightField);
        panel.add(new JLabel("Gender:"));
        panel.add(genderBox);
        panel.add(calcButton);
        panel.add(clearButton);
        panel.add(exitButton);
        panel.add(resultLabel);

        frame.add(panel);

        calcButton.addActionListener(e -> {
            try {
                double height = Double.parseDouble(heightField.getText());
                double weight = Double.parseDouble(weightField.getText());
                String gender = genderBox.getSelectedItem().toString();

                AdultUser user = new AdultUser(height, weight, gender);
                double bmi = user.computeBMI();
                String category = user.getBMICategory();

                resultLabel.setText(String.format("BMI: %.2f (%s) - Gender: %s", bmi, category, gender));
            } catch (Exception ex) {
                resultLabel.setText("⚠️ Invalid input! Please enter valid numbers.");
            }
        });

        clearButton.addActionListener(e -> {
            heightField.setText("");
            weightField.setText("");
            genderBox.setSelectedIndex(0);
            resultLabel.setText(" ");
        });

        exitButton.addActionListener(e -> frame.dispose());

        frame.setVisible(true);
    }
}
