public class Order 
{
    private String orderId;
    private String customerName;
    private String product;
    private int quantity;
    private double price;
    private String address;
    private OrderStatus status;
    private String phoneNumber;

    public Order(String orderId, String customerName, String product, int quantity, double price, String address, String phoneNumber) 
    {
        this.orderId = orderId;
        this.customerName = customerName;
        this.product = product;
        this.quantity = quantity;
        this.price = price;
        this.address = address;
        this.status = OrderStatus.PENDING;
        this.phoneNumber = phoneNumber;
    }

    public String getOrderId() 
    {
        return orderId;
    }

    public String getCustomerName() 
    {
        return customerName;
    }

    public String getProduct() 
    {
        return product;
    }

    public int getQuantity() 
    {
        return quantity;
    }

    public String getPhoneNumber() 
    {
        return phoneNumber;
    }

    public double getPrice() 
    {
        return price;
    }

    public String getAddress() 
    {
        return address;
    }

    public OrderStatus getStatus() 
    {
        return status;
    }

    public void setStatus(OrderStatus status) 
    {
        this.status = status;
    }

    public double calculateTotal() 
    {
        return quantity * price;
    }

    public String toString() 
    {
        return "Order ID: " + orderId + ", Customer: " + customerName + ", Product: " + product +
               ", Quantity: " + quantity + ", Price: EGP" + price + ", Address: " + address +
               ", Phone Number: " + phoneNumber + ", Status: " + status;
    }
}
