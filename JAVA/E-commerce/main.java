__GL_APP_COPY__:import java.util.*;
import java.time.LocalDate;
import java.io.*

/**
 * Starter Code – E-commerce Order Processing System
 *
 * Tasks to implement:
 *  - Define Order class (fields: orderID, customerName, priority, amount, deliveryDate)
 *  - Store orders using a HashMap (for ID lookup) and a PriorityQueue (for priority processing)
 *  - Menu options:
 *      1) Add order
 *      2) Process highest priority order
 *      3) Search by Order ID
 *      4) Search by Customer Name
 *      5) Sort & List Orders (by amount / date / priority)
 *      6) Show all orders
 *      7) Load sample data
 *      8) Load from CSV file
 *      9) Exit
 *  - Implement sorting (Collections.sort or your own algorithms like Merge Sort / Heap Sort)
 *  - Implement searching (binary search for customer name after sorting)
 */
class ECommerceOrderSystem { 

    // ---------- Domain Model ----------
    static class Order implements Comparable<Order>{
        String orderID;
        String customerName;
        int priority;
        double amount;
        LocalDate deliveryDate;

        public Order(String orderID, String customerName, int priority, double amount, LocalDate deliveryDate){
            this.orderID = orderID;
            this.customerName = customerName;
            this.priority = priority;
            this.amount = amount;
            this.deliveryDate = deliveryDate;
        }

        @Override
        public int compareTo(Order other){
            return Integer.compare(this.priority, other.priority);
        }

        @Override
        public String toString(){
            return String.format("ID: %s | Name: %s | Priority: %d | Amount: $%.2f | Date: %s", orderID, customerName, priority, amount, deliveryDate);
        }
    }

    // Storage

    private final Map<String, Order> byId = new HashMap<>();
    private final PriorityQueue<Order> heap = new PriorityQueue<>();
    private final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        ECommerceOrderSystem app = new ECommerceOrderSystem();
        app.loop();
    }

    private void loop(){
        while (in.hasNextLine()) {
            System.out.println("\n--- E-commerce Order System ----");
            System.out.println("1) Add Order\n2) Process Priority Order\n3) Search by ID\n4) Search by Name\n5) Sort & List\n6) Show All\n7) Load Samples\n8) Exit");
            System.out.println("select: ");

            String choice = in.nextLine().trim();

            if(choice.isEmpty()){
                continue;
            }
            if(choice.equals('8')) break;
            //String choice = in.nextLine();

            switch (choice){
                case "1" -> addOrderInteractive();
                case "2" -> processNext();
                case "3" -> searchById();
                case "4" -> searchByCustomerName();
                case "5" -> sortAndList();
                case "6" -> showAll();
                case "7" -> loadSampleDate();
                case "8" -> { return; }
                default -> System.out.println("Invalid Option.");
            }
        }
    }

    private void addOrderInteractive() {
        try{
            System.out.println("Order ID: "); String id = in.nextLine();
            System.out.println("Customer Name: "); String name = in.nextLine();
            System.out.println("Priority "); int p = Integer.parseInt(in.nextLine());
            System.out.println("Amount "); double amt = Double.parseDouble(in.nextLine());
            System.out.println("Date: "); LocalDate date = LocalDate.parse(in.nextLine());
            
            Order newOrder = new Order(id, name, p, amt, date);
            byId.put(id, newOrder);
            heap.add(newOrder);
            System.out.println("Order added successfully.");
        } catch(Exception e){
            System.out.println("Error: Invalid Input format.");
        }
    }

    private void processNext() {
        Order top = heap.poll();
        if(top != null) {
            byId.remove(top.orderID);
            System.out.println("Processes: " + top);
        }else{
            System.out.println("No Order to process.");
        }
    }

    private void searchById(){
        System.out.print("Enter Order Id:");
        String id = in.nextLine();
        Order o = byId.get(id);
        System.out.println(o != null ? o : "Order Not Found");
    }

    private void searchByCustomerName(){
        System.out.println("Enter Customer Name: ");
        String name = in.nextLine();
        boolean found = false;
        for(Order o : byId.values()){
            if(o.customerName.equalsIgnoreCase(name)){
                System.out.println(o);
                found = true;
            }
        }
        if(!found) System.out.println("No orders found for: " + name);
    }

    private void sortAndList(){
        List<Order> list = new ArrayList<>(byId.values());
        System.out.println("Sort by: 1) Amount 2) Date");
        String choice = in.nextLine();
        if(choice.equals("1")){
            list.sort(Comparator.comparingDouble(o -> o.amount));
        }else{
            list.sort(Comparator.comparing(o -> o.deliveryDate));
        }
        list.forEach(System.out::println);
    }

    private void showAll(){
        if(byId.isEmpty())
        System.out.println("Inventory Empty.");
        else byId.values().forEach(System.out::println);
    }

    private void loadSampleDate(){
        Order s1 = new Order("ORDE001", "Alice", 2, 150.0, LocalDate.now().plusDays(2));
        Order s2 = new Order("ORDE002", "Bob", 1, 300.0, LocalDate.now().plusDays(1));
        byId.put(s1.orderID, s1); heap.add(s1);
        byId.put(s2.orderID, s2); heap.add(s2);
        System.out.println("Sample Data Loaded.");
    }

}
