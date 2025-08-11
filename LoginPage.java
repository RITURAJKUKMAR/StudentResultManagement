package StudentResultManagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class LoginPage extends JFrame {
    private JPanel panel;
    private JLabel heading;
    private JLabel loginHeading;
    private JTextField email;
    private JLabel emailLab;
    private JLabel passwordLab;
    private JPasswordField password;
    private JButton resetBtn;
    private JButton loginBtn;
    private JButton registerPageBtn;
    private JLabel status;
    private JButton forgetPass;
    private Connection con;
    private int studentId = 0;

    public LoginPage() {
        initComponenets();
        setContentPane(panel);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        try {
            startSever();
        } catch (Exception e) {
            status.setText("Opp's Server Error!");
        }
    }

    public void initComponenets() {
        panel.setLayout(null);

        heading.setBounds(0, 5, 1550, 50);
        heading.setFont(new Font("TimesRoman", Font.BOLD, 20));
        heading.setOpaque(true);

        loginHeading.setBounds(730, 80, 100, 50);
        loginHeading.setFont(new Font("TimesRoman", Font.ITALIC, 20));

        status.setBounds(730, 150, 500, 50);

        emailLab.setBounds(670, 200, 200, 30);
        emailLab.setFont(new Font(null, Font.PLAIN, 16));
        email.setBounds(800, 200, 200, 30);

        passwordLab.setBounds(670, 250, 200, 30);
        passwordLab.setFont(new Font(null, Font.PLAIN, 16));
        password.setBounds(800, 250, 200, 30);

        resetBtn.setBounds(700, 300, 100, 30);

        loginBtn.setBounds(850, 300, 100, 30);

        registerPageBtn.setBounds(670, 370, 350, 30);

        forgetPass.setBounds(670, 440, 350, 30);

        resetBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                allClear();
            }
        });

        loginBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                HomePage h = null;
                try {
                    if (homePage()) {
                        dispose();
                        h = new HomePage(con, studentId);
                    }
                } catch (Exception error) {
                    status.setText(error.getMessage());
                }
                allClear();
            }
        });

        registerPageBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                RegisterPage rp = new RegisterPage(con);
            }
        });

        forgetPass.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                ForgetPassPage rp = new ForgetPassPage(con);
            }
        });

        panel.add(heading);
    }

    public void startSever() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/studentrusultmanagement";
        String username = "root";
        String password = "RiTUR@JKUM@R1105";
        con = DriverManager.getConnection(url, username, password);
    }

    public void allClear() {
        email.setText("");
        password.setText("");
    }

    public boolean homePage() throws Exception {
        status.setText("");
        String email = this.email.getText();
        char[] passwordChars = this.password.getPassword();
        String password = new String(passwordChars);
        if (email.isEmpty() || password.isEmpty()) {
            throw new Exception("Please fill all required fields!");
        }
        String q = "select * from student where email =? && password = ?;";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, email);
        ps.setString(2, password);
        ResultSet rs = ps.executeQuery();
        if (!rs.next())
            throw new Exception("Invalid Email or Password!");
        studentId = rs.getInt(1);
        return true;
    }

    public static void main(String[] ags) {
        LoginPage lp = new LoginPage();
    }
}
