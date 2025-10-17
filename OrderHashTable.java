package lab3;
import java.util.LinkedList;

public class OrderHashTable {
    private LinkedList<OrderEntry>[] table;
    private int size;
    
    // Конструктор
    public OrderHashTable() {
        table = new LinkedList[16];
        size = 0;
    }
    
    private class OrderEntry {
        int orderNumber;
        Order order;
        
        OrderEntry(int orderNumber, Order order) {
            this.orderNumber = orderNumber;
            this.order = order;
        }
    }
    
    private int hash(int orderNumber) {
        return Math.abs(orderNumber) % table.length;
    }
    
    public void addOrder(int orderNumber, Order order) {
        int index = hash(orderNumber);
        
        if (table[index] == null) {
            table[index] = new LinkedList<>();
        }
        
        for (OrderEntry entry : table[index]) {
            if (entry.orderNumber == orderNumber) {
                entry.order = order;
                return;
            }
        }
        
        table[index].add(new OrderEntry(orderNumber, order));
        size++;
    }
    
    public Order findOrder(int orderNumber) {
        int index = hash(orderNumber);
        
        if (table[index] == null) {
            return null;
        }
        
        for (OrderEntry entry : table[index]) {
            if (entry.orderNumber == orderNumber) {
                return entry.order;
            }
        }
        
        return null;
    }
    
    public Order removeOrder(int orderNumber) {
        int index = hash(orderNumber);
        
        if (table[index] == null) {
            return null;
        }
        
        for (OrderEntry entry : table[index]) {
            if (entry.orderNumber == orderNumber) {
                Order removedOrder = entry.order;
                table[index].remove(entry);
                size--;
                return removedOrder;
            }
        }
        
        return null;
    }
    
    public boolean updateOrderStatus(int orderNumber, String newStatus) {
        Order order = findOrder(orderNumber);
        
        if (order != null) {
            order.setStatus(newStatus);
            return true;
        }
        
        return false;
    }
    
    public int getSize() { return size; }
    public boolean isEmpty() { return size == 0; }
}