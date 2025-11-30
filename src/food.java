import java.io.*;
import java.util.*;

public class food {

    static Scanner sc = new Scanner(System.in);
    static HashMap<String, String> users = new HashMap<>();
    static HashMap<String, String> userNames = new HashMap<>();
    static HashMap<String, String> userPhones = new HashMap<>();
    static HashMap<String, List<String>> userOrders = new HashMap<>();
    static final String ORDERS_FILE = "orders.txt";
    static final String USERS_FILE = "users.txt";
    static final String USER_ORDERS_FILE = "userOrders.txt";
    static final String CANCEL_LOG = "cancelLog.txt";

    public static void main(String[] args) {
        loadUsers();
        loadUserOrders();

        while (true) {
            System.out.println("\n============== FOOD APP ==============");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Admin Panel");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> registerUser();
                case "2" -> loginUser();
                case "3" -> adminPanel();
                case "4" -> { System.out.println("Goodbye!"); return; }
                default -> System.out.println("Invalid Choice!");
            }
        }
    }

    // ------------------- REGISTER ------------------------
    static void registerUser() {
        System.out.println("\n===== USER REGISTRATION =====");
        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine().trim();
        System.out.print("Enter Email: ");
        String email = sc.nextLine().trim();

        if (email.isEmpty() || phone.isEmpty() || name.isEmpty()) {
            System.out.println("All fields are required.");
            return;
        }

        if (users.containsKey(email)) {
            System.out.println("User already exists!");
            return;
        }

        System.out.print("Create Password: ");
        String password = sc.nextLine().trim();

        users.put(email, password);
        userNames.put(email, name);
        userPhones.put(email, phone);
        saveUsers();

        System.out.println("Registration Successful!");
    }

    // ------------------- LOGIN ------------------------
    static void loginUser() {
        System.out.println("\n===== LOGIN =====");
        System.out.print("Enter Email: ");
        String email = sc.nextLine().trim();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine().trim();

        if (users.containsKey(email) && users.get(email).equals(pass)) {
            System.out.println("Login Successful!");
            userMenu(email);
        } else {
            System.out.println("Invalid Login!");
        }
    }

    // ------------------- ADMIN PANEL ------------------------
    static void adminPanel() {
        System.out.println("\n===== ADMIN PANEL =====");
        System.out.print("Enter Admin Password: ");
        String p = sc.nextLine().trim();
        if (!p.equals("admin")) {
            System.out.println("Invalid Password!");
            return;
        }

        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. View All Orders");
            System.out.println("2. View Cancel Log");
            System.out.println("3. View Registered Users");
            System.out.println("4. Back");
            System.out.print("Choice: ");
            String ch = sc.nextLine().trim();
            switch (ch) {
                case "1" -> printAllOrders();
                case "2" -> printCancelLog();
                case "3" -> printAllUsers();
                case "4" -> { return; }
                default -> System.out.println("Invalid.");
            }
        }
    }

    static void printAllOrders() {
        System.out.println("\n===== ALL ORDERS =====");
        File f = new File(ORDERS_FILE);
        if (!f.exists()) { System.out.println("No orders yet."); return; }
        try (Scanner reader = new Scanner(f)) {
            while (reader.hasNextLine()) System.out.println(reader.nextLine());
        } catch (Exception e) {
            System.out.println("Error reading orders: " + e.getMessage());
        }
    }

    static void printCancelLog() {
        System.out.println("\n===== CANCEL LOG =====");
        File f = new File(CANCEL_LOG);
        if (!f.exists()) { System.out.println("No cancelled orders yet."); return; }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) System.out.println(line);
        } catch (Exception e) {
            System.out.println("Error reading cancel log: " + e.getMessage());
        }
    }

    static void printAllUsers() {
        System.out.println("\n===== REGISTERED USERS =====");
        File f = new File(USERS_FILE);
        if (!f.exists()) { System.out.println("No users registered."); return; }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            int i = 1;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length >= 4) {
                    System.out.printf("%d) Name: %s | Email: %s | Phone: %s%n", i++, parts[2], parts[0], parts[3]);
                }
            }
        } catch (Exception e) { System.out.println("Error reading users: " + e.getMessage()); }
    }

    // ------------------- USER MENU ------------------------
    static void userMenu(String email) {
        while (true) {
            System.out.println("\n===== USER MENU =====");
            System.out.println("1. Place Order");
            System.out.println("2. View My Orders");
            System.out.println("3. Confirm Delivery");
            System.out.println("4. Logout");
            System.out.print("Choice: ");
            String ch = sc.nextLine().trim();
            switch (ch) {
                case "1" -> placeOrder(email);
                case "2" -> showMyOrders(email);
                case "3" -> confirmDelivery(email);
                case "4" -> { return; }
                default -> System.out.println("Invalid!");
            }
        }
    }

    // ------------------- PLACE ORDER ------------------------
    static void placeOrder(String email) {
        String[] items = {"Burger", "Pizza", "Pasta", "Coke"};
        int[] prices = {100, 250, 150, 50};
        int[] qty = new int[items.length];

        boolean ordering = true;
        while (ordering) {
            System.out.println("\n===== MENU =====");
            for (int i = 0; i < items.length; i++) {
                System.out.println((i + 1) + ". " + items[i] + " - Rs." + prices[i]);
            }
            System.out.println("5. Finish Order");
            System.out.print("Select item (1-5): ");
            int c = Integer.parseInt(sc.nextLine().trim());

            if (c >= 1 && c <= 4) {
                System.out.print("Quantity: ");
                qty[c - 1] += Integer.parseInt(sc.nextLine().trim());
            } else if (c == 5) ordering = false;
            else System.out.println("Invalid selection.");
        }

        int subtotal = 0;
        for (int i = 0; i < items.length; i++) subtotal += qty[i] * prices[i];
        if (subtotal == 0) { System.out.println("No items ordered."); return; }

        double disc = (subtotal >= 500 ? subtotal * 0.10 : 0);
        double gst = (subtotal - disc) * 0.05;
        double total = subtotal - disc + gst;

        String orderID = "ORD" + System.currentTimeMillis();
        StringBuilder orderData = new StringBuilder(orderID + "|");
        for (int i = 0; i < items.length; i++) {
            if (qty[i] > 0) orderData.append(items[i]).append(":").append(qty[i]).append(",");
        }
        orderData.append("|Total:").append(total);
        orderData.append("|Status:Pending");

        userOrders.computeIfAbsent(email, k -> new ArrayList<>()).add(orderID);
        saveOrderDetails(orderID, email, orderData.toString());
        saveUserOrders();

        System.out.println("Order Confirmed! Order ID: " + orderID);
        System.out.println("Owner notified (orders.txt updated).");
    }

    static void saveOrderDetails(String orderID, String email, String data) {
        try (FileWriter fw = new FileWriter(ORDERS_FILE, true)) {
            fw.write("OrderID: " + orderID + "\n");
            fw.write("User: " + safe(userNames.get(email)) + "\n");
            fw.write("Phone: " + safe(userPhones.get(email)) + "\n");
            fw.write("Email: " + email + "\n");
            fw.write("Order: " + data + "\n");
            fw.write("Status: Pending\n"); // ensure status line
            fw.write("============================\n");
        } catch (Exception e) { System.out.println("Error saving order: " + e.getMessage()); }
    }

    static String safe(String s) { return s == null ? "" : s; }

    // ------------------- VIEW MY ORDERS ------------------------
    static void showMyOrders(String email) {
        List<String> list = userOrders.get(email);
        if (list == null || list.isEmpty()) { System.out.println("No orders found!"); return; }

        System.out.println("\n===== MY ORDERS =====");

        // Map orderID -> Status
        HashMap<String, String> orderStatusMap = new HashMap<>();
        try {
            File file = new File(ORDERS_FILE);
            if (!file.exists()) { System.out.println("orders.txt not found."); return; }

            Scanner reader = new Scanner(file);
            String currentOrderID = "", currentEmail = "";
            while (reader.hasNextLine()) {
                String line = reader.nextLine().trim();
                if (line.startsWith("OrderID: ")) currentOrderID = line.substring(9).trim();
                if (line.startsWith("Email: ")) currentEmail = line.substring(6).trim();
                if (line.startsWith("Status:") && currentEmail.equals(email)) {
                    String statusLine = line.substring(7).trim();
                    if (statusLine.toLowerCase().startsWith("delivered")) orderStatusMap.put(currentOrderID, "Delivered");
                    else orderStatusMap.put(currentOrderID, "Pending");
                }
            }
            reader.close();
        } catch (Exception e) { System.out.println("Error reading orders: " + e.getMessage()); }

        for (String oid : list) {
            String status = orderStatusMap.getOrDefault(oid, "Pending");
            System.out.println("Order ID: " + oid + " | Status: " + status);
        }

        System.out.print("\nEnter Order ID to view options (or press Enter to go back): ");
        String oid = sc.nextLine().trim();
        if (oid.isEmpty()) return;

        showOrderOptions(email, oid);
    }

    static void showOrderOptions(String email, String orderID) {
        try {
            File file = new File(ORDERS_FILE);
            if (!file.exists()) { System.out.println("orders.txt not found."); return; }

            String status = "Pending";
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String line = reader.nextLine().trim();
                if (line.contains("OrderID: " + orderID)) {
                    while (reader.hasNextLine()) {
                        String l = reader.nextLine().trim();
                        if (l.startsWith("Status:")) {
                            status = l.substring(7).trim();
                            break;
                        }
                        if (l.contains("================")) break;
                    }
                    break;
                }
            }
            reader.close();

            System.out.println("\n===== ORDER OPTIONS =====");
            System.out.println("Order ID: " + orderID + " | Status: " + status);
            if (status.equalsIgnoreCase("Pending")) System.out.println("1. Cancel Order");
            System.out.println("2. Back");

            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();
            if (choice.equals("1") && status.equalsIgnoreCase("Pending")) cancelOrder(email, orderID);

        } catch (Exception e) { System.out.println("Error reading order: " + e.getMessage()); }
    }

    static void cancelOrder(String email, String orderID) {
        List<String> list = userOrders.get(email);
        if (list == null || !list.contains(orderID)) { System.out.println("Order not found."); return; }

        list.remove(orderID);
        saveUserOrders();

        boolean removed = rewriteOrdersFile(orderID);
        if (removed) {
            System.out.println("Order Cancelled Successfully!");
            try (FileWriter fw = new FileWriter(CANCEL_LOG, true)) {
                fw.write("CANCELLED ORDER: " + orderID + " by " + email + " at " + new Date() + "\n");
            } catch (Exception e) {}
        } else System.out.println("Order cancellation failed.");
    }

    static boolean rewriteOrdersFile(String removeID) {
        try {
            File file = new File(ORDERS_FILE);
            if (!file.exists()) return false;
            Scanner reader = new Scanner(file);
            StringBuilder newData = new StringBuilder();
            boolean skip = false, removedAny = false;

            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                if (line.startsWith("OrderID: " + removeID)) { skip = true; removedAny = true; }
                if (!skip) newData.append(line).append("\n");
                if (skip && line.contains("============================")) skip = false;
            }
            reader.close();
            try (FileWriter fw = new FileWriter(ORDERS_FILE, false)) { fw.write(newData.toString()); }
            return removedAny;
        } catch (Exception e) { return false; }
    }

    static void confirmDelivery(String email) {
        List<String> list = userOrders.get(email);
        if (list == null || list.isEmpty()) { System.out.println("No orders found."); return; }

        System.out.println("\n===== CONFIRM DELIVERY =====");
        for (String id : list) System.out.println("Order ID: " + id);

        System.out.print("Enter Order ID to confirm delivery: ");
        String oid = sc.nextLine().trim();
        if (oid.isEmpty()) return;

        if (!list.contains(oid)) {
            System.out.println("Order not found in your orders!");
            return;
        }

        try {
            File file = new File(ORDERS_FILE);
            if (!file.exists()) { System.out.println("orders.txt not found."); return; }

            Scanner reader = new Scanner(file);
            StringBuilder newData = new StringBuilder();
            boolean updated = false;

            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                if (line.contains("OrderID: " + oid)) {
                    newData.append(line).append("\n");
                    while (reader.hasNextLine()) {
                        String l = reader.nextLine();
                        if (l.startsWith("Status:") && l.toLowerCase().contains("pending")) {
                            newData.append("Status: Delivered at ").append(new Date()).append("\n");
                            updated = true;
                        } else newData.append(l).append("\n");
                        if (l.contains("================")) break;
                    }
                } else newData.append(line).append("\n");
            }
            reader.close();

            if (updated) {
                try (FileWriter fw = new FileWriter(ORDERS_FILE, false)) { fw.write(newData.toString()); }
                System.out.println("Delivery confirmed! Owner notified.");
            } else System.out.println("Order already delivered or not found!");

        } catch (Exception e) { System.out.println("Error updating order status: " + e.getMessage()); }
    }

    static void saveUsers() {
        try (FileWriter fw = new FileWriter(USERS_FILE, false)) {
            for (String email : users.keySet()) {
                fw.write(email + "," + users.get(email) + "," + safe(userNames.get(email)) + "," + safe(userPhones.get(email)) + "\n");
            }
        } catch (Exception e) {}
    }

    static void loadUsers() {
        File f = new File(USERS_FILE);
        if (!f.exists()) return;
        try (Scanner r = new Scanner(f)) {
            while (r.hasNextLine()) {
                String[] d = r.nextLine().split(",", -1);
                if (d.length >= 4) {
                    users.put(d[0], d[1]);
                    userNames.put(d[0], d[2]);
                    userPhones.put(d[0], d[3]);
                }
            }
        } catch (Exception e) {}
    }

    static void saveUserOrders() {
        try (FileWriter fw = new FileWriter(USER_ORDERS_FILE, false)) {
            for (String email : userOrders.keySet()) {
                fw.write(email + "=" + String.join(";", userOrders.get(email)) + "\n");
            }
        } catch (Exception e) {}
    }

    static void loadUserOrders() {
        File f = new File(USER_ORDERS_FILE);
        if (!f.exists()) return;
        try (Scanner r = new Scanner(f)) {
            while (r.hasNextLine()) {
                String[] d = r.nextLine().split("=", 2);
                if (d.length == 2) userOrders.put(d[0], new ArrayList<>(Arrays.asList(d[1].split(";"))));
            }
        } catch (Exception e) {}
    }
}
