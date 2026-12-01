import java.util.ArrayList;

public class OrderManager
{
    private ArrayList<Order> orders = new ArrayList<>();

    public boolean addOrder(Order order)
    {
    for (Order o : orders)
    {
        if (o.getOrderId().equals(order.getOrderId()))
        {
            return false;
        }
    }

    orders.add(order);
    return true;
    }

    public Order getOrder(String orderId)
    {
    for (Order order : orders)
    {
        if (order.getOrderId().equals(orderId))
        {
            return order;
        }
    }

    return null;
    }

    public boolean updateOrderStatus(String orderId, OrderStatus newStatus)
    {
    Order order = getOrder(orderId);

    if (order == null || newStatus == null)
    {
        return false;
    }

    if (order.getStatus() == OrderStatus.CANCELLED ||
        order.getStatus() == OrderStatus.DELIVERED)
    {
        return false;
    }

    if (order.getStatus() == OrderStatus.PENDING &&
        newStatus == OrderStatus.SHIPPED)
    {
        order.setStatus(newStatus);
        return true;
    }

    if (order.getStatus() == OrderStatus.SHIPPED &&
        newStatus == OrderStatus.DELIVERED)
    {
        order.setStatus(newStatus);
        return true;
    }

    return false;
    }

    public ArrayList<Order> getAllOrders()
    {
        return orders;
    }

    public void viewOrders()
    {
    if (orders.isEmpty())
    {
        System.out.println("No orders found");
        return;
    }

    for (Order order : orders)
    {
        System.out.println(order);
    }
    }

    public boolean cancelOrder(String orderId)
    {
    Order order = getOrder(orderId);

    if (order == null)
    {
        return false;
    }

    if (order.getStatus() == OrderStatus.PENDING)
    {
        order.setStatus(OrderStatus.CANCELLED);
        return true;
    }

    return false;
    }

    public void viewPendingOrders()
    {
    boolean found = false;

    for (Order order : orders)
    {
        if (order.getStatus() == OrderStatus.PENDING)
        {
            System.out.println(order);
            found = true;
        }
    }

    if (!found)
    {
        System.out.println("No pending orders");
    }
    }

    public double calculateSales()
    {
    double total = 0;

    for (Order order : orders)
    {
        if (order.getStatus() == OrderStatus.DELIVERED)
        {
            total += order.calculateTotal();
        }
    }

    return total;
    }

    public void orderSummary()
    {
    int pending = 0;
    int shipped = 0;
    int delivered = 0;
    int cancelled = 0;

    for (Order order : orders)
    {
        if (order.getStatus() == OrderStatus.PENDING)
        {
            pending++;
        }
        else if (order.getStatus() == OrderStatus.SHIPPED)
        {
            shipped++;
        }
        else if (order.getStatus() == OrderStatus.DELIVERED)
        {
            delivered++;
        }
        else if (order.getStatus() == OrderStatus.CANCELLED)
        {
            cancelled++;
        }
    }

    System.out.println("Total Orders: " + orders.size());
    System.out.println("Pending Orders: " + pending);
    System.out.println("Shipped Orders: " + shipped);
    System.out.println("Delivered Orders: " + delivered);
    System.out.println("Cancelled Orders: " + cancelled);
    System.out.println("Total Sales: " + calculateSales() + " EGP");
    }

}