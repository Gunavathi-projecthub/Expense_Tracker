 public class Main {
    public static void main(String[] args) {
        DBHelper.createTable();
        javax.swing.SwingUtilities.invokeLater(() -> {
            new ExpenseTrackerUI().setVisible(true);
        });
    }
 }
