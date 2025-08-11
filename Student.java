package StudentResultManagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Arrays;

public class Student extends JFrame {

    private JPanel panel;
    private JLabel heading;
    private JLabel status;
    private JLabel studentHeading;
    private JTextField rollNo;
    private JLabel rollNoLab;
    private JLabel nameLab;
    private JTextField name;
    private JLabel emailLab;
    private JTextField email;
    private JLabel genderLab;
    private JComboBox gender;
    private JLabel dobLab;
    private JTextField dob;
    private JLabel mobileLab;
    private JTextField mobile;
    private JLabel addmissionLab;
    private JTextField addmission;
    private JLabel passwordLab;
    private JPasswordField password;
    private JLabel addressLab;
    private JTextArea address;
    private JButton saveBtn;
    private JButton updateBtn;
    private JButton deleteBtn;
    private JButton clearBtn;
    private JLabel sRollLab;
    private JTextField sRoll;
    private JButton searchBtn;
    private JTable table;
    private JScrollPane scrollPane;
    private Connection con;

    public Student(Connection con) {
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

        studentHeading.setBounds(700, 80, 300, 50);
        studentHeading.setFont(new Font("TimesRoman", Font.ITALIC, 20));

        status.setBounds(730, 150, 500, 50);

        rollNoLab.setBounds(50, 200, 200, 20);
        rollNoLab.setFont(new Font(null, Font.PLAIN, 16));
        rollNo.setBounds(150, 200, 200, 30);

        dobLab.setBounds(370, 200, 200, 20);
        dobLab.setFont(new Font(null, Font.PLAIN, 16));
        dob.setBounds(620, 200, 200, 30);

        nameLab.setBounds(50, 250, 200, 20);
        nameLab.setFont(new Font(null, Font.PLAIN, 16));
        name.setBounds(150, 250, 200, 30);

        mobileLab.setBounds(370, 250, 200, 20);
        mobileLab.setFont(new Font(null, Font.PLAIN, 16));
        mobile.setBounds(620, 250, 200, 30);

        emailLab.setBounds(50, 300, 200, 20);
        emailLab.setFont(new Font(null, Font.PLAIN, 16));
        email.setBounds(150, 300, 200, 30);

        addmissionLab.setBounds(370, 300, 250, 20);
        addmissionLab.setFont(new Font(null, Font.PLAIN, 16));
        addmission.setBounds(620, 300, 200, 30);

        genderLab.setBounds(50, 350, 200, 20);
        genderLab.setFont(new Font(null, Font.PLAIN, 16));
        String[] genderOption = {"Male", "Female", "Other"};
        gender = new JComboBox(genderOption);
        gender.setBounds(150, 350, 200, 30);
        gender.setSelectedItem("Male");

        passwordLab.setBounds(370, 350, 250, 20);
        passwordLab.setFont(new Font(null, Font.PLAIN, 16));
        password.setBounds(620, 350, 200, 30);

        addressLab.setBounds(50, 430, 250, 20);
        addressLab.setFont(new Font(null, Font.PLAIN, 16));
        address.setBounds(150, 430, 600, 100);

        saveBtn.setBounds(50, 600, 150, 30);
        updateBtn.setBounds(250, 600, 150, 30);
        deleteBtn.setBounds(450, 600, 150, 30);
        clearBtn.setBounds(650, 600, 150, 30);

        sRollLab.setBounds(1000, 200, 200, 20);
        sRollLab.setFont(new Font(null, Font.PLAIN, 16));
        sRoll.setBounds(1100, 200, 200, 30);

        searchBtn.setBounds(1350, 200, 100, 30);

        table.setBounds(840, 250, 680, 400);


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
        panel.add(gender);
        readAllData();
    }

    public void saveData() throws Exception {
        String fullName = this.name.getText();
        String rollNo = this.rollNo.getText();
        String email = this.email.getText();
        String password = this.password.getText();
        String mobile = this.mobile.getText();
        String address = this.address.getText();
        String dob = this.dob.getText();
        String gender = this.gender.getSelectedItem().toString();
        String addmissionDate = this.addmission.getText();
        if (fullName.isEmpty() || rollNo.isEmpty() || email.isEmpty() || password.isEmpty() || mobile.isEmpty() || address.isEmpty() || dob.isEmpty() || gender.isEmpty())
            throw new Exception("Please fill all required fields!");
        String q = "insert into student (fullName,rollNo,email,password,mobile,address,DOB,gender,addmission_Date) values (?,?,?,?,?,?,?,?,?);";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, fullName);
        ps.setString(2, rollNo);
        ps.setString(3, email);
        ps.setString(4, password);
        ps.setString(5, mobile);
        ps.setString(6, address);
        ps.setString(7, dob);
        ps.setString(8, gender);
        ps.setString(9, addmissionDate);
        int rowsAffected = ps.executeUpdate();
        allClear();
        if (rowsAffected == 0)
            throw new Exception("Opp's Something went wrong!");
        throw new Exception("Save Successful!");
    }

    public void updateData() throws Exception {
        String fullName = this.name.getText();
        String rollNo = this.rollNo.getText();
        String email = this.email.getText();
        String password = this.password.getText();
        String mobile = this.mobile.getText();
        String address = this.address.getText();
        String dob = this.dob.getText();
        String gender = this.gender.getSelectedItem().toString();
        String addmissionDate = this.addmission.getText();
        if (fullName.isEmpty() || rollNo.isEmpty() || email.isEmpty() || password.isEmpty() || mobile.isEmpty() || address.isEmpty() || dob.isEmpty() || gender.isEmpty())
            throw new Exception("Please fill all required fields!");
        String q = "update student set fullName=? ,email =?, password=?, mobile=?,address=?,DOB=?,gender=?,addmission_Date=? where rollNo=?;";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, fullName);
        ps.setString(2, email);
        ps.setString(3, password);
        ps.setString(4, mobile);
        ps.setString(5, address);
        ps.setString(6, dob);
        ps.setString(7, gender);
        ps.setString(8, addmissionDate);
        ps.setString(9, rollNo);
        int rowsAffected = ps.executeUpdate();
        allClear();
        if (rowsAffected == 0)
            throw new Exception("Opp's Something went wrong!");
        throw new Exception("Update Successful!");
    }

    public void deleteData() throws Exception {
        String rollNo = this.rollNo.getText();
        String q = "delete from student where rollNo = ?;";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, rollNo);
        int rowsAffected = ps.executeUpdate();
        allClear();
        if (rowsAffected == 0)
            throw new Exception("Opp's Something went wrong!");
        throw new Exception("Delete Successful!");
    }

    public void allClear() {
        name.setText("");
        rollNo.setText("");
        email.setText("");
        password.setText("");
        mobile.setText("");
        address.setText("");
        dob.setText("");
        addmission.setText("");
        readAllData();
    }

    public void readAllData() {
        try {
            String q = "select * from student;";
            PreparedStatement ps = con.prepareStatement(q);
            ResultSet rs = ps.executeQuery();
            showData(rs);
        } catch (Exception e) {
        }
    }

    public void searchData() {
        try {
            String q = "select * from student where rollNo = ?;";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, sRoll.getText());
            ResultSet rs = ps.executeQuery();
            showData(rs);
        } catch (Exception e) {
        }
    }

    public void showData(ResultSet rs) {
        String[] columnName = {"FullName", "Roll No.", "Email","Mobile", "Address", "DOB", "Gender", "Addmission"};
        String[][] datas = new String[2][8];
        try {
            int size = 0;
            for (int i = 0; rs.next(); i++) {
                size++;
                if (size == datas.length) {
                    datas = Arrays.copyOf(datas, datas.length * 2);
                    for (int j = size; j < datas.length; j++) {
                        datas[j] = new String[8];
                    }
                }
                datas[i][0] = rs.getString(2);
                datas[i][1] = rs.getString(3);
                datas[i][2] = rs.getString(4);
                datas[i][3] = rs.getString(6);
                datas[i][4] = rs.getString(7);
                datas[i][5] = rs.getString(8);
                datas[i][6] = rs.getString(9);
                datas[i][7] = rs.getString(10);
            }
        } catch (Exception e) {
        }

        DefaultTableModel model = new DefaultTableModel(datas, columnName);
        table.setModel(model);
        scrollPane.setViewportView(table);
        scrollPane.setBounds(840, 250, 680, 400);
        panel.add(scrollPane);
    }

    public static void main(String[] args) {
        Student s = new Student(null);
    }
}
