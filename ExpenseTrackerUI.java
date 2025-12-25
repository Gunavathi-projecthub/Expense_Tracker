 import javax.swing.*;
 import java.awt.*;
 import java.awt.event.*;
 import java.util.List;
 public class ExpenseTrackerUI extends JFrame {
    private JTextField titleField, amountField, dateField;
    private JTextArea displayArea;
    private ExpenseDAO dao = new ExpenseDAO();
    public ExpenseTrackerUI() {
        setTitle("Expense Tracker");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        titleField = new JTextField(10);
        amountField = new JTextField(5);
        dateField = new JTextField(8);
        JButton addBtn = new JButton("Add Expense");
        JButton showBtn = new JButton("Show All");
        JButton deleteBtn = new JButton("Delete by ID");
        displayArea = new JTextArea(15, 40);
        add(new JLabel("Title:")); add(titleField);
        add(new JLabel("Amount:")); add(amountField);
        add(new JLabel("Date(YYYY-MM-DD):")); add(dateField);
        add(addBtn); add(showBtn); add(deleteBtn);
        add(new JScrollPane(displayArea));
        addBtn.addActionListener(e -> addExpense());
        showBtn.addActionListener(e -> showExpenses());
        deleteBtn.addActionListener(e -> deleteExpense());
    }
    private void addExpense() {
        String title = titleField.getText();
        double amount = Double.parseDouble(amountField.getText());
        String date = dateField.getText();
        dao.addExpense(new Expense(title, amount, date));
        JOptionPane.showMessageDialog(this, "Expense added!");
    }
    private void showExpenses() {
        List<Expense> list = dao.getAllExpenses();
        displayArea.setText("");
        for (Expense exp : list) {
            displayArea.append(exp.toString() + "\n");
        }
    }
    private void deleteExpense() {
        String idStr = JOptionPane.showInputDialog(this, "Enter ID to delete:");
        if (idStr != null) {
            int id = Integer.parseInt(idStr);
            dao.deleteExpense(id);
            JOptionPane.showMessageDialog(this, "Expense deleted!");
        }
    }
 }