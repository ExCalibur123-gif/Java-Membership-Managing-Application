import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GymGUI {
    private JFrame frame;
    private JPanel mainPanel, formPanel, dynamicButtonPanel;

    private JTextField txtId, txtName, txtLocation, txtPhone, txtEmail, txtReferral,
            txtAmount, txtTrainer, txtRemovalReason;
    private JComboBox<String> dobDay, dobMonth, dobYear, msDay, msMonth, msYear, planBox;
    private JRadioButton male, female, other, rbRegular, rbPremium;
    private ButtonGroup genderGroup, typeGroup;

    private ArrayList<GymMember> members = new ArrayList<>();
    private PremiumMember lastPremium;
    private RegularMember lastRegular;

    public GymGUI() {
        frame = new JFrame("Gym Management System");
        frame.setSize(800, 950);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        mainPanel = new JPanel(new BorderLayout(10, 10));
        formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        dynamicButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));

        setupForm();

        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(dynamicButtonPanel, BorderLayout.CENTER);

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    private void setupForm() {
        Font labelFont = new Font("SansSerif", Font.BOLD, 14);

        txtId = new JTextField(); txtName = new JTextField(); txtLocation = new JTextField();
        txtPhone = new JTextField(); txtEmail = new JTextField(); txtReferral = new JTextField();
        txtAmount = new JTextField(); txtTrainer = new JTextField(); txtRemovalReason = new JTextField();

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        other = new JRadioButton("Other");
        genderGroup = new ButtonGroup();
        genderGroup.add(male); genderGroup.add(female); genderGroup.add(other);
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.add(male); genderPanel.add(female); genderPanel.add(other);

        dobDay = new JComboBox<>(generateNumbers(1, 31));
        dobMonth = new JComboBox<>(generateNumbers(1, 12));
        dobYear = new JComboBox<>(generateNumbers(1960, 2024));
        JPanel dobPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        dobPanel.add(dobDay); dobPanel.add(dobMonth); dobPanel.add(dobYear);

        msDay = new JComboBox<>(generateNumbers(1, 31));
        msMonth = new JComboBox<>(generateNumbers(1, 12));
        msYear = new JComboBox<>(generateNumbers(2020, 2025));
        JPanel msPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        msPanel.add(msDay); msPanel.add(msMonth); msPanel.add(msYear);

        planBox = new JComboBox<>(new String[]{"Basic", "Standard", "Deluxe"});

        rbRegular = new JRadioButton("Regular");
        rbPremium = new JRadioButton("Premium");
        typeGroup = new ButtonGroup();
        typeGroup.add(rbRegular); typeGroup.add(rbPremium);
        JPanel typePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        typePanel.add(rbRegular); typePanel.add(rbPremium);

        rbRegular.setSelected(true);
        planBox.setEnabled(true);
        rbRegular.addActionListener(e -> planBox.setEnabled(true));
        rbPremium.addActionListener(e -> planBox.setEnabled(false));

        JButton btnAddRegular = new JButton("➕ Add Regular Member");
        JButton btnAddPremium = new JButton("➕ Add Premium Member");

        btnAddRegular.addActionListener(e -> {
            addRegularMember();
            showRegularButtons();
        });

        btnAddPremium.addActionListener(e -> {
            addPremiumMember();
            showPremiumButtons();
        });

        // Add all form fields
        addField("ID:", txtId, labelFont);
        addField("Name:", txtName, labelFont);
        addField("Location:", txtLocation, labelFont);
        addField("Phone:", txtPhone, labelFont);
        addField("Email:", txtEmail, labelFont);
        addField("Gender:", genderPanel, labelFont);
        addField("Date of Birth:", dobPanel, labelFont);
        addField("Membership Start:", msPanel, labelFont);
        addField("Referral Source:", txtReferral, labelFont);
        addField("Trainer Name:", txtTrainer, labelFont);
        addField("Paid Amount:", txtAmount, labelFont);
        addField("Removal Reason:", txtRemovalReason, labelFont);
        addField("Plan (Regular):", planBox, labelFont);
        addField("Membership Type:", typePanel, labelFont);

        formPanel.add(btnAddRegular);
        formPanel.add(btnAddPremium);
    }

    private void addField(String labelText, JComponent input, Font font) {
        JLabel label = new JLabel(labelText);
        label.setFont(font);
        formPanel.add(label);
        formPanel.add(input);
    }

    private void showRegularButtons() {
        dynamicButtonPanel.removeAll();

        JButton btnActivate = new JButton("Activate");
        JButton btnDeactivate = new JButton("Deactivate");
        JButton btnMarkAttendance = new JButton("Mark Attendance");
        JButton btnRevert = new JButton("Revert Member");
        JButton btnClear = new JButton("Clear");

        btnActivate.addActionListener(e -> showMessage("Activated"));
        btnDeactivate.addActionListener(e -> showMessage("Deactivated"));
        btnMarkAttendance.addActionListener(e -> showMessage("Attendance Marked"));
        btnRevert.addActionListener(e -> showMessage("Regular Member Reverted"));
        btnClear.addActionListener(e -> clearFields());

        dynamicButtonPanel.add(btnActivate);
        dynamicButtonPanel.add(btnDeactivate);
        dynamicButtonPanel.add(btnMarkAttendance);
        dynamicButtonPanel.add(btnRevert);
        dynamicButtonPanel.add(btnClear);

        dynamicButtonPanel.revalidate();
        dynamicButtonPanel.repaint();
    }

    private void showPremiumButtons() {
        dynamicButtonPanel.removeAll();

        JButton btnPay = new JButton("Pay Due Amount");
        JButton btnDiscount = new JButton("Calculate Discount");
        JButton btnRevert = new JButton("Revert Member");
        JButton btnClear = new JButton("Clear");

        btnPay.addActionListener(e -> {
            if (lastPremium != null) {
                String amtStr = JOptionPane.showInputDialog(frame, "Enter amount to pay:");
                try {
                    double amt = Double.parseDouble(amtStr);
                    String msg = lastPremium.payDueAmount(amt);
                    JOptionPane.showMessageDialog(frame, msg);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid amount.");
                }
            }
        });

        btnDiscount.addActionListener(e -> {
            if (lastPremium != null) {
                double discount = lastPremium.calculateDiscount();
                JOptionPane.showMessageDialog(frame, "Discount: " + discount);
            }
        });

        btnRevert.addActionListener(e -> {
            if (lastPremium != null) {
                lastPremium.revertPremiumMember();
                JOptionPane.showMessageDialog(frame, "Premium member reverted.");
            }
        });

        btnClear.addActionListener(e -> clearFields());

        dynamicButtonPanel.add(btnPay);
        dynamicButtonPanel.add(btnDiscount);
        dynamicButtonPanel.add(btnRevert);
        dynamicButtonPanel.add(btnClear);

        dynamicButtonPanel.revalidate();
        dynamicButtonPanel.repaint();
    }

    private void addRegularMember() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            lastRegular = new RegularMember(
                    id, txtName.getText(), txtLocation.getText(), txtPhone.getText(), txtEmail.getText(),
                    getGender(), getDate(dobDay, dobMonth, dobYear), getDate(msDay, msMonth, msYear),
                    txtReferral.getText()
            );
            members.add(lastRegular);
            JOptionPane.showMessageDialog(frame, "Regular member added.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage());
        }
    }

    private void addPremiumMember() {
        try {
            String id = txtId.getText().trim();
            double paid = Double.parseDouble(txtAmount.getText().trim());
            lastPremium = new PremiumMember(
                    id, txtName.getText(), txtLocation.getText(), txtPhone.getText(), txtEmail.getText(),
                    getGender(), getDate(dobDay, dobMonth, dobYear), getDate(msDay, msMonth, msYear),
                    txtTrainer.getText()
            );
            lastPremium.payDueAmount(paid);
            lastPremium.calculateDiscount();
            members.add(lastPremium);
            JOptionPane.showMessageDialog(frame, "Premium member added.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage());
        }
    }

    private String getGender() {
        if (male.isSelected()) return "Male";
        if (female.isSelected()) return "Female";
        return "Other";
    }

    private String getDate(JComboBox<String> day, JComboBox<String> month, JComboBox<String> year) {
        return day.getSelectedItem() + "/" + month.getSelectedItem() + "/" + year.getSelectedItem();
    }

    private void clearFields() {
        txtId.setText(""); txtName.setText(""); txtLocation.setText(""); txtPhone.setText("");
        txtEmail.setText(""); txtReferral.setText(""); txtAmount.setText(""); txtTrainer.setText(""); txtRemovalReason.setText("");
        genderGroup.clearSelection(); dobDay.setSelectedIndex(0); dobMonth.setSelectedIndex(0); dobYear.setSelectedIndex(0);
        msDay.setSelectedIndex(0); msMonth.setSelectedIndex(0); msYear.setSelectedIndex(0);
        rbRegular.setSelected(true); planBox.setSelectedIndex(0); planBox.setEnabled(true);
    }

    private String[] generateNumbers(int start, int end) {
        String[] nums = new String[end - start + 1];
        for (int i = 0; i < nums.length; i++) nums[i] = String.valueOf(start + i);
        return nums;
    }

    private void showMessage(String msg) {
        JOptionPane.showMessageDialog(frame, msg);
    }

    public static void main(String[] args) {
        new GymGUI();
    }
}
