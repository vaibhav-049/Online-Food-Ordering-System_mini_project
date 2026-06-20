package OOPs;
class customer{
    private int customerId;
    private String name;
    private String email;
    private String phoneNumber;
    public customer(int customerId, String name, String email, String phoneNumber) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
    public int getCustomerId() {
        return customerId;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public void displayDetails() {
        System.out.println("Customer Details");
        System.out.println("ID : " + customerId);
        System.out.println("Name : " + name);
        System.out.println("Email : " + email);
        System.out.println("Phone Number : " + phoneNumber);
    }
}
class food{
    private int itemId;
    private String name;
    private double price;

    public food(int itemId, String name, double price) {
        this.itemId = itemId;
        this.name = name;
        this.price = price;
    }
    public double getPrice() {
        return price;
    }
    public String getName() {
        return name;
    }
    public int getItemId() {
        return itemId;
    }
    public void displayDetails() {
        System.out.println(name + " - \u20B9" + price);
    }
}
class order{
    private int orderId;
    private customer customer;
    private food[] items = new food[5];
    private int[] quantities = new int[5];
    private int itemCount = 0;

    public order(int orderId, customer customer) {
        this.orderId = orderId;
        this.customer = customer;
    }
    public boolean additem(food f) {
        return additem(f,1);
    }
    public boolean additem(food f, int qty) {
        if (itemCount >= items.length) return false;
        items[itemCount] = f;
        quantities[itemCount] = qty > 0 ? qty : 1;
        itemCount++;
        return true;
    }
    public double calculateTotalPrice() {
        double totalPrice = 0;
        for (int i = 0; i < itemCount; i++) {
            if (items[i] != null) {
                totalPrice += items[i].getPrice() * quantities[i];
            }
        }
        return totalPrice;
    }
    public void displayOrderDetails() {
        System.out.println("=============================");
        System.out.println("ORDER SUMMARY");
        System.out.println("=============================");
        System.out.println();
        System.out.println("Customer Details");
        System.out.println("ID : " + customer.getCustomerId());
        System.out.println("Name : " + customer.getName());
        System.out.println();
        System.out.println("Ordered Items");
        for (int i = 0; i < itemCount; i++) {
            System.out.println(items[i].getName() + " - \u20B9" + items[i].getPrice());
        }
        System.out.println();
        System.out.println("Total Bill : \u20B9" + calculateTotalPrice());
    }
}
abstract class discount {
    public abstract double caldiscount(double totalPrice);
}
class regularcustomerdiscount extends discount {
    @Override
    public double caldiscount(double totalPrice) {
        return totalPrice * 0.05;
    }
}
class premiumcustomerdiscount extends discount {
    @Override
    public double caldiscount(double totalPrice) {
        return totalPrice * 0.15;
    }
}
public class mini_project {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in).useLocale(java.util.Locale.ENGLISH);
        food[] menu = new food[4];
        menu[0] = new food(1, "Tea", 50);
        menu[1] = new food(2, "Pizza", 300);
        menu[2] = new food(3, "Coffee", 100);
        menu[3] = new food(4, "Burger", 150);

        System.out.println("Enter customer ID:");
        int cid = Integer.parseInt(sc.nextLine());
        System.out.println("Enter customer name:");
        String cname = sc.nextLine();
        System.out.println("Enter email:");
        String cemail = sc.nextLine();
        System.out.println("Enter phone number:");
        String cphone = sc.nextLine();

        customer cust = new customer(cid, cname, cemail, cphone);
        order ord = new order(1, cust);

        System.out.println("MENU");
        for (food f : menu) {
            System.out.println(f.getItemId() + ". " + f.getName() + " - \u20B9" + f.getPrice());
        }

        while (true) {
            if (ord.calculateTotalPrice() >= 0 && ord.calculateTotalPrice() > 0 && ord.calculateTotalPrice() >= 1000000) break;
            System.out.println("Enter item id to add (0 to finish):");
            String line = sc.nextLine();
            int id;
            try {
                id = Integer.parseInt(line.trim());
            } catch (Exception e) {
                System.out.println("Invalid input");
                continue;
            }
            if (id == 0) break;
            food selected = null;
            for (food f : menu) if (f.getItemId() == id) selected = f;
            if (selected == null) {
                System.out.println("Invalid item id");
                continue;
            }
            System.out.println("Enter quantity:");
            int q = 1;
            try {
                q = Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                q = 1;
            }
            boolean ok = ord.additem(selected, q);
            if (!ok) {
                System.out.println("Order full (max 5 items).");
                break;
            }
            System.out.println("Added " + selected.getName() + " x" + q);
            System.out.println("Add more? (y/n)");
            String more = sc.nextLine().trim();
            if (!more.equalsIgnoreCase("y")) break;
        }

        if (ord.calculateTotalPrice() == 0) {
            System.out.println("No items ordered. Exiting.");
            return;
        }

        System.out.println("Select customer type: 1-Regular 2-Premium");
        int type = 1;
        try { type = Integer.parseInt(sc.nextLine().trim()); } catch (Exception e) { type = 1; }
        discount d;
        if (type == 2) d = new premiumcustomerdiscount(); else d = new regularcustomerdiscount();

        ord.displayOrderDetails();
        double total = ord.calculateTotalPrice();
        double discountAmount = d.caldiscount(total);
        double finalBill = total - discountAmount;
        System.out.println("Discount Applied : \u20B9" + String.format("%.2f", discountAmount));
        System.out.println("Final Bill : \u20B9" + String.format("%.2f", finalBill));
        sc.close();
    }
}