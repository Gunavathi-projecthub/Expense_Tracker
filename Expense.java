 public class Expense {
    private int id;
    private String title;
    private double amount;
    private String date;
    public Expense(int id, String title, double amount, String date) {
        this.id = id;
        this.title = title;
        this.amount = amount;
        this.date = date;
    }
    public Expense(String title, double amount, String date){
       this(-1, title, amount, date);
    }
    public int getId() { return id; }
    public String getTitle() { return title; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }
    @Override
    public String toString() {
        return id + " | " + title + " | " + amount + " | " + date;
    }
 }