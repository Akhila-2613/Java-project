import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

// Interface for manageable entities
interface Manageable {
    void displayDetails();
}

// Interface for different hostel areas
interface Area {
    void listHostels(ArrayList<Hostel> hostels, Scanner sc, UserAccount user);
}

// Base class for Accounts
abstract class Account {
    protected String username;
    protected String password;

    public Account(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean verifyLogin(String uname, String pass) {
        return this.username.equals(uname) && this.password.equals(pass);
    }

    public String getUsername() {
        return username;
    }
}

// Admin Account
class AdminAccount extends Account {
    public AdminAccount(String username, String password) {
        super(username, password);
    }
}

// User Account with payment details
class UserAccount extends Account {
    private double gpayBalance = 5000.00;
    private double phonepeBalance = 8000.00;
    private double paytmBalance = 7000.00;
    private int gpayPin = 1111;
    private int phonepePin = 2222;
    private int paytmPin = 3333;

    public UserAccount(String username, String password) {
        super(username, password);
    }

    public double getBalance(String appName) {
        return switch (appName) {
            case "Google Pay" -> gpayBalance;
            case "PhonePe" -> phonepeBalance;
            case "Paytm" -> paytmBalance;
            default -> 0;
        };
    }

    public int getPin(String appName) {
        return switch (appName) {
            case "Google Pay" -> gpayPin;
            case "PhonePe" -> phonepePin;
            case "Paytm" -> paytmPin;
            default -> 0;
        };
    }

    public void updateBalance(String appName, double newBalance) {
        switch (appName) {
            case "Google Pay" -> gpayBalance = newBalance;
            case "PhonePe" -> phonepeBalance = newBalance;
            case "Paytm" -> paytmBalance = newBalance;
        }
    }
}

// Hostel class
class Hostel implements Manageable {
    String name;
    String area;
    String type; // "Girls" or "Boys"
    String phoneNumber;
    String[] sharingOptions;
    double[] prices;
    ArrayList<String> members;

    public Hostel(String name, String area, String type, String phoneNumber, String[] sharingOptions, double[] prices, ArrayList<String> members) {
        this.name = name;
        this.area = area;
        this.type = type;
        this.phoneNumber = phoneNumber;
        this.sharingOptions = sharingOptions;
        this.prices = prices;
        this.members = members;
    }

    @Override
    public void displayDetails() {
        System.out.println("Hostel: " + name + " (" + type + ")");
        System.out.println("Area: " + area);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Sharing Options:");
        for (int i = 0; i < sharingOptions.length; i++) {
            System.out.println("  - " + sharingOptions[i] + " (Rs. " + prices[i] + ")");
        }
        System.out.println("Members (" + members.size() + "): " + members);
    }
}

// Login System Class
class LoginSystem {
    private Scanner sc = new Scanner(System.in);
    private Random random = new Random();
    private ArrayList<AdminAccount> admins = new ArrayList<>();
    private ArrayList<UserAccount> users = new ArrayList<>();
    private ArrayList<Hostel> hostels = initializeHostels();

    public LoginSystem() {
        // Pre-populated admins
        admins.add(new AdminAccount("Akhila", "1234"));
        admins.add(new AdminAccount("Charithavya", "1234"));
        admins.add(new AdminAccount("Ra", "5678"));
        admins.add(new AdminAccount("Cherry", "9012"));
        admins.add(new AdminAccount("Bharath", "1111"));
        admins.add(new AdminAccount("Ajay", "2222"));
        admins.add(new AdminAccount("Neelima", "3333"));
        admins.add(new AdminAccount("Sandya", "4444"));
        admins.add(new AdminAccount("Pravalika", "5555"));
        admins.add(new AdminAccount("Harsha", "6666"));
        admins.add(new AdminAccount("Kiran", "7777"));

        // Pre-populated users
        users.add(new UserAccount("Vinay", "12"));
        users.add(new UserAccount("Divya", "21"));
        users.add(new UserAccount("Sravan", "34"));
        users.add(new UserAccount("Likitha", "43"));
        users.add(new UserAccount("Mounika", "56"));
        users.add(new UserAccount("Nikhil", "65"));
        users.add(new UserAccount("Naveen", "78"));
        users.add(new UserAccount("Teja", "87"));
        users.add(new UserAccount("Sravani", "90"));
        users.add(new UserAccount("Pooja", "09"));
        users.add(new UserAccount("Vishnu", "11"));
    }

    public void mainMenu() {
        while (true) {
            System.out.println("\n--- Hostel Finding & Food Management System ---");
            System.out.println("1. Admin Login");
            System.out.println("2. User Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> adminMenu();
                case 2 -> userMenu();
                case 3 -> {
                    System.out.println("Thank you!");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void adminMenu() {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Create Admin Account");
            System.out.println("2. Login");
            System.out.println("3. Back");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> createAdminAccount();
                case 2 -> loginAccount(admins, true);
                case 3 -> {
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void userMenu() {
        while (true) {
            System.out.println("\n--- User Menu ---");
            System.out.println("1. Create User Account");
            System.out.println("2. Login");
            System.out.println("3. Back");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> createUserAccount();
                case 2 -> loginAccount(users, false);
                case 3 -> {
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void createAdminAccount() {
        System.out.print("Enter New Admin Name: ");
        String name = sc.nextLine();
        String pass = generatePassword();
        admins.add(new AdminAccount(name, pass));
        System.out.println("Admin Account Created Successfully. Generated Password: " + pass);
    }

    private void createUserAccount() {
        System.out.print("Enter New User Name: ");
        String name = sc.nextLine();
        String pass = generatePassword();
        users.add(new UserAccount(name, pass));
        System.out.println("User Account Created Successfully. Generated Password: " + pass);
    }

    private String generatePassword() {
        int num = 1000 + random.nextInt(9000);
        return String.valueOf(num);
    }

    private <T extends Account> void loginAccount(ArrayList<T> accounts, boolean isAdmin) {
        int attempts = 0;
        while (attempts < 3) {
            System.out.print("Enter Username: ");
            String name = sc.nextLine();
            System.out.print("Enter Password: ");
            String pass = sc.nextLine();

            boolean success = false;
            for (Account acc : accounts) {
                if (acc.verifyLogin(name, pass)) {
                    System.out.println("Login Successful. Welcome " + acc.getUsername());
                    if (isAdmin) {
                        adminDashboard();
                    } else {
                        userDashboard((UserAccount) acc);
                    }
                    success = true;
                    break;
                }
            }

            if (success) return;

            attempts++;
            System.out.println("Invalid credentials. Attempts remaining: " + (3 - attempts));
        }
        System.out.println("Exceeded Number Of Attempts.");
    }

    private void adminDashboard() {
        System.out.println("Admin Dashboard: View members, rooms, or manage food (Not implemented yet).");
        // Placeholder for admin functionality
    }

    private void userDashboard(UserAccount user) {
        while (true) {
            System.out.println("\n--- User Dashboard ---");
            System.out.println("1. Hostel Finding");
            System.out.println("2. Food Management Voting");
            System.out.println("3. Logout");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> hostelFinding(user);
                case 2 -> System.out.println("Food Management Voting: Not implemented yet.");
                case 3 -> {
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void hostelFinding(UserAccount user) {
        String[] areaNames = {"Ameerpet", "KPHB", "Kukatpally", "JNTU", "Madhapur"};
        Area[] areas = {new Ameerpet(), new KPHB(), new Kukatpally(), new JNTU(), new Madhapur()};
        while (true) {
            System.out.println("\n--- Hostel Finding ---");
            System.out.println("Select an area:");
            for (int i = 0; i < areaNames.length; i++) {
                System.out.println((i + 1) + ". " + areaNames[i]);
            }
            System.out.println((areaNames.length + 1) + ". Go Back");
            System.out.print("Choose an option: ");
            int areaChoice = sc.nextInt();
            sc.nextLine();

            if (areaChoice == areaNames.length + 1) break;

            if (areaChoice >= 1 && areaChoice <= areaNames.length) {
                areas[areaChoice - 1].listHostels(hostels, sc, user);
            } else {
                System.out.println("Invalid area. Try again.");
            }
        }
    }

    private void makePayment(UserAccount user, double amount) {
        String[] upiApps = {"Google Pay", "PhonePe", "Paytm"};
        while (true) {
            System.out.println("\n--- Choose UPI App ---");
            for (int i = 0; i < upiApps.length; i++) {
                System.out.println((i + 1) + ". " + upiApps[i]);
            }
            System.out.println((upiApps.length + 1) + ". Go Back");
            System.out.print("Enter your choice: ");
            int appChoice = sc.nextInt();
            sc.nextLine();

            if (appChoice == upiApps.length + 1) return;

            if (appChoice >= 1 && appChoice <= upiApps.length) {
                String appName = upiApps[appChoice - 1];
                while (true) {
                    System.out.println("\n--- " + appName + " ---");
                    System.out.println("1. Check Balance");
                    System.out.println("2. Add Funds");
                    System.out.println("3. Make Payment (Rs. " + amount + ")");
                    System.out.println("4. Go Back");
                    System.out.print("Enter your choice: ");
                    int option = sc.nextInt();
                    sc.nextLine();

                    switch (option) {
                        case 1 -> System.out.println("Available Balance in " + appName + ": Rs. " + user.getBalance(appName));
                        case 2 -> {
                            System.out.print("Enter amount to add: Rs. ");
                            double addAmount = sc.nextDouble();
                            sc.nextLine();
                            if (addAmount > 0) {
                                user.updateBalance(appName, user.getBalance(appName) + addAmount);
                                System.out.println("Rs. " + addAmount + " added successfully.");
                                System.out.println("New Balance: Rs. " + user.getBalance(appName));
                            } else {
                                System.out.println("Invalid amount.");
                            }
                        }
                        case 3 -> {
                            if (amount <= 0) {
                                System.out.println("Invalid amount.");
                                return;
                            }
                            if (amount > user.getBalance(appName)) {
                                System.out.println("Insufficient balance.");
                                return;
                            }

                            int attempts = 0;
                            boolean isPinCorrect = false;
                            int pin = user.getPin(appName);

                            while (attempts < 3) {
                                System.out.print("Enter " + appName + " PIN: ");
                                int enteredPin = sc.nextInt();
                                sc.nextLine();

                                if (enteredPin == pin) {
                                    isPinCorrect = true;
                                    break;
                                } else {
                                    attempts++;
                                    System.out.println("Incorrect PIN. Attempts left: " + (3 - attempts));
                                }
                            }

                            if (!isPinCorrect) {
                                System.out.println("Too many wrong attempts. Returning to dashboard.");
                                return;
                            }

                            int transactionId = 100000000 + random.nextInt(900000000);
                            user.updateBalance(appName, user.getBalance(appName) - amount);
                            System.out.println("Payment of Rs. " + amount + " successful via " + appName);
                            System.out.println("Transaction ID: " + transactionId);
                            System.out.println("New Balance: Rs. " + user.getBalance(appName));

                            System.out.print("Do you want a receipt? (yes/no): ");
                            String choice = sc.nextLine().toLowerCase();
                            if (choice.equals("yes")) {
                                System.out.println("\n--- Payment Receipt ---");
                                System.out.println("App Used      : " + appName);
                                System.out.println("Amount Paid   : Rs. " + amount);
                                System.out.println("Transaction ID: " + transactionId);
                                System.out.println("---------------------------");
                            }
                            return;
                        }
                        case 4 -> {
                            return;
                        }
                        default -> System.out.println("Invalid choice.");
                    }
                }
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private ArrayList<Hostel> initializeHostels() {
        ArrayList<Hostel> hostels = new ArrayList<>();
        // Sample names for members
        String[] sampleNames = {
            "Aarav", "Aisha", "Akash", "Ananya", "Arjun", "Avani", "Bhavya", "Chetan",
            "Deepika", "Dev", "Diya", "Esha", "Gaurav", "Ishaan", "Jaya", "Karan",
            "Kavya", "Krish", "Lakshmi", "Manish", "Meera", "Mohit", "Neha", "Nikhil",
            "Pooja", "Rahul", "Riya", "Rohan", "Saanvi", "Sachin", "Shalini", "Shiv",
            "Siddharth", "Sneha", "Suresh", "Tara", "Vikram", "Vinay", "Vishal", "Yash"
        };

        // Ameerpet
        ArrayList<String> ganeshMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) ganeshMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 1));
        hostels.add(new Hostel("Sri Sai Ganesh Hostel", "Ameerpet", "Girls", "9989746565",
                new String[]{"4-sharing: 7000", "5-sharing: 6500"}, new double[]{7000, 6500}, ganeshMembers));

        ArrayList<String> durgaMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) durgaMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 2));
        hostels.add(new Hostel("Durga Bhavani Ladies Hostel", "Ameerpet", "Girls", "9989746895",
                new String[]{"4-sharing: 7000", "5-sharing: 6500"}, new double[]{7000, 6500}, durgaMembers));

        ArrayList<String> balajiMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) balajiMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 3));
        hostels.add(new Hostel("Sri Chilkur Balaji Swamy Boys Hostel", "Ameerpet", "Boys", "8954349565",
                new String[]{"3-sharing: 7000", "4-sharing: 6000", "5-sharing: 5000"}, new double[]{7000, 6000, 5000}, balajiMembers));

        ArrayList<String> srivaniMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) srivaniMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 4));
        hostels.add(new Hostel("Om Srivani Boys Hostel", "Ameerpet", "Boys", "9704825492",
                new String[]{"3-sharing: 7500", "4-sharing: 6500", "5-sharing: 6000"}, new double[]{7500, 6500, 6000}, srivaniMembers));

        // KPHB
        ArrayList<String> nithyaMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) nithyaMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 5));
        hostels.add(new Hostel("Nithya PG Hostel for Women", "KPHB", "Girls", "9989864865",
                new String[]{"4-sharing: 8000", "5-sharing: 6500", "3-sharing: 9000"}, new double[]{8000, 6500, 9000}, nithyaMembers));

        ArrayList<String> aadhyaMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) aadhyaMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 6));
        hostels.add(new Hostel("Aadhya Womens PG", "KPHB", "Girls", "9868974656",
                new String[]{"4-sharing: 9000(AC)", "5-sharing: 7500(AC)"}, new double[]{9000, 7500}, aadhyaMembers));

        ArrayList<String> meghnaMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) meghnaMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 7));
        hostels.add(new Hostel("Meghna Hostel for Women", "KPHB", "Girls", "9888066565",
                new String[]{"4-sharing: 6000", "3-sharing: 7500"}, new double[]{6000, 7500}, meghnaMembers));

        ArrayList<String> rishiMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) rishiMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 8));
        hostels.add(new Hostel("Rishi Mens Hostel", "KPHB", "Boys", "9989746565",
                new String[]{"4-sharing: 6000", "5-sharing: 5500"}, new double[]{6000, 5500}, rishiMembers));

        ArrayList<String> rajaMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) rajaMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 9));
        hostels.add(new Hostel("Raja Rajeshwara Mens Hostel", "KPHB", "Boys", "9004866565",
                new String[]{"2-sharing: 8000", "4-sharing: 6500"}, new double[]{8000, 6500}, rajaMembers));

        // Kukatpally
        ArrayList<String> saiMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) saiMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 10));
        hostels.add(new Hostel("Sai Hostel Womens", "Kukatpally", "Girls", "9989746565",
                new String[]{"3-sharing: 7000", "5-sharing: 5500", "2-sharing: 7500"}, new double[]{7000, 5500, 7500}, saiMembers));

        ArrayList<String> aishwaryaLMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) aishwaryaLMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 11));
        hostels.add(new Hostel("Sri Aishwarya Ladies Hostel", "Kukatpally", "Girls", "8986746565",
                new String[]{"3-sharing: 8000", "4-sharing: 7000"}, new double[]{8000, 7000}, aishwaryaLMembers));

        ArrayList<String> manikantaMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) manikantaMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 12));
        hostels.add(new Hostel("Sai Manikanta Mens Hostel", "Kukatpally", "Boys", "9689746565",
                new String[]{"2-sharing: 8000", "5-sharing: 6500"}, new double[]{8000, 6500}, manikantaMembers));

        ArrayList<String> aishwaryaMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) aishwaryaMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 13));
        hostels.add(new Hostel("Sri Aishwarya Boys Hostel", "Kukatpally", "Boys", "9889746565",
                new String[]{"3-sharing: 9000(AC)", "5-sharing: 7500(AC)"}, new double[]{9000, 7500}, aishwaryaMembers));

        // JNTU
        ArrayList<String> swathiMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) swathiMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 14));
        hostels.add(new Hostel("Swathi Ladies Hostel", "JNTU", "Girls", "9989746565",
                new String[]{"4-sharing: 7000", "5-sharing: 6500"}, new double[]{7000, 6500}, swathiMembers));

        ArrayList<String> triveniMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) triveniMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 15));
        hostels.add(new Hostel("Triveni Ladies Deluxe Hostel", "JNTU", "Girls", "9989746565",
                new String[]{"4-sharing: 8000", "5-sharing: 6500"}, new double[]{8000, 6500}, triveniMembers));

        ArrayList<String> nandiniMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) nandiniMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 16));
        hostels.add(new Hostel("Nandini Boys Hostel", "JNTU", "Boys", "9989746565",
                new String[]{"4-sharing: 7000", "5-sharing: 6500"}, new double[]{7000, 6500}, nandiniMembers));

        ArrayList<String> krishnaMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) krishnaMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 17));
        hostels.add(new Hostel("Sai Krishna Deluxe Boys Hostel", "JNTU", "Boys", "9989746565",
                new String[]{"4-sharing: 8000", "5-sharing: 6500"}, new double[]{8000, 6500}, krishnaMembers));

        // Madhapur
        ArrayList<String> sunriseMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) sunriseMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 18));
        hostels.add(new Hostel("Sunrise PG for Women", "Madhapur", "Girls", "9876543210",
                new String[]{"3-sharing: 8000", "4-sharing: 7000"}, new double[]{8000, 7000}, sunriseMembers));

        ArrayList<String> lotusMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) lotusMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 19));
        hostels.add(new Hostel("Lotus Ladies Hostel", "Madhapur", "Girls", "9123456789",
                new String[]{"2-sharing: 9000", "3-sharing: 8000"}, new double[]{9000, 8000}, lotusMembers));

        ArrayList<String> greenParkMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) greenParkMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 20));
        hostels.add(new Hostel("Green Park Mens Hostel", "Madhapur", "Boys", "9123487654",
                new String[]{"3-sharing: 7500", "4-sharing: 6500"}, new double[]{7500, 6500}, greenParkMembers));

        ArrayList<String> blueDiamondMembers = new ArrayList<>();
        for (int i = 0; i < 30; i++) blueDiamondMembers.add(sampleNames[i % sampleNames.length] + (i / sampleNames.length + 21));
        hostels.add(new Hostel("Blue Diamond Boys Hostel", "Madhapur", "Boys", "9876123456",
                new String[]{"2-sharing: 8500", "3-sharing: 7500"}, new double[]{8500, 7500}, blueDiamondMembers));

        return hostels;
    }
}

// Area implementations
class Ameerpet implements Area {
    @Override
    public void listHostels(ArrayList<Hostel> hostels, Scanner sc, UserAccount user) {
        displayHostels(hostels, "Ameerpet", sc, user);
    }
}

class KPHB implements Area {
    @Override
    public void listHostels(ArrayList<Hostel> hostels, Scanner sc, UserAccount user) {
        displayHostels(hostels, "KPHB", sc, user);
    }
}

class Kukatpally implements Area {
    @Override
    public void listHostels(ArrayList<Hostel> hostels, Scanner sc, UserAccount user) {
        displayHostels(hostels, "Kukatpally", sc, user);
    }
}

class JNTU implements Area {
    @Override
    public void listHostels(ArrayList<Hostel> hostels, Scanner sc, UserAccount user) {
        displayHostels(hostels, "JNTU", sc, user);
    }
}

class Madhapur implements Area {
    @Override
    public void listHostels(ArrayList<Hostel> hostels, Scanner sc, UserAccount user) {
        displayHostels(hostels, "Madhapur", sc, user);
    }
}

class HostelApp {
    private static LoginSystem system = new LoginSystem();

    public static void main(String[] args) {
        system.mainMenu();
    }

    private static void displayHostels(ArrayList<Hostel> hostels, String area, Scanner sc, UserAccount user) {
        LoginSystem loginSystem = new LoginSystem();
        while (true) {
            System.out.println("\n--- Hostels in " + area + " ---");
            System.out.println("1. Girls Hostels");
            System.out.println("2. Boys Hostels");
            System.out.println("3. Go Back");
            System.out.print("Choose an option: ");
            int typeChoice = sc.nextInt();
            sc.nextLine();

            if (typeChoice == 3) return;

            String type = (typeChoice == 1) ? "Girls" : (typeChoice == 2) ? "Boys" : null;
            if (type == null) {
                System.out.println("Invalid option. Try again.");
                continue;
            }

            ArrayList<Hostel> filteredHostels = new ArrayList<>();
            for (Hostel h : hostels) {
                if (h.area.equals(area) && h.type.equals(type)) {
                    filteredHostels.add(h);
                }
            }

            if (filteredHostels.isEmpty()) {
                System.out.println("No hostels found.");
                return;
            }

            for (int i = 0; i < filteredHostels.size(); i++) {
                System.out.println((i + 1) + ". " + filteredHostels.get(i).name);
            }
            System.out.println((filteredHostels.size() + 1) + ". Go Back");
            System.out.print("Select a hostel (or go back): ");
            int hostelChoice = sc.nextInt();
            sc.nextLine();

            if (hostelChoice == filteredHostels.size() + 1) return;

            if (hostelChoice >= 1 && hostelChoice <= filteredHostels.size()) {
                Hostel selectedHostel = filteredHostels.get(hostelChoice - 1);
                selectedHostel.displayDetails();
                System.out.println("\n1. Proceed to Payment");
                System.out.println("2. Go Back");
                System.out.print("Choose an option: ");
                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 2) continue;

                if (choice == 1) {
                    System.out.println("\nSelect sharing option for " + selectedHostel.name + ":");
                    for (int i = 0; i < selectedHostel.sharingOptions.length; i++) {
                        System.out.println((i + 1) + ". " + selectedHostel.sharingOptions[i] + " (Rs. " + selectedHostel.prices[i] + ")");
                    }
                    System.out.println((selectedHostel.sharingOptions.length + 1) + ". Go Back");
                    System.out.print("Choose an option: ");
                    int sharingChoice = sc.nextInt();
                    sc.nextLine();

                    if (sharingChoice == selectedHostel.sharingOptions.length + 1) continue;

                    if (sharingChoice >= 1 && sharingChoice <= selectedHostel.sharingOptions.length) {
                        double amount = selectedHostel.prices[sharingChoice - 1];
                        loginSystem.makePayment(user, amount);
                    } else {
                        System.out.println("Invalid option. Try again.");
                    }
                }
            } else {
                System.out.println("Invalid hostel. Try again.");
            }
        }
    }
}