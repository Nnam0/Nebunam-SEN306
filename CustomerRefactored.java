class Customer {
    private String name;
    private String address;
    private String email;
    private int type;
    private boolean isVip;

    public Customer(String name, String address, String email, int type, boolean isVip) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.type = type;
        this.isVip = isVip;
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getEmail() { return email; }
    public int getType() { return type; }
    public boolean isVip() { return isVip; }
}

public class CustomerRefactored {

    private static final double DISCOUNT_TYPE_1 = 0.1;
    private static final double DISCOUNT_TYPE_2 = 0.2;
    private static final double NO_DISCOUNT = 0.0;

    public static void main(String[] args) {
        Customer customer = new Customer(
            "Nnamdi Ebunam", 
            "Lekki, Lagos", 
            "nnamdi.ebunam@pau.edu.ng", 
            2,    
            true  
        );

        double[] customerOrders = {1200.50, 450.00, 300.00, 50.50};
        int activeOrderCount = 4;

        System.out.println("=== Executing Refactored Process ===");
        double updatedTotal = processCustomerOrder(customer, customerOrders, activeOrderCount);
        System.out.println("====================================");
        System.out.println("Final Result returned to caller scope: $" + updatedTotal);
    }

    public static double calculateOrderSum(double[] orders, int count) {
        if (orders == null) {
            throw new IllegalArgumentException("Orders array reference cannot be null.");
        }
        if (count < 0 || count > orders.length) {
            throw new IllegalArgumentException("Invalid order processing count limits specified.");
        }
        
        double sum = 0;
        for (int i = 0; i < count; i++) {
            if (orders[i] < 0) {
                throw new IllegalArgumentException("Order value records cannot be negative numbers.");
            }
            sum += orders[i];
        }
        return sum;
    }

    public static double determineDiscountRate(int customerType) {
        if (customerType == 1) {
            return DISCOUNT_TYPE_1; 
        } else if (customerType == 2) {
            return DISCOUNT_TYPE_2; 
        } else if (customerType < 0) {
            throw new IllegalArgumentException("Customer type classification cannot be a negative value.");
        }
        return NO_DISCOUNT;
    }

    public static String formatGreetingMessage(Customer customer, double total) {
        String msg = "Hello " + customer.getName() + " of " + customer.getAddress() + ", your total is " + total;
        if (customer.isVip()) {
            msg += " (VIP)";
        }
        return msg;
    }

    public static void sendEmailNotification(String email, String message) {
        if (email != null && !email.trim().isEmpty()) {
            System.out.println("[Email Dispatch Success] To: " + email);
            System.out.println("Message Payload: \"" + message + "\"");
        }
    }

    public static double processCustomerOrder(Customer customer, double[] orders, int orderCount) {
        double internalSum = calculateOrderSum(orders, orderCount);
        double discountRate = determineDiscountRate(customer.getType());
        double finalTotal = internalSum - (internalSum * discountRate);
        
        String systemMessage = formatGreetingMessage(customer, finalTotal);
        System.out.println(systemMessage);
        
        sendEmailNotification(customer.getEmail(), systemMessage);
        
        return finalTotal;
    }
}