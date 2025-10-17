import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order {
    private Date orderDate;          
    private List<String> products;   
    private String status;      

    public Order(Date orderDate, List<String> products, String status) {
        this.orderDate = orderDate;
        this.products = new ArrayList<>(products);
        this.status = status;
    }
    
    public Date getOrderDate() { return orderDate; }
    public List<String> getProducts() { return products; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return "Заказ {дата=" + orderDate + ", товары=" + products + ", статус='" + status + "'}";
    }
}
