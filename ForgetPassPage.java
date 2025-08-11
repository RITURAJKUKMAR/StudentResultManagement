package StudentResultManagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ForgetPassPage extends JFrame {
    private JPanel panel;
    private JLabel heading;
    private JLabel forgetHeading;
    private JTextField email;
    private JLabel emailLab;
    private JLabel oldPassLab;
    private JPasswordField oldPass;
    private JLabel newPassLab;
    private JPasswordField newPass;
    private JLabel status;
    private JButton resetBtn;
    private JButton submitBtn;
    private Connection con;

    public ForgetPassPage(Connection con) {
        this.con = con;
        initComponenets();
        setContentPane(panel);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void initComponenets() {
        panel.setLayout(null);

        heading.setBounds(0, 5, 1550, 50);
        heading.setFont(new Font("TimesRoman", Font.BOLD, 20));
        heading.setOpaque(true);

        forgetHeading.setBounds(730, 80, 200, 50);
        forgetHeading.setFont(new Font("TimesRoman", Font.ITALIC, 20));

        status.setBounds(730, 150, 500, 50);

        emailLab.setBounds(670, 200, 200, 30);
        emailLab.setFont(new Font(null, Font.PLAIN, 16));
        email.setBounds(800, 200, 200, 30);

        oldPassLab.setBounds(670, 250, 200, 30);
        oldPassLab.setFont(new Font(null, Font.PLAIN, 16));
        oldPass.setBounds(800, 250, 200, 30);

        newPassLab.setBounds(670, 300, 200, 30);
        newPassLab.setFont(new Font(null, Font.PLAIN, 16));
        newPass.setBounds(800, 300, 200, 30);

        resetBtn.setBounds(700, 350, 100, 30);

        submitBtn.setBounds(850, 350, 100, 30);

        resetBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                allClear();
            }
        });

        submitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                LoginPage lp;
                if (loginPage()) {
                    dispose();
                    lp = new LoginPage();
                }
                allClear();
            }
        });

        panel.add(heading);
    }

    public void allClear() {
        email.setText("");
        oldPass.setText("");
        newPass.setText("");
    }

    public boolean loginPage() {
        status.setText("");
        String email = this.email.getText();
        char[] olsPasswordChars = this.oldPass.getPassword();
        char[] newPasswordChars = this.newPass.getPassword();
        String oldPassword = new String(olsPasswordChars);
        String newPassword = new String(newPasswordChars);
        if (email.isEmpty() || oldPassword.isEmpty() || newPassword.isEmpty()) {
            status.setText("Please fill all required fields!");
            return false;
        }
        try {
            String q = "update student set password = ? where email =? && password = ?;";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, newPassword);
            ps.setString(2, email);
            ps.setString(3, oldPassword);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            status.setText(e.getMessage());
        }
        return false;
    }

    public static void main(String[] args) {
        ForgetPassPage fpp = new ForgetPassPage(null);
    }
}
