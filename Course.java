package StudentResultManagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.Arrays;

public class Course extends JFrame {
    private JPanel panel;
    private JLabel heading;
    private JLabel courseNameLab;
    private JTextField courceName;
    private JLabel durationLab;
    private JTextField duration;
    private JTextField charges;
    private JLabel chargsLab;
    private JLabel descriptionLab;
    private JTextArea description;
    private JLabel courseHeading;
    private JLabel status;
    private JButton saveBtn;
    private JButton updateBtn;
    private JButton deleteBtn;
    private JButton clearBtn;
    private JLabel sCourseNameLab;
    private JTextField sCourseName;
    private JButton searchBtn;
    private JTable table;
    private JLabel courseIdLab;
    private JTextField courseid;
    private JScrollPane scrollPane;
    private JTextField course;
    private Connection con;

    public Course(Connection con) {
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

        courseHeading.setBounds(700, 80, 300, 50);
        courseHeading.setFont(new Font("TimesRoman", Font.ITALIC, 20));

        status.setBounds(730, 150, 500, 50);

        courseIdLab.setBounds(50, 150, 200, 20);
        courseIdLab.setFont(new Font(null, Font.PLAIN, 16));
        courseid.setBounds(250, 150, 200, 30);

        courseNameLab.setBounds(50, 200, 200, 20);
        courseNameLab.setFont(new Font(null, Font.PLAIN, 16));
        courceName.setBounds(250, 200, 200, 30);

        durationLab.setBounds(50, 250, 200, 20);
        durationLab.setFont(new Font(null, Font.PLAIN, 16));
        duration.setBounds(250, 250, 200, 30);

        chargsLab.setBounds(50, 300, 200, 20);
        chargsLab.setFont(new Font(null, Font.PLAIN, 16));
        charges.setBounds(250, 300, 200, 30);

        descriptionLab.setBounds(50, 350, 200, 20);
        descriptionLab.setFont(new Font(null, Font.PLAIN, 16));
        description.setBounds(250, 350, 300, 200);

        saveBtn.setBounds(50, 600, 100, 30);
        updateBtn.setBounds(190, 600, 100, 30);
        deleteBtn.setBounds(330, 600, 100, 30);
        clearBtn.setBounds(450, 600, 100, 30);

        sCourseNameLab.setBounds(800, 200, 200, 20);
        sCourseNameLab.setFont(new Font(null, Font.PLAIN, 16));
        sCourseName.setBounds(950, 200, 200, 30);

        searchBtn.setBounds(1200, 200, 100, 30);

        table.setBounds(800, 250, 500, 400);

        saveBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    saveData();
                } catch (Exception error) {
                    status.setText(error.getMessage());
                }
            }
        });

        updateBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    updateData();
                } catch (Exception error) {
                    status.setText(error.getMessage());
                }
            }
        });

        deleteBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    deleteData();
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
                    searchData();
                } catch (Exception error) {
                    status.setText(error.getMessage());
                }
            }
        });

        panel.add(heading);
        readAllData();
    }

    public void saveData() throws Exception {
        String courseName = this.courceName.getText();
        String duration = this.duration.getText();
        String charge = this.charges.getText();
        String description = this.description.getText();
        String q = "insert into course (courseName,duration,charge,description) values (?,?,?,?);";
        if (courseName.isEmpty() || duration.isEmpty() || charge.isEmpty() || description.isEmpty())
            throw new Exception("Please fill all required fields!");
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, courseName);
        ps.setString(2, duration);
        ps.setString(3, charge);
        ps.setString(4, description);
        int rowsAffected = ps.executeUpdate();
        allClear();
        if (rowsAffected == 0)
            throw new Exception("Opp's Something went wrong!");
        throw new Exception("Save Successful!");
    }

    public void updateData() throws Exception {
        int courseId = Integer.parseInt(this.courseid.getText());
        String courseName = this.courceName.getText();
        String duration = this.duration.getText();
        String charge = this.charges.getText();
        String description = this.description.getText();
        if (courseName.isEmpty() || duration.isEmpty() || charge.isEmpty() || description.isEmpty())
            throw new Exception("Please fill all required fields!");
        String q = "update course set courseName=? ,duration =?, charge=?, description=? where courseId=?";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, courseName);
        ps.setString(2, duration);
        ps.setString(3, charge);
        ps.setString(4, description);
        ps.setInt(5, courseId);
        int rowsAffected = ps.executeUpdate();
        allClear();
        if (rowsAffected == 0)
            throw new Exception("Opp's Something went wrong!");
        throw new Exception("Update Successful!");
    }

    public void deleteData() throws Exception {
        int courseId = Integer.parseInt(this.courseid.getText());
        String q = "delete from course where courseId = ?;";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setInt(1, courseId);
        int rowsAffected = ps.executeUpdate();
        allClear();
        if (rowsAffected == 0)
            throw new Exception("Opp's Something went wrong!");
        throw new Exception("Delete Successful!");
    }

    public void allClear() {
        courseid.setText("");
        courceName.setText("");
        duration.setText("");
        charges.setText("");
        description.setText("");
        readAllData();
    }

    public void readAllData() {
        try {
            String q = "select * from course;";
            PreparedStatement ps = con.prepareStatement(q);
            ResultSet rs = ps.executeQuery();
            showData(rs);
        } catch (Exception e) {
        }
    }

    public void searchData() {
        try {
            String q = "select * from course where courseName = ?;";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, sCourseName.getText());
            ResultSet rs = ps.executeQuery();
            showData(rs);
        } catch (Exception e) {
        }
    }

    public void showData(ResultSet rs) {
        String[] columnName = {"Course ID", "CourseName", "Duration", "Charge", "Description"};
        String[][] datas = new String[2][5];
        try {
            int size = 0;
            for (int i = 0; rs.next(); i++) {
                size++;
                if (size == datas.length) {
                    datas = Arrays.copyOf(datas, datas.length * 2);
                    for (int j = size; j < datas.length; j++) {
                        datas[j] = new String[5];
                    }
                }
                datas[i][0] = String.valueOf(rs.getInt(1));
                datas[i][1] = rs.getString(2);
                datas[i][2] = rs.getString(3);
                datas[i][3] = rs.getString(4);
                datas[i][4] = rs.getString(5);
            }
        } catch (Exception e) {
        }

        DefaultTableModel model = new DefaultTableModel(datas, columnName);
        table.setModel(model);
        scrollPane.setViewportView(table);
        scrollPane.setBounds(800, 250, 500, 400);
        panel.add(scrollPane);
    }

    public static void main(String[] args) {
        Course c = new Course(null);
    }

}
