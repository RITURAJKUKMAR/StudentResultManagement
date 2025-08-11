package StudentResultManagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class RegisterPage extends JFrame {
    private JPanel panel;
    private JLabel heading;
    private JLabel fullNameLab;
    private JTextField fullName;
    private JLabel rollNoLab;
    private JTextField rollNo;
    private JLabel emailLab;
    private JTextField email;
    private JLabel passwordLab;
    private JTextField password;
    private JLabel mobileLab;
    private JTextField mobile;
    private JLabel addressLab;
    private JTextField address;
    private JLabel DOBLab;
    private JTextField DOB;
    private JLabel genderLab;
    private JTextField gender;
    private JButton resetBtn;
    private JButton saveBtn;
    private JLabel registerHeading;
    private JLabel status;
    Connection con = null;


    public RegisterPage(Connection con) {
        this.con = con;
        initComponents();
        setContentPane(panel);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void initComponents() {
        panel.setLayout(null);

        heading.setBounds(0, 5, 1550, 50);
        heading.setFont(new Font("TimesRoman", Font.BOLD, 20));
        heading.setOpaque(true);

        registerHeading.setBounds(730, 80, 300, 50);
        registerHeading.setFont(new Font("TimesRoman", Font.ITALIC, 20));

        status.setBounds(730, 150, 500, 50);

        fullNameLab.setBounds(670, 250, 150, 30);
        fullNameLab.setFont(new Font(null, Font.PLAIN, 16));
        fullName.setBounds(800, 250, 200, 30);

        rollNoLab.setBounds(670, 300, 150, 30);
        rollNoLab.setFont(new Font(null, Font.PLAIN, 16));
        rollNo.setBounds(800, 300, 200, 30);

        emailLab.setBounds(670, 350, 150, 30);
        emailLab.setFont(new Font(null, Font.PLAIN, 16));
        email.setBounds(800, 350, 200, 30);

        passwordLab.setBounds(670, 400, 150, 30);
        passwordLab.setFont(new Font(null, Font.PLAIN, 16));
        password.setBounds(800, 400, 200, 30);

        mobileLab.setBounds(670, 450, 150, 30);
        mobileLab.setFont(new Font(null, Font.PLAIN, 16));
        mobile.setBounds(800, 450, 200, 30);

        addressLab.setBounds(670, 500, 150, 30);
        addressLab.setFont(new Font(null, Font.PLAIN, 16));
        address.setBounds(800, 500, 200, 30);

        DOBLab.setBounds(670, 550, 150, 30);
        DOBLab.setFont(new Font(null, Font.PLAIN, 16));
        DOB.setBounds(800, 550, 200, 30);

        genderLab.setBounds(670, 600, 150, 30);
        genderLab.setFont(new Font(null, Font.PLAIN, 16));
        gender.setBounds(800, 600, 200, 30);

        resetBtn.setBounds(700, 660, 100, 30);

        saveBtn.setBounds(850, 660, 100, 30);

        panel.add(heading);

        saveBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                status.setText("");
                LoginPage lp = null;
                if (saveData()) {
                    dispose();
                    lp = new LoginPage();
                }
                allClear();
            }
        });

        resetBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                allClear();
            }
        });
    }

    public Boolean saveData() {
        try {
            String fullName = this.fullName.getText();
            String rollNo = this.rollNo.getText();
            String email = this.email.getText();
            String password = this.password.getText();
            String mobile = this.mobile.getText();
            String address = this.address.getText();
            String dob = this.DOB.getText();
            String gender = this.gender.getText();
            if (fullName.isEmpty() || rollNo.isEmpty() || email.isEmpty() || password.isEmpty() || mobile.isEmpty() || address.isEmpty() || dob.isEmpty() || gender.isEmpty()) {
                status.setText("Please fill all required fields!");
                return false;
            }
            String q = "insert into student (fullName,rollNo,email,password,mobile,address,DOB,gender) values (?,?,?,?,?,?,?,?);";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, fullName);
            ps.setString(2, rollNo);
            ps.setString(3, email);
            ps.setString(4, password);
            ps.setString(5, mobile);
            ps.setString(6, address);
            ps.setString(7, dob);
            ps.setString(8, gender);
            int rowsAffected = ps.executeUpdate();
            allClear();
            return rowsAffected > 0;
        } catch (Exception e) {
            status.setText(e.getMessage());
        }
        return false;
    }

    public void allClear() {
        fullName.setText("");
        rollNo.setText("");
        email.setText("");
        password.setText("");
        mobile.setText("");
        address.setText("");
        DOB.setText("");
        gender.setText("");
    }

}
