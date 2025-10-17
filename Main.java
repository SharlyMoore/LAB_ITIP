import java.util.Arrays;
import java.util.Date;

public class Main {
    public static void main(String[] args) {

        OrderHashTable orderTable = new OrderHashTable();
        

        Order order1 = new Order(
            new Date(), 
            Arrays.asList("Телефон", "Чехол"), 
            "Обрабатывается"
        );
        
        Order order2 = new Order(
            new Date(), 
            Arrays.asList("Ноутбук", "Мышка"), 
            "Доставляется"
        );
        
        Order order3 = new Order(
            new Date(), 
            Arrays.asList("Книга", "Ручка"), 
            "Выполнен"
        );
        
        orderTable.addOrder(1001, order1);
        orderTable.addOrder(1002, order2);
        orderTable.addOrder(1003, order3);
        
        System.out.println("Всего заказов: " + orderTable.getSize());
        
        Order found = orderTable.findOrder(1002);
        System.out.println("Найден заказ: " + found);
        
        orderTable.updateOrderStatus(1001, "Доставляется");
        
        Order updated = orderTable.findOrder(1001);
        System.out.println("После изменения: " + updated);
        
        Order removed = orderTable.removeOrder(1003);
        System.out.println("Удалён: " + removed);
        System.out.println("Осталось заказов: " + orderTable.getSize());
    }
}
