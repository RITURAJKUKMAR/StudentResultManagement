package StudentResultManagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class HomePage extends JFrame {
    private JPanel panel;
    private JLabel heading;
    private JPanel box;
    private JLabel menuLab;
    private JButton courseBtn;
    private JButton exitBtn;
    private JButton studentResultBtn;
    private JButton resultBtn;
    private JButton studentBtn;
    private JButton logoutBtn;
    private JButton totalResultBtn;
    private JButton totalStudentBtn;
    private JButton totalCourseBtn;
    private JLabel userName;
    private JLabel imgLab;
    private String fullName;
    private int studentId;
    private Connection con;

    public HomePage(Connection con, int studentId) {
        this.con = con;
        this.studentId = studentId;
        getUsername();
        userName.setText("Welcome " + fullName + ", to your home page.");
        initComponenets();
        setContentPane(panel);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void getUsername() {
        try {
            String q = "select * from student where studentId =?;";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            rs.next();
            fullName = rs.getString(2);
        } catch (Exception e) {
        }
    }

    public void initComponenets() {
        panel.setLayout(null);

        heading.setBounds(0, 5, 1550, 50);
        heading.setFont(new Font("TimesRoman", Font.BOLD, 20));
        heading.setOpaque(true);

        box.setLayout(null);
        box.setBounds(50, 70, 1400, 80);

        menuLab.setBounds(10, 10, 50, 20);
        menuLab.setFont(new Font("Arial", Font.BOLD, 18));

        courseBtn.setBounds(20, 40, 200, 30);
        studentBtn.setBounds(240, 40, 200, 30);
        resultBtn.setBounds(480, 40, 200, 30);
        studentResultBtn.setBounds(720, 40, 200, 30);
        logoutBtn.setBounds(950, 40, 200, 30);
        exitBtn.setBounds(1180, 40, 200, 30);

        userName.setBounds(550, 180, 1000, 30);
        userName.setFont(new Font("Arial", Font.BOLD, 24));

        ImageIcon icon = new ImageIcon("src/resources/result.jpeg");
        Image image = icon.getImage().getScaledInstance(1400, 500, Image.SCALE_SMOOTH);
        imgLab = new JLabel(new ImageIcon(image));
        imgLab.setBounds(50, 200, 1400, 550);

        totalStudentBtn.setBounds(50, 750, 200, 60);
        totalCourseBtn.setBounds(300, 750, 200, 60);
        totalResultBtn.setBounds(550, 750, 200, 60);

        courseBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Course c = new Course(con);
            }
        });

        studentBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Student s = new Student(con);
            }
        });

        resultBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Result r = new Result(con);
            }
        });

        studentResultBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ShowResult sr = new ShowResult(con);
            }
        });

        logoutBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                LoginPage l = new LoginPage();
            }
        });

        exitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        panel.add(imgLab);
        panel.add(heading);
    }

    public static void main(String[] args) {
        HomePage hp = new HomePage(null, 1);
    }
}
