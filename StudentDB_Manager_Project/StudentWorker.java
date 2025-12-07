import javax.swing.*;
import java.sql.*;

public class StudentWorker extends SwingWorker<Void, Void> {

    public static final int TASK_ADD = 1;
    public static final int TASK_VIEW = 2;
    public static final int TASK_SEARCH = 3;

    private int taskType;
    private StudentDBManager ui;

    public StudentWorker(int taskType, StudentDBManager ui) {
        this.taskType = taskType;
        this.ui = ui;
    }

    @Override
    protected Void doInBackground() {
        ui.statusArea.append("Processing...\n");

        try (Connection conn = DBConnection.getConnection()) {

            if (taskType == TASK_ADD) {
                String sql = "INSERT INTO students(first_name, last_name, age, email) VALUES (?, ?, ?, ?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, ui.txtFirst.getText());
                ps.setString(2, ui.txtLast.getText());
                ps.setInt(3, Integer.parseInt(ui.txtAge.getText()));
                ps.setString(4, ui.txtEmail.getText());
                ps.executeUpdate();
                ui.statusArea.append("Student Added Successfully!\n");
            }

            if (taskType == TASK_VIEW) {
                ui.loadTableData(conn);
                ui.statusArea.append("All Students Loaded!\n");
            }

            if (taskType == TASK_SEARCH) {
                int id = Integer.parseInt(ui.txtSearchID.getText());
                String sql = "SELECT * FROM students WHERE id=?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    ui.statusArea.append("Record Found: " + rs.getString("first_name") + "\n");
                } else {
                    ui.statusArea.append("No Record Found!\n");
                }
            }

        } catch (Exception e) {
            ui.statusArea.append("Error: " + e.getMessage() + "\n");
        }

        return null;
    }
}
