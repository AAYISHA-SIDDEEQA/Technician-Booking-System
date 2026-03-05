import java.io.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Scanner;

class Technician {
    public int id;
    public String name;
    public String service;
    public String category;
    public String phoneNumber;
    public String email;
    public int experience;
    public double rate = 1000;
    public boolean isAvailable;
    public String hours = "from time";
    public ArrayList<String> feedbacks;
    public ArrayList<String> certifications;
    public ArrayList<String> languages;

    public Technician(int id, String name, String service, String category, String phoneNumber,
                      String email, int experience, double rate, boolean isAvailable, String hours) {
        this.id = id;
        this.name = name;
        this.service = service;
        this.category = category;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.experience = experience;
        this.rate = rate;
        this.isAvailable = isAvailable;
        this.hours = hours;
        this.feedbacks = new ArrayList<>();
        this.certifications = new ArrayList<>();
        this.languages = new ArrayList<>();
    }

    public Technician(String wordss, String wordss1, String wordss2,
                      String wordss3, String wordss4, String wordss5, String wordss6,
                      String wordss7, String wordss8, String wordss9, String wordss10,
                      String wordss11) {
    }

    public void setAvailability(boolean availability){
        this.isAvailable = availability;
    }

    public void addFeedback(String feedback) {
        feedbacks.add(feedback);
    }

    public void addCertification(String certification) {
        certifications.add(certification);
    }

    public void addLanguage(String language) {
        languages.add(language);
    }

    public String getCategory(){
        return category;
    }

    public boolean isAvailable(){
        return isAvailable;
    }

    public void displayProfile() {
        System.out.println("\nTechnician Profile:");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Service: " + service);
        System.out.println("Category: " + category);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Email: " + email);
        System.out.println("Experience: " + experience);
        System.out.println("Rate: " + rate);
        System.out.println("Available: " + isAvailable);
        System.out.println("Hours: " + hours);
        System.out.println("Feedbacks: ");
        for (String feed : feedbacks) {
            System.out.println("- " + feed);
        }
        System.out.println("Certifications: ");
        for (String cert : certifications) {
            System.out.println("- " + cert);
        }
        System.out.println("Languages: ");
        for (String lang : languages) {
            System.out.println("- " + lang);
        }
    }


    public String getname() {
        return name;
    }

    public String toString(){
        return id + "," + name + "," + service + "," + category + "," + phoneNumber + "," + email +
                "," + experience + "," + rate + "," + isAvailable + "," + hours + "," +
                feedbacks + "," + certifications + "," + languages;
    }
}

class Customer {
    int rno;
    String name;
    String membership;
    String mail;
    String phone;
    String location;
    String registrationDate;
    int loyalty_points;
    int numberOfBookings;
    boolean isActive;
    ArrayList<String> history;
    int bookings;

    public Customer(int rno, String name, String membership, String mail, String phone,
                    String location, String registrationDate, int loyalty_points, int numberOfBookings,
                    boolean isActive) {
        this.rno = rno;
        this.name = name;
        this.membership = membership;
        this.mail = mail;
        this.phone = phone;
        this.location = location;
        this.registrationDate = registrationDate;
        this.loyalty_points = loyalty_points;
        this.numberOfBookings = numberOfBookings;
        this.isActive = isActive;
        this.history = new ArrayList<>();
        this.bookings = 0;
    }

    public Customer(String read, String read1, String read2, String read3,
                    String read4, String read5, String read6, String read7,
                    String read8, String read9, String read10, String read11) {
    }

    public void addBookingHistory(String bookingDetails) {
        history.add(bookingDetails);
    }

    public void notifyCustomer(String message) {
        System.out.println("Notification for " + name + ": " + message);
    }
    public void displayProfile(){
        System.out.println("Customer id:" + rno);
        System.out.println("Customer name: " + name);
        System.out.println("Customer membership: " + membership);
        System.out.println("Customer mail: " + mail);
        System.out.println("Customer phone: " + phone);
        System.out.println("Customer location: " + location);
        System.out.println("Customer registration date: " + registrationDate);
        System.out.println("Customer loyalty points: " + loyalty_points);
        System.out.println("Customer number of bookings: " + numberOfBookings);
        System.out.println("Customer activeness: " + isActive);
        System.out.println("Customer history: " + history);
    }
}

class Booking {
    String service;
    Technician technician;
    Customer customer;
    int duration;
    double total;
    String status = "Pending";
    String bookingId;
    private Instant bookingDate;

    public Booking(String service, Technician technician, Customer customer, int duration,
                   double total, String bookingId) {
        this.service = service;
        this.technician = technician;
        this.customer = customer;
        this.duration = duration;
        this.total = total;
        this.bookingId = bookingId;
        this.bookingDate = Instant.now();
    }

    public void displayInvoice() {
        System.out.println("\nINVOICE");
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer: " + customer.name);
        System.out.println("Technician: " + technician.name);
        System.out.println("Service: " + service);
        System.out.println("Date: " + bookingDate);
        System.out.println("Duration: " + duration + " hrs");
        System.out.println("Status: " + status);
        System.out.println("Total: Rs. " + total);
    }


    public String toString(){
        return customer.name + "," + technician.name + "," + duration
                + "," + total + "," + bookingId + "," + status + "," + bookingDate.toString() + "," +
                service;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Technician getTechnician() {
        return technician;
    }

    public int getDuration() {
        return duration;
    }


}


public class TechnicianBookingSystem {

    static ArrayList<Technician> technicians = new ArrayList<>();
    static ArrayList<Customer> customers = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static int bookingCounter = 1;

    public static void main(String[] args) {
        technicians.add(new Technician(01, "Kumar","troubleshooting, spooling",
                "Computer technician", "0767243516", "kumarr@gmail.com",
                4, 4.9, true, "From 10.00 a.m to 3.00 p.m"));
        technicians.add(new Technician(02, "Fanaa", "microwave repair, washing machine repair",
                "Appliance repair", "0789654320", "fanny@gmail.com",
                9, 4.8, true, "From 11.00 a.m to 2.00 p.m"));
        technicians.add(new Technician(03, "jake", "circuit breaker replacement, wiring and electrical repairs and light fixture installation",
                "Electrical", "0789054321", "jakyyy@gmail.com", 8,
                4.0, false, "From 9.00 a.m to 12.00 p.m "));
        technicians.add(new Technician(04, "Presh", "leak repair, pipe installation, drain cleaning",
                "Plumbing", "0768954321", "preeees123@gmail.com", 3,
                3.9, false, "From 9.00 a.m to 12.00 p.m"));
        technicians.add(new Technician(05, "Kavindu", "Roof repair, Roof inspection, Shingle replacement",
                "Roofing", "0760987321", "kavinn@gmail.com", 1,
                2.9, true, "From 11.00 a.m to 2.00 p.m"));
        technicians.add(new Technician(06, "Dilani", "leak repair, pipe installation, drain cleaning",
                "Plumbing", "0768954321", "dillu098@gmail.com", 2,
                4.8, true, "From 10.00 a.m to 2.00 p.m"));
        technicians.add(new Technician(07, "Thanuja", "Stone work, Chimney repair, Brick wall construction",
                "Masonry", "0768954321", "thanuu873@gmail.com", 3,
                3.7, true, "From 8.00 a.m to 6.00 p.m"));
        technicians.add(new Technician(10, "Tharaka", "Residential cleaning, Carpet cleaning, Window washing",
                "Cleaning", "0745794321", "orryy873@gmail.com", 0,
                2.7, true, "From 10.00 a.m to 5.00 p.m"));
        technicians.add(new Technician(11, "Darsen", "Tree trimming, Lawn care and maintenance, Garden design, Lawn aeration",
                "Landscaping", "0768954321", "darrrr873@gmail.com", 3,
                4.7, true, "From 8.00 a.m to 6.00 p.m"));
        technicians.add(new Technician(12, "Fenish", "Duct cleaning, Ventillation, AC installation and repair, Air quality testing, Thermostat installation",
                "HVAC", "0760019861", "feeen@gmail.com", 4,
                4.0, false, "From 9.00 a.m to 12.00 p.m"));
        technicians.add(new Technician(14, "Alekk", "Wallpaper removal, Decoration, Drywall patching, painting",
                "Painting", "0762137891", "Alexx@gmail.com", 5,
                3.0, true, "From 11.00 a.m to 2.00 p.m"));


        customers.add(new Customer(01, "Layla", "vip", "layla@gmail.com",
                "0724567899", "Colombo", "2024.03.01", 145,
                45, true));
        customers.add(new Customer(02, "Saad", "premium", "saadlam@gmail.com",
                "0765342890", "Galle", "2024.03.09", 135,
                29, false));
        customers.add(new Customer(03, "Samuel", "normal", "sammy@gmail.com",
                "0765890123", "Hampton", "2024.03.10", 100,
                15, false));
        customers.add(new Customer(04, "Sanidu", "premium", "sannuuu@gmail.com",
                "0766543210", "Nuwara", "2024.04.11", 200,
                35, true));
        customers.add(new Customer(05, "Mihindu", "vip", "mihindaa@gmail.com",
                "0765098761", "Colombo", "2024.05.14", 300,
                55, true));


        while (true) {
            System.out.println("\n WELCOME TO BOOKMYTECH --A portal that delivers services to your door step.");
            System.out.println("From Booking to fixing- We've got you covered.");

            System.out.println("\nThe DASHBOARD");
            System.out.println("The place where fixes begin and problems disappear.");
            System.out.println("\n1. Booking Management");
            System.out.println("2. Billing Management");
            System.out.println("3. Technician Management");
            System.out.println("4. Happy with the help? Let your Feedback speak.");
            System.out.println("5. Customer management");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            System.out.println("\nThank you for choosing us.");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: bookingMenu(); break;
                case 2: billingMenu(); break;
                case 3: technicianMenu(); break;
                case 4: addFeedback(); break;
                case 5: customermenu(); break;
                case 6: return;
                default: System.out.println("Invalid choice. Try again.");
            }
        }
    }

    static void bookingMenu() {
        while (true) {
            System.out.println("\nBOOKING MENU");
            System.out.println("Schedule your Service in Seconds!");
            System.out.println("\n1. Create new Booking.");
            System.out.println("2. View Booking details.");
            System.out.println("3. Cancel Booking for your convenience.");
            System.out.println("4. Carry me to the main menu.");
            System.out.print("\nEnter your choice and help yourself.");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1: createBooking(); break;
                case 2: viewBookings(); break;
                case 3: cancelBooking(); break;
                case 4: return;
            }
        }
    }

    static void createBooking() {
        System.out.print("Customer Name: ");
        String cusName = scanner.nextLine();
        Customer customer = findCustomer(cusName);
        if (customer == null) {
            System.out.println("Customer not found. Try again.");
            return;
        }

        System.out.print("Technician Name: ");
        String techName = scanner.nextLine();
        Technician technician = findTechnician(techName);
        if (technician == null || !technician.isAvailable) {
            System.out.println("Technician not available.");
            return;
        }

        System.out.print("Service Type: ");
        String service = scanner.nextLine();
        System.out.print("Duration (in hours): ");
        int duration;
        try{
            duration = Integer.parseInt(scanner.nextLine());

        } catch (NumberFormatException e) {
            System.out.println("Invalid choice.");
            return;
        }

        double rate = 1000;
        double price = duration * rate;
        double discount = 0;
        if (customer.membership.equalsIgnoreCase("VIP")) discount = price * 0.25;
        else if (customer.membership.equalsIgnoreCase("Premium")) discount = price * 0.10;
        double tax = (price - discount) * 0.15;
        double total = price - discount + tax;

        String bookingId = "BKG" + bookingCounter++;
        Booking booking = new Booking(service, technician, customer, duration, total, bookingId);
        bookings.add(booking);

        customer.addBookingHistory(booking.toString());
        customer.bookings++;
        customer.notifyCustomer("Booking confirmed! Total: Rs. " + total);

        booking.displayInvoice();

        System.out.println("\n--- Booking Invoice ---");
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer: " + customer.name);
        System.out.println("Technician: " + technician.name);
        System.out.println("Service: " + service);
        System.out.println("Duration: " + duration + " hours");
        System.out.println("Rate: Rs. " + rate);
        System.out.println("Discount: Rs. " + discount);
        System.out.println("Tax (15%): Rs. " + tax);
        System.out.println("Total: Rs. " + total);
        System.out.println("Booking created successfully. Enjoy our services, built just for you.");

    }

    static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        for (Booking book : bookings) book.displayInvoice();
    }

    static void cancelBooking() {
        System.out.print("Enter customer name to cancel booking: ");
        String name = scanner.nextLine();
        Booking toCancel = null;
        for (Booking book : bookings) {
            if (book.getCustomer().name.equalsIgnoreCase(name)) {
                toCancel = book;
                break;
            }
        }
        if (toCancel != null) {
            bookings.remove(toCancel);
            toCancel.getCustomer().history.remove(toCancel.toString());
            toCancel.getCustomer().bookings--;
            toCancel.getCustomer().notifyCustomer("Your booking has been cancelled. You can revisit us anytime.");
            System.out.println("Booking cancelled.");
        } else {
            System.out.println("Booking not found. Don't halt your attempts though.");
        }
    }

    static void billingMenu() {
        System.out.print("Enter Booking ID or Customer Name: ");
        String input = scanner.nextLine();
        for (Booking b : bookings) {
            if (b.bookingId.equalsIgnoreCase(input) || b.getCustomer().name.equalsIgnoreCase(input)) {
                b.displayInvoice();
                return;
            }
        }
        System.out.
                println("Booking not found. Need help?");
    }

    static void addFeedback() {
        System.out.print("Technician Name: ");
        String name = scanner.nextLine();
        Technician tech = findTechnician(name);
        if (tech == null) {
            System.out.println("Technician not found. Try again. We await your lovely feedbacks.");
            return;
        }
        System.out.print("Enter feedback: ");
        String feedback = scanner.nextLine();
        tech.addFeedback(feedback);
        System.out.println("Feedback added.");
    }

    static void technicianMenu() {
        boolean running = true;
        while (true) {
            System.out.println("\nTECHNICIAN MENU");
            System.out.println("Technicians you can count on.");
            System.out.println("\n1. View Technician details.");
            System.out.println("2. Add Technician and become a part of us now.");
            System.out.println("3. Filter technicians by category.");
            System.out.print("4. Show available technicians.");
            System.out.println("5. Carry me to the main menu");
            System.out.println("Choose an option and help yourself.");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    for (Technician t : technicians) t.displayProfile();
                    break;
                case 2:
                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Service: ");
                    String service = scanner.nextLine();
                    System.out.print("Category: ");
                    String category = scanner.nextLine();
                    System.out.print("Phone Number: ");
                    String phone = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Experience (years): ");
                    int exp = scanner.nextInt();
                    System.out.print("Rate: ");
                    double rate = scanner.nextDouble();
                    System.out.print("Available (true/false): ");
                    boolean avail = scanner.nextBoolean();
                    scanner.nextLine();
                    System.out.print("Working Hours: ");
                    String hours = scanner.nextLine();

                    Technician tech = new Technician(id, name, service, category, phone, email,
                            exp, rate, avail, hours);

                    System.out.print("Languages spoken: ");
                    for (String lang : scanner.nextLine().split(",")) tech.addLanguage(lang.trim());
                    System.out.print("Certifications: ");
                    for (String cert : scanner.nextLine().split(",")) tech.addCertification(cert.trim());

                    technicians.add(tech);
                    System.out.println("Technician added successfully- a part of us now.");
                    break;
                case 3:
                    System.out.print("Enter the category to filter by: ");
                    String filterCategory = scanner.nextLine();

                    for (Technician technician : technicians) {
                        if (technician.getCategory().equalsIgnoreCase(filterCategory)) {
                            System.out.println("Name: " + technician.getname());
                            System.out.println("Category: " + technician.getCategory());
                            System.out.println("Availability: " + (technician.isAvailable() ? "Available" : "Not Available"));
                            System.out.println("--------------------");
                        }
                    }

                    break;
                case 4:

                    System.out.println("Available Technicians:");
                    for (Technician technician : technicians) {
                        if (technician.isAvailable()) {
                            System.out.println("Name: " + technician.getname());
                            System.out.println("Category: " + technician.getCategory());
                            System.out.println("Availability: Available");
                            System.out.println("--------------------");
                        }
                    }
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");

            }
        }
    }

    static void customermenu(){

        while (true){

            System.out.println("\nCUSTOMER MENU");
            System.out.println("Keep your HOME running smoothly.");
            System.out.println("\n1. Browse all available Customers. ");//customers pov
            System.out.println("2. Add Customer to System. ");
            System.out.println("3. Carry me to the main menu.");
            System.out.print("Choose an option and help yourself. ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    for (Customer cuss : customers) {
                        System.out.println("\nCustomer Details:");
                        System.out.println("ID: " + cuss.rno);
                        System.out.println("Name: " + cuss.name);
                        System.out.println("Membership: " + cuss.membership);
                        System.out.println("Email: " + cuss.mail);
                        System.out.println("Phone: " + cuss.phone);
                        System.out.println("Location: " + cuss.location);
                        System.out.println("Registration Date: " + cuss.registrationDate);
                        System.out.println("Loyalty Points: " + cuss.loyalty_points);
                        System.out.println("Total Bookings: " + cuss.numberOfBookings);
                        System.out.println("Active: " + cuss.isActive);
                        System.out.println("Booking History:");
                        for (Object entry : cuss.history) {
                            System.out.println("- " + entry);
                        }
                    }
                    break;

                case 2://dont forget to adjust it
                    // in a professional after jotting down things.sighs.
                    System.out.print("ID: ");
                    int rno = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Membership (normal/premium/vip): ");
                    String membership = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Phone: ");
                    String phone = scanner.nextLine();
                    System.out.print("Location: ");
                    String location = scanner.nextLine();
                    System.out.print("Registration Date (yyyy.mm.dd): ");
                    String regDate = scanner.nextLine();
                    System.out.print("Loyalty Points: ");
                    int points = scanner.nextInt();
                    System.out.print("Number of Previous Bookings: ");
                    int numBookings = scanner.nextInt();
                    System.out.print("Is Active? (true/false): ");
                    boolean active = scanner.nextBoolean();
                    scanner.nextLine();

                    Customer newCustomer = new Customer(rno, name, membership, email, phone, location, regDate, points, numBookings, active);
                    customers.add(newCustomer);
                    System.out.println("Customer added successfully. Welcome to BookMyTech family. " +
                            "You are one of us now.");
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid choice. Please try again for a successful attempt.");
            }
        }
    }

    static Customer findCustomer(String name) {
        for (Customer cus : customers) {
            if (cus.name.equalsIgnoreCase(name)) return cus;
        }
        return null;
    }

    static Technician findTechnician(String name) {
        for (Technician tech : technicians) {
            if (tech.name.equalsIgnoreCase(name)) return tech;
        }
        return null;
    }

    static void savingData(){//so that things can be viewed later even after getting terminated
        //refer the book pleaseeeee file storage thingy
        try{
            PrintWriter writer = new PrintWriter(new FileWriter("technicians.txt"));
            for (Technician technician : technicians){
                writer.println(technician.toString());

            }
            writer.close();

            PrintWriter cuswriter = new PrintWriter(new FileWriter("customers.txt"));
            for (Customer customer : customers){
                cuswriter.println(customer.toString());
            }
            cuswriter.close();

            PrintWriter bookwriter = new PrintWriter(new FileWriter("bookings.txt"));
            for (Booking booking: bookings){
                bookwriter.println(booking.toString());
            }
            bookwriter.close();
            System.out.println("Data saved. Please proceed.");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public static void saveData() {
        try {
            // Load technicians data
            BufferedReader techred = new BufferedReader(new FileReader("technicians.txt"));
            String line;
            while ((line = techred.readLine()) != null) {
                String[] wordss = line.split(",");
                if (wordss.length == 12) { // Assuming there are 12 attributes
                    Technician technician = new Technician(wordss[0], wordss[1], wordss[2], wordss[3],
                            wordss[4], wordss[5], wordss[6], wordss[7], wordss[8], wordss[9], wordss[10],
                            wordss[11]);
                    technicians.add(technician);
                }
            }
            techred.close();

            // Load customers data
            BufferedReader cusred = new BufferedReader(new FileReader("customers.txt"));
            while ((line = cusred.readLine()) != null) {
                String[] reads = line.split(",");
                Customer customer = new Customer(reads[0], reads[1], reads[2], reads[3], reads[4], reads[5],
                        reads[6], reads[7], reads[8], reads[9], reads[10], reads[11]);
                customers.add(customer);
            }
            cusred.close();

            // Load bookings data
            BufferedReader bookred = new BufferedReader(new FileReader("bookings.txt"));
            while ((line = bookred.readLine()) != null) {
                String[] bks = line.split(",");
                Customer customer = findCustomer(bks[0]);
                Technician technician = findTechnician(bks[1]);
                int duration = Integer.parseInt(bks[2]);
                double total = Double.parseDouble(bks[3]);
                String bookingId = bks[4];
                String status = bks[5];
                Instant bookingDate = Instant.parse(bks[6]);
                String service = bks[7];
//                Technician technician = technicians.stream().filter(tech -> tech.name.equals(bks[1])).findFirst().orElse(null);
//                Customer customer = customers.stream().filter(customer1 -> customer1.name.equals(bks[0])).findFirst().orElse(null);

                if (customer != null && technician != null) {
                    // additional details like duration, total, and bookingId are available in bks// Assuming bookingId is at index 4

                    Booking booking = new Booking(technician.service,
                            technician, customer, duration, total,
                            bookingId);
                    booking.displayInvoice();
                }
            }
            bookred.close();
            System.out.println("Data loaded.");
        } catch (IOException e) {
            System.err.println("Error while loading data: " + e.getMessage());
        }
    }

}