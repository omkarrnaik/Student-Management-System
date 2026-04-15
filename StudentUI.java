import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class StudentUI extends JFrame {

    // ── DAO ──────────────────────────────────
    private final StudentDAO dao = new StudentDAO();

    // ── Form fields ──────────────────────────
    private JTextField txtId, txtName, txtRollNo, txtCourse, txtMarks;

    // ── Table ────────────────────────────────
    private JTable          table;
    private DefaultTableModel tableModel;

    // ── Colour palette ───────────────────────
    private static final Color CLR_BG      = new Color(245, 247, 250);
    private static final Color CLR_PRIMARY = new Color(41,  128, 185);
    private static final Color CLR_SUCCESS = new Color(39,  174,  96);
    private static final Color CLR_DANGER  = new Color(192,  57,  43);
    private static final Color CLR_WARNING = new Color(243, 156,  18);
    private static final Color CLR_WHITE   = Color.WHITE;
    private static final Color CLR_HEADER  = new Color(44,  62,  80);

    // ─────────────────────────────────────────
    public StudentUI() {
        setTitle("🎓 Student Management System");
        setSize(950, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(CLR_BG);
        setLayout(new BorderLayout(10, 10));

        add(buildHeader(),  BorderLayout.NORTH);
        add(buildForm(),    BorderLayout.WEST);
        add(buildTable(),   BorderLayout.CENTER);
        add(buildButtons(), BorderLayout.SOUTH);

        loadTable();
        setVisible(true);
    }

    // ══════════════════════════════════════════
    // HEADER
    // ══════════════════════════════════════════
    private JPanel buildHeader() {
        JPanel panel = new JPanel();
        panel.setBackground(CLR_HEADER);
        panel.setPreferredSize(new Dimension(950, 60));
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 12));

        JLabel lbl = new JLabel("🎓  Student Management System");
        lbl.setForeground(CLR_WHITE);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 22));
        panel.add(lbl);
        return panel;
    }

    // ══════════════════════════════════════════
    // FORM (LEFT PANEL)
    // ══════════════════════════════════════════
    private JPanel buildForm() {
        JPanel outer = new JPanel(new BorderLayout());
        outer.setBackground(CLR_BG);
        outer.setBorder(new EmptyBorder(10, 10, 10, 5));
        outer.setPreferredSize(new Dimension(300, 560));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(CLR_WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            new EmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill      = GridBagConstraints.HORIZONTAL;
        gbc.insets    = new Insets(6, 4, 6, 4);
        gbc.gridwidth = 1;

        // ID (read-only)
        txtId     = styledField(true);
        txtName   = styledField(false);
        txtRollNo = styledField(false);
        txtCourse = styledField(false);
        txtMarks  = styledField(false);

        addFormRow(form, gbc, 0, "Student ID (auto):", txtId);
        addFormRow(form, gbc, 1, "Full Name *:",       txtName);
        addFormRow(form, gbc, 2, "Roll Number *:",     txtRollNo);
        addFormRow(form, gbc, 3, "Course *:",          txtCourse);
        addFormRow(form, gbc, 4, "Marks (0-100) *:",   txtMarks);

        outer.add(form, BorderLayout.CENTER);
        return outer;
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, int row, String labelText, JTextField field) {
        gbc.gridx = 0; gbc.gridy = row * 2;
        JLabel lbl = new JLabel(labelText);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(CLR_HEADER);
        panel.add(lbl, gbc);

        gbc.gridx = 0; gbc.gridy = row * 2 + 1;
        panel.add(field, gbc);
    }

    private JTextField styledField(boolean readOnly) {
        JTextField f = new JTextField();
        f.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        f.setPreferredSize(new Dimension(240, 34));
        f.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(180, 180, 180), 1, true),
            new EmptyBorder(4, 8, 4, 8)
        ));
        if (readOnly) {
            f.setEditable(false);
            f.setBackground(new Color(240, 240, 240));
            f.setForeground(new Color(120, 120, 120));
            f.setText("Auto-generated");
        }
        return f;
    }

    // ══════════════════════════════════════════
    // TABLE (CENTER PANEL)
    // ══════════════════════════════════════════
    private JScrollPane buildTable() {
        String[] cols = {"ID", "Name", "Roll No", "Course", "Marks"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(30);
        table.setGridColor(new Color(220, 220, 220));
        table.setSelectionBackground(new Color(174, 214, 241));
        table.setSelectionForeground(CLR_HEADER);
        table.setShowVerticalLines(false);

        // Header styling
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(CLR_HEADER);
        header.setForeground(CLR_WHITE);
        header.setPreferredSize(new Dimension(0, 38));

        // Column widths
        int[] widths = {50, 180, 100, 160, 70};
        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }

        // Center align all columns
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < cols.length; i++) table.getColumnModel().getColumn(i).setCellRenderer(center);

        // Row selection → populate form
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) populateForm();
        });

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createCompoundBorder(
            new EmptyBorder(10, 5, 10, 10),
            new LineBorder(new Color(200, 200, 200), 1)
        ));
        return scroll;
    }

    // ══════════════════════════════════════════
    // BUTTONS (BOTTOM)
    // ══════════════════════════════════════════
    private JPanel buildButtons() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        panel.setBackground(CLR_BG);
        panel.setBorder(new EmptyBorder(0, 0, 8, 0));

        panel.add(makeButton("➕  Add",    CLR_SUCCESS, e -> addStudent()));
        panel.add(makeButton("✏️  Update",  CLR_WARNING, e -> updateStudent()));
        panel.add(makeButton("🗑️  Delete",  CLR_DANGER,  e -> deleteStudent()));
        panel.add(makeButton("🔄  Refresh", CLR_PRIMARY, e -> loadTable()));
        panel.add(makeButton("🧹  Clear",   CLR_HEADER,  e -> clearForm()));

        return panel;
    }

    private JButton makeButton(String text, Color bg, ActionListener al) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(CLR_WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(130, 38));
        btn.addActionListener(al);

        // Hover effect
        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                btn.setBackground(bg.darker());
            }
            @Override public void mouseExited(MouseEvent e) {
                btn.setBackground(bg);
            }
        });
        return btn;
    }

    // ══════════════════════════════════════════
    // CRUD ACTIONS
    // ══════════════════════════════════════════

    // ── ADD ──────────────────────────────────
    private void addStudent() {
        if (!validateFields()) return;

        Student s = new Student(
            txtName.getText().trim(),
            txtRollNo.getText().trim(),
            txtCourse.getText().trim(),
            Integer.parseInt(txtMarks.getText().trim())
        );

        if (dao.addStudent(s)) {
            JOptionPane.showMessageDialog(this,
                "✅ Student added successfully!", "Success",
                JOptionPane.INFORMATION_MESSAGE);
            loadTable();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this,
                "❌ Failed to add student. Please try again.", "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // ── UPDATE ───────────────────────────────
    private void updateStudent() {
        if (txtId.getText().equals("Auto-generated") || txtId.getText().isBlank()) {
            JOptionPane.showMessageDialog(this,
                "⚠️ Please select a student from the table first.", "Warning",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!validateFields()) return;

        Student s = new Student(
            Integer.parseInt(txtId.getText().trim()),
            txtName.getText().trim(),
            txtRollNo.getText().trim(),
            txtCourse.getText().trim(),
            Integer.parseInt(txtMarks.getText().trim())
        );

        if (dao.updateStudent(s)) {
            JOptionPane.showMessageDialog(this,
                "✅ Student updated successfully!", "Success",
                JOptionPane.INFORMATION_MESSAGE);
            loadTable();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this,
                "❌ Failed to update student.", "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // ── DELETE ───────────────────────────────
    private void deleteStudent() {
        if (txtId.getText().equals("Auto-generated") || txtId.getText().isBlank()) {
            JOptionPane.showMessageDialog(this,
                "⚠️ Please select a student from the table first.", "Warning",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this student?", "Confirm Delete",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtId.getText().trim());
            if (dao.deleteStudent(id)) {
                JOptionPane.showMessageDialog(this,
                    "✅ Student deleted successfully!", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                loadTable();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this,
                    "❌ Failed to delete student.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ── LOAD TABLE ───────────────────────────
    private void loadTable() {
        tableModel.setRowCount(0);
        List<Student> students = dao.getAllStudents();
        for (Student s : students) {
            tableModel.addRow(new Object[]{
                s.getId(), s.getName(), s.getRollNo(), s.getCourse(), s.getMarks()
            });
        }
    }

    // ── POPULATE FORM FROM TABLE ROW ─────────
    private void populateForm() {
        int row = table.getSelectedRow();
        if (row < 0) return;

        txtId    .setText(tableModel.getValueAt(row, 0).toString());
        txtName  .setText(tableModel.getValueAt(row, 1).toString());
        txtRollNo.setText(tableModel.getValueAt(row, 2).toString());
        txtCourse.setText(tableModel.getValueAt(row, 3).toString());
        txtMarks .setText(tableModel.getValueAt(row, 4).toString());
    }

    // ── CLEAR FORM ───────────────────────────
    private void clearForm() {
        txtId    .setText("Auto-generated");
        txtName  .setText("");
        txtRollNo.setText("");
        txtCourse.setText("");
        txtMarks .setText("");
        table.clearSelection();
    }

    // ── VALIDATION ───────────────────────────
    private boolean validateFields() {
        String name   = txtName.getText().trim();
        String rollNo = txtRollNo.getText().trim();
        String course = txtCourse.getText().trim();
        String marks  = txtMarks.getText().trim();

        if (name.isEmpty() || rollNo.isEmpty() || course.isEmpty() || marks.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "⚠️ All fields (Name, Roll No, Course, Marks) are required!", "Validation Error",
                JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (name.length() > 100) {
            JOptionPane.showMessageDialog(this, "⚠️ Name must be ≤ 100 characters.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try {
            int m = Integer.parseInt(marks);
            if (m < 0 || m > 100) {
                JOptionPane.showMessageDialog(this, "⚠️ Marks must be between 0 and 100.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "⚠️ Marks must be a valid integer.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    // ══════════════════════════════════════════
    // MAIN
    // ══════════════════════════════════════════
    public static void main(String[] args) {
        // Use system look-and-feel for native rendering
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(StudentUI::new);
    }
}
