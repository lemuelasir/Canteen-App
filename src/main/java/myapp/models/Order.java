package myapp.models;

public class Order {
    private int id;
    private int userId;
    private String items;
    private double total;
    
    public Order(int userId, String items, double total) {
        this.userId = userId;
        this.items = items;
        this.total = total;
    }
    
    public int getId() {
        return id;
    }
    
    public int getUserId() {
        return userId;
    }
    
    public String getItems() {
        return items;
    }
    
    public double getTotal() {
        return total;
    }
}