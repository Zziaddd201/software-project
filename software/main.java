import java.util.*;

public class main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        AuthService auth = new AuthService();
        OrderManager manager = new OrderManager();

        while (true)
        {
            boolean loggedIn = false;

            while (!loggedIn)
            {
                System.out.println("\n===== OrderTrack Login =====");

                System.out.print("Username (0 to exit): ");
                String username = sc.nextLine();

                if (username.equals("0"))
                {
                    return;
                }

                System.out.print("Password: ");
                String password = sc.nextLine();

                loggedIn = auth.login(username, password);

                if (loggedIn)
                {
                    System.out.println("Login successful");
                }
                else
                {
                    System.out.println("Invalid username or password");
                }
            }

            if (auth.isOwner())
            {
                System.out.println("Welcome Owner");
            }
            else
            {
                System.out.println("Welcome Business Representative");
            }

            boolean running = true;

            while (running)
            {
                System.out.println("\n===== OrderTrack Menu =====");
                System.out.println("1. Add Order");
                System.out.println("2. View All Orders");
                System.out.println("3. Search by Order ID");
                System.out.println("4. Update Order Status");
                System.out.println("5. Cancel Order");
                System.out.println("6. View Pending Orders");

                if (auth.isOwner())
                {
                    System.out.println("7. Order Summary");
                    System.out.println("8. Register Employee");
                }

                System.out.println("0. Logout");
                System.out.print("Enter your choice: ");

                String choice = sc.nextLine();

                switch (choice)
                {
                    case "1":
                        addOrder(sc, manager);
                        break;

                    case "2":
                        manager.viewOrders();
                        break;

                    case "3":
                        searchOrder(sc, manager);
                        break;

                    case "4":
                        updateStatus(sc, manager);
                        break;

                    case "5":
                        cancelOrder(sc, manager);
                        break;

                    case "6":
                        manager.viewPendingOrders();
                        break;

                    case "7":
                        if (auth.isOwner())
                        {
                            manager.orderSummary();
                        }
                        else
                        {
                            System.out.println("Access denied");
                        }
                        break;

                    case "8":
                        registerUser(sc, auth);
                        break;

                    case "0":
                        auth.logout();
                        running = false;
                        System.out.println("Logged out successfully");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }
            }
        }
    }

    public static void addOrder(Scanner sc, OrderManager manager)
    {
        System.out.print("Order ID: ");
        String orderId = sc.nextLine();

        System.out.print("Customer Name: ");
        String customerName = sc.nextLine();

        System.out.print("Product: ");
        String product = sc.nextLine();

        try
        {
            System.out.print("Quantity: ");
            int quantity = Integer.parseInt(sc.nextLine());

            System.out.print("Price: ");
            double price = Double.parseDouble(sc.nextLine());

            System.out.print("Address: ");
            String address = sc.nextLine();

            System.out.print("Phone Number: ");
            String phoneNumber = sc.nextLine();

            if (quantity < 1 || quantity > 50 ||
                price <= 0 || !Double.isFinite(price))
            {
                System.out.println("Invalid quantity or price");
                return;
            }

            if (orderId.trim().isEmpty() ||
                customerName.trim().isEmpty() ||
                product.trim().isEmpty() ||
                address.trim().isEmpty())
            {
                System.out.println("Fields cannot be empty");
                return;
            }

            if (!phoneNumber.matches("01[0125][0-9]{8}"))
            {
                System.out.println("Invalid phone number");
                return;
            }

            Order order = new Order(orderId, customerName, product,
                                    quantity, price, address, phoneNumber);

            if (manager.addOrder(order))
            {
                System.out.println("Order added successfully");
            }
            else
            {
                System.out.println("Order ID already exists");
            }
        }
        catch (NumberFormatException e)
        {
            System.out.println("Please enter a valid number");
        }
    }

    public static void searchOrder(Scanner sc, OrderManager manager)
    {
        System.out.print("Enter Order ID: ");
        String orderId = sc.nextLine();

        Order order = manager.getOrder(orderId);

        if (order != null)
        {
            System.out.println(order);
        }
        else
        {
            System.out.println("No matching order");
        }
    }

    public static void updateStatus(Scanner sc, OrderManager manager)
    {
        System.out.print("Enter Order ID: ");
        String orderId = sc.nextLine();

        System.out.println("1. Shipped");
        System.out.println("2. Delivered");
        System.out.print("Enter new status: ");

        String choice = sc.nextLine();
        OrderStatus status;

        switch (choice)
        {
            case "1":
                status = OrderStatus.SHIPPED;
                break;

            case "2":
                status = OrderStatus.DELIVERED;
                break;

            default:
                System.out.println("Invalid status");
                return;
        }

        if (manager.updateOrderStatus(orderId, status))
        {
            System.out.println("Status updated successfully");
        }
        else
        {
            System.out.println("Unable to update order status");
        }
    }

    public static void cancelOrder(Scanner sc, OrderManager manager)
    {
        System.out.print("Enter Order ID: ");
        String orderId = sc.nextLine();

        System.out.print("Confirm cancellation (y/n): ");
        String confirm = sc.nextLine();

        if (confirm.equalsIgnoreCase("y"))
        {
            if (manager.cancelOrder(orderId))
            {
                System.out.println("Order cancelled successfully");
            }
            else
            {
                System.out.println("Unable to cancel order");
            }
        }
        else if (confirm.equalsIgnoreCase("n"))
        {
            System.out.println("Cancellation aborted");
        }
        else
        {
            System.out.println("Invalid choice");
        }
    }

    public static void registerUser(Scanner sc, AuthService auth)
    {
        if (!auth.isOwner())
        {
            System.out.println("Access denied");
            return;
        }

        System.out.print("Enter username: ");
        String username = sc.nextLine().trim();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        System.out.print("Confirm password: ");
        String confirmPassword = sc.nextLine();

        if (!password.equals(confirmPassword))
        {
            System.out.println("Passwords do not match");
            return;
        }

        if (auth.registerUser(username, password))
        {
            System.out.println("User registered successfully");
        }
        else
        {
            System.out.println("Invalid username, duplicate username or weak password");
        }
    }
}