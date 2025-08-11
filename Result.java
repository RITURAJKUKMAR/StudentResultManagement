package StudentResultManagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Array;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class Result extends JFrame {
    private JPanel panel;
    private JLabel heading;
    private JLabel resultHeading;
    private JLabel status;
    private JTextField rollNo;
    private JButton searchBtn;
    private JLabel rollLab;
    private JLabel nameLab;
    private JLabel courseLab;
    private JTextField fullName;
    private JLabel obtaionedLab;
    private JTextField obtained;
    private JLabel fullMarksLab;
    private JTextField fullMarks;
    private JButton submitBtn;
    private JButton clearBtn;
    private JLabel imgLab;
    private JComboBox course;
    private Connection con;

    public Result(Connection con) {
        this.con = con;
        initComponents();
        setContentPane(panel);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
    }

    public void initComponents() {
        panel.setLayout(null);

        heading.setBounds(0, 5, 1550, 50);
        heading.setFont(new Font("TimesRoman", Font.BOLD, 20));
        heading.setOpaque(true);

        resultHeading.setBounds(700, 80, 300, 50);
        resultHeading.setFont(new Font("TimesRoman", Font.ITALIC, 20));

        status.setBounds(730, 150, 500, 50);

        rollLab.setBounds(100, 200, 200, 20);
        rollLab.setFont(new Font(null, Font.PLAIN, 16));
        rollNo.setBounds(250, 200, 200, 30);
        searchBtn.setBounds(455, 200, 150, 30);

        nameLab.setBounds(100, 250, 200, 20);
        nameLab.setFont(new Font(null, Font.PLAIN, 16));
        fullName.setBounds(250, 250, 250, 30);

        courseLab.setBounds(100, 300, 200, 20);
        courseLab.setFont(new Font(null, Font.PLAIN, 16));
        try {
            readCourses();
        } catch (Exception e) {
            status.setText(e.getMessage());
        }
        course.setBounds(250, 300, 250, 30);

        obtaionedLab.setBounds(100, 350, 200, 20);
        obtaionedLab.setFont(new Font(null, Font.PLAIN, 16));
        obtained.setBounds(250, 350, 250, 30);

        fullMarksLab.setBounds(100, 400, 200, 20);
        fullMarksLab.setFont(new Font(null, Font.PLAIN, 16));
        fullMarks.setBounds(250, 400, 250, 30);

        clearBtn.setBounds(100, 500, 200, 30);
        submitBtn.setBounds(330, 500, 200, 30);


        ImageIcon icon = new ImageIcon("src/resources/addResult.png");
        Image image = icon.getImage().getScaledInstance(800, 600, Image.SCALE_SMOOTH);
        imgLab = new JLabel(new ImageIcon(image));
        imgLab.setBounds(700, 200, 800, 600);


        submitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    saveData();
                } catch (Exception error) {
                    status.setText(error.getMessage());
                }
            }
        });

        clearBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                allClear();
            }
        });

        searchBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    searchStudent();
                } catch (Exception error) {
                    status.setText(error.getMessage());
                }
            }
        });

        panel.add(heading);
        panel.add(imgLab);
        panel.add(course);
    }

    public void searchStudent() throws Exception {
        String rollNo = this.rollNo.getText();
        if (rollNo.isEmpty())
            throw new Exception("Please fill Roll No. field!");
        String q = "select * from student where rollNo=?;";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, rollNo);
        ResultSet rs = ps.executeQuery();
        rs.next();
        fullName.setText(rs.getString(2));

    }

    public void saveData() throws Exception {
        String rollNo = this.rollNo.getText();
        String courseName = this.course.getSelectedItem().toString();
        double obtained = Double.parseDouble(this.obtained.getText());
        double fullMarks = Double.parseDouble(this.fullMarks.getText());
        double persentage = (obtained * 100) / fullMarks;
        if (rollNo.isEmpty() || courseName.isEmpty())
            throw new Exception("Please fill all required fields!");
        String q = "insert into result (rollNo,courseName,obtaionedMark,fullMark,persentage) values (?,?,?,?,?);";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, rollNo);
        ps.setString(2, courseName);
        ps.setDouble(3, obtained);
        ps.setDouble(4, fullMarks);
        ps.setDouble(5, persentage);
        int rowsAffected = ps.executeUpdate();
        allClear();
        if (rowsAffected == 0)
            throw new Exception("Opp's Something went wrong!");
        throw new Exception("Save Successful!");
    }

    public void allClear() {
        rollNo.setText("");
        fullName.setText("");
        obtained.setText("");
        fullMarks.setText("");
    }

    public void readCourses() throws Exception {
        ArrayList<String> courses = new ArrayList<>();
        String q = "select * from course;";
        PreparedStatement ps = con.prepareStatement(q);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            courses.add(rs.getInt(1) + ". " + rs.getString(2));
        }
        String[] courseOption = new String[courses.size()];
        for (int i = 0; i < courses.size(); i++)
            courseOption[i] = courses.get(i);
        course = new JComboBox(courseOption);
    }


    public static void main(String[] args) {
        Result r = new Result(null);
    }

}
