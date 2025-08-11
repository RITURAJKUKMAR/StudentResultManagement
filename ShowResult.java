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

public class ShowResult extends JFrame {
    private JPanel panel;
    private JLabel heading;
    private JLabel showResultHeading;
    private JLabel status;
    private JLabel rollNoLab;
    private JTextField rollNo;
    private JButton searchBtn;
    private JTable table;
    private JScrollPane scrollPane;
    private Connection con;

    public ShowResult(Connection con) {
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

        showResultHeading.setBounds(700, 80, 300, 50);
        showResultHeading.setFont(new Font("TimesRoman", Font.ITALIC, 20));

        status.setBounds(730, 150, 500, 50);

        rollNoLab.setBounds(500, 200, 200, 20);
        rollNoLab.setFont(new Font(null, Font.PLAIN, 16));
        rollNo.setBounds(600, 200, 250, 30);
        searchBtn.setBounds(900, 200, 150, 30);

        table.setBounds(50, 300, 1400, 500);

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
    }

    public void searchData() throws Exception {
        String q = "select * from result where rollNo = ?;";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, rollNo.getText());
        ResultSet rs = ps.executeQuery();
        showData(rs);
    }

    public void showData(ResultSet rs) throws Exception {
        String q = "select * from student where rollNo = ?;";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, rollNo.getText());
        ResultSet s = ps.executeQuery();
        s.next();

        String[] columnName = {"Result ID", "Roll No.", "Full Name", "Course Name", "Obtain Marks", "Full Marks", "Percentage"};
        String[][] datas = new String[2][7];
        try {
            int size = 0;
            for (int i = 0; rs.next(); i++) {
                size++;
                if (size == datas.length) {
                    datas = Arrays.copyOf(datas, datas.length * 2);
                    for (int j = size; j < datas.length; j++) {
                        datas[j] = new String[7];
                    }
                }
                datas[i][0] = "" + rs.getInt(1);
                datas[i][1] = rs.getString(2);
                datas[i][2] = s.getString(2);
                datas[i][3] = rs.getString(3);
                datas[i][4] = rs.getString(4);
                datas[i][5] = rs.getString(5);
                datas[i][6] = rs.getString(6);
            }
        } catch (Exception e) {
        }

        DefaultTableModel model = new DefaultTableModel(datas, columnName);
        table.setModel(model);
        scrollPane.setViewportView(table);
        scrollPane.setBounds(50, 300, 1400, 500);
        panel.add(scrollPane);
    }

    public static void main(String[] args) {
        ShowResult sr = new ShowResult(null);
    }
}
