package ui;

import dao.StudentDAO;
import model.Student;
import util.Validator;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

/** Screen to search students by ID, Name or Course. */
public class SearchPanel extends JPanel {

    private JComboBox<String> cmbSearchBy;
    private JTextField txtKeyword;
    private JLabel lblMessage;
    private DefaultTableModel tableModel;
    private StudentDAO dao = new StudentDAO();

    public SearchPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ---------- search bar ----------
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        bar.setBorder(BorderFactory.createTitledBorder("Search Student"));
        cmbSearchBy = new JComboBox<>(new String[]{"Student ID", "Name", "Course"});
        txtKeyword = new JTextField(20);
        JButton btnSearch = new JButton("Search");
        JButton btnShowAll = new JButton("Show All");
        bar.add(new JLabel("Search by:"));
        bar.add(cmbSearchBy);
        bar.add(txtKeyword);
        bar.add(btnSearch);
        bar.add(btnShowAll);

        lblMessage = new JLabel(" ");
        lblMessage.setFont(new Font("Arial", Font.BOLD, 13));

        JPanel top = new JPanel(new BorderLayout());
        top.add(bar, BorderLayout.CENTER);
        top.add(lblMessage, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);

        // ---------- result table ----------
        String[] columns = {"ID", "Name", "Email", "Course", "Phone", "Enrollment Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ---------- events ----------
        btnSearch.addActionListener(e -> doSearch());
        btnShowAll.addActionListener(e -> showAll());
        txtKeyword.addActionListener(e -> doSearch()); // Enter key
    }

    private void doSearch() {
        String searchBy = (String) cmbSearchBy.getSelectedItem();
        String keyword = txtKeyword.getText().trim();

        if (Validator.isEmpty(keyword)) {
            JOptionPane.showMessageDialog(this, "Please enter something to search.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            List<Student> result = dao.searchStudents(searchBy, keyword);
            fillTable(result);
            if (result.isEmpty()) {
                lblMessage.setForeground(Color.RED);
                lblMessage.setText("No records found.");
                JOptionPane.showMessageDialog(this, "No records found.", "Search Result",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                lblMessage.setForeground(new Color(0, 120, 0));
                lblMessage.setText(result.size() + " record(s) found.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Student ID must be a number.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showAll() {
        try {
            List<Student> all = dao.getAllStudents();
            fillTable(all);
            lblMessage.setForeground(new Color(0, 120, 0));
            lblMessage.setText(all.size() + " record(s) found.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void fillTable(List<Student> list) {
        tableModel.setRowCount(0);
        for (Student s : list) {
            tableModel.addRow(new Object[]{s.getStudentId(), s.getName(), s.getEmail(),
                    s.getCourse(), s.getPhone(), s.getEnrollmentDate()});
        }
    }
}
