import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class StudentDBManager extends JFrame {

    JTextField txtFirst, txtLast, txtAge, txtEmail, txtSearchID;
    JTextArea statusArea;
    JTable table;

    public StudentDBManager() {
        setTitle("StudentDB Manager");
        setSize(800, 600);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lbl1 = new JLabel("First Name:");
        lbl1.setBounds(20, 20, 100, 30);
        add(lbl1);

        txtFirst = new JTextField();
        txtFirst.setBounds(120, 20, 150, 30);
        add(txtFirst);

        JLabel lbl2 = new JLabel("Last Name:");
        lbl2.setBounds(20, 60, 100, 30);
        add(lbl2);

        txtLast = new JTextField();
        txtLast.setBounds(120, 60, 150, 30);
        add(txtLast);

        JLabel lbl3 = new JLabel("Age:");
        lbl3.setBounds(20, 100, 100, 30);
        add(lbl3);

        txtAge = new JTextField();
        txtAge.setBounds(120, 100, 150, 30);
        add(txtAge);

        JLabel lbl4 = new JLabel("Email:");
        lbl4.setBounds(20, 140, 100, 30);
        add(lbl4);

        txtEmail = new JTextField();
        txtEmail.setBounds(120, 140, 200, 30);
        add(txtEmail);

        JButton btnAdd = new JButton("Add Student");
        btnAdd.setBounds(350, 20, 150, 30);
        btnAdd.addActionListener(e -> new StudentWorker(StudentWorker.TASK_ADD, this).execute());
        add(btnAdd);

        JButton btnView = new JButton("View Students");
        btnView.setBounds(350, 60, 150, 30);
        btnView.addActionListener(e -> new StudentWorker(StudentWorker.TASK_VIEW, this).execute());
        add(btnView);

        JLabel lblID = new JLabel("ID:");
        lblID.setBounds(350, 100, 40, 30);
        add(lblID);

        txtSearchID = new JTextField();
        txtSearchID.setBounds(380, 100, 80, 30);
        add(txtSearchID);

        JButton btnSearch = new JButton("Search");
        btnSearch.setBounds(470, 100, 100, 30);
        btnSearch.addActionListener(e -> new StudentWorker(StudentWorker.TASK_SEARCH, this).execute());
        add(btnSearch);

        table = new JTable();
        JScrollPane sp1 = new JScrollPane(table);
        sp1.setBounds(20, 200, 740, 200);
        add(sp1);

        statusArea = new JTextArea();
        JScrollPane sp2 = new JScrollPane(statusArea);
        sp2.setBounds(20, 420, 740, 120);
        add(sp2);

        setVisible(true);
    }

    public void loadTableData(Connection conn) {
        try {
            String sql = "SELECT * FROM students";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            String[] cols = {"ID", "First Name", "Last Name", "Age", "Email"};
            DefaultTableModel model = new DefaultTableModel(cols, 0);

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getInt("age"),
                        rs.getString("email")
                });
            }

            table.setModel(model);

        } catch (Exception e) {
            statusArea.append("Table Load Error: " + e.getMessage() + "\n");
        }
    }

    public static void main(String[] args) {
        new StudentDBManager();
    }
}
