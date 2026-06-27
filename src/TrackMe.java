import java.util.*;

// Main class for the TrackMe system
public class TrackMe {
    // Scanner for user input
    static Scanner scanner = new Scanner(System.in);

    // Map to store paired devices using device name as key
    static Map<String, Device> pairedDevices = new HashMap<>();

    // Default and maximum range for proximity alerts
    static final int DEFAULT_RANGE = 10;
    static int currentRange = DEFAULT_RANGE;
    static final int MAX_RANGE = 50;

    // Entry point of the application
    public static void main(String[] args) {
        // Display main menu in a loop
        while (true) {
            System.out.println("\n---------------- TrackMe System ----------------");
            System.out.println("Select an option to continue:");
            System.out.println("1. Create Account");
            System.out.println("2. Manage Devices");
            System.out.println("3. Set Proximity Alerts");
            System.out.println("4. Exit");
            System.out.println("------------------------------------------------");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1": userValidationMenu(); break;   // Account creation
                case "2": deviceManagementMenu(); break;  // Manage devices
                case "3": proximityAlertMenu(); break;    // Set alert range
                case "4":
                    System.out.println("Exiting TrackMe...\n");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // --- User Account Validation ---
    static void userValidationMenu() {
        System.out.println("\n------------------------------------------------");
        System.out.println("           <<< User Registration >>>");
        System.out.println("------------------------------------------------");

        // Prompt and validate username
        while(true) {
            System.out.print("Enter username: ");
            String username = scanner.nextLine();
            if (isValidUsername(username)) {
                break;
            } else {
                System.out.println("Invalid username. Try again.");
            }
        }

        // Prompt and validate password
        while(true){
            System.out.println("Password must contain:\n- Uppercase letter\n- Lowercase letter" +
                    "\n- Number\n- Special character\n- 6–20 characters");
            System.out.print("Enter password: ");
            String password = scanner.nextLine();
            if(isValidPassword(password)){
                break;
            }else{
                System.out.println("Invalid password. Try again.\n");
            }
        }

        // Prompt and validate phone number
        while(true){
            System.out.print("Enter phone number (8 digits): ");
            String phone = scanner.nextLine();
            if(isValidPhoneNumber(phone)){
                break;
            }else{
                System.out.println("Invalid phone number. Try again.\n");
            }
        }

        // Prompt and validate email
        while(true){
            System.out.print("Enter email: ");
            String email = scanner.nextLine();
            if(isValidEmail(email)){
                break;
            }else{
                System.out.println("Invalid email. Try again.\n");
            }
        }

        System.out.println("Account created successfully.");
    }

    // --- Device Management Menu ---
    static void deviceManagementMenu() {
        System.out.println("\n------------------------------------------------");
        System.out.println("           <<< Manage Devices >>>");
        System.out.println("------------------------------------------------");
        System.out.println("1. Pair\n2. Unpair\n3. List");
        System.out.print("Choose an option: ");
        String choice = scanner.nextLine();

        switch (choice) {
            case "1": pairDevice(); break;    // Pair a device
            case "2": unpairDevice(); break;  // Unpair a device
            case "3": listDevices(); break;   // Show paired devices
            default: System.out.println("Invalid option.");
        }
    }

    // Adds a new device to the paired list
    static void pairDevice() {
        System.out.print("Enter device name: ");
        String name = scanner.nextLine();
        if (pairedDevices.containsKey(name)) {
            System.out.println("Device already paired.");
        } else {
            int battery = new Random().nextInt(101); // Random battery % between 0-100
            pairedDevices.put(name, new Device(name, true, battery));
            System.out.println(name + " paired successfully.");
        }
    }

    // Removes a paired device by name
    static void unpairDevice() {
        System.out.print("Enter device name to unpair: ");
        String name = scanner.nextLine();
        if (pairedDevices.remove(name) != null) {
            System.out.println(name + " unpaired.");
        } else {
            System.out.println("Device not found.");
        }
    }

    // Lists all currently paired devices
    static void listDevices() {
        if (pairedDevices.isEmpty()) {
            System.out.println("No paired devices.");
        } else {
            System.out.println("Paired Devices:");
            for (String name : pairedDevices.keySet()) {
                System.out.println("- " + name);
            }
        }
    }

    // --- Proximity Alert Menu ---
    static void proximityAlertMenu() {
        System.out.println("\n------------------------------------------------");
        System.out.println("           <<< Set Proximity Alert >>>");
        System.out.println("------------------------------------------------");
        System.out.println("1. Set custom range");
        System.out.println("2. Reset to default (" + DEFAULT_RANGE + "m)");
        System.out.print("Choose an option: ");
        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                // Prompt for and set a custom alert range
                System.out.print("Enter alert range (max " + MAX_RANGE + "m): ");
                int range = Integer.parseInt(scanner.nextLine());
                if (!isValidRange(range)) {
                    System.out.println("Invalid range.");
                } else {
                    currentRange = range;
                    System.out.println("Alert range set to " + currentRange + " meters.");
                }
                break;

            case "2":
                // Reset to default range
                currentRange = DEFAULT_RANGE;
                System.out.println("Alert range reset to default: " + currentRange + " meters.");
                break;

            default:
                System.out.println("Invalid option.");
        }
    }

    // --- Utility Validation Methods ---

    // Check if username is alphanumeric and 6–18 characters long
    static boolean isValidUsername(String username) {
        return username.matches("^[a-zA-Z0-9]{6,18}$");
    }

    // Check if password meets strength criteria
    static boolean isValidPassword(String password) {
        return password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{6,20}$");
    }

    // Check if phone number is exactly 8 digits
    static boolean isValidPhoneNumber(String phone) {
        return phone.matches("^\\d{8}$");
    }

    // Check if email matches a basic email pattern
    static boolean isValidEmail(String email) {
        return email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    }

    // Check if proximity range is within 1–MAX_RANGE
    static boolean isValidRange(int r) {
        return r > 0 && r <= MAX_RANGE;
    }

    // Determine if distance exceeds the alert range
    static boolean isOutOfRange(int distance, int setRange) {
        return distance > setRange;
    }

    // --- Device Class ---
    // Represents a device with name, connection status, and battery level
    static class Device {
        String name;
        boolean connected;
        int battery;

        // Constructor for device
        Device(String name, boolean connected, int battery) {
            this.name = name;
            this.connected = connected;
            this.battery = battery;
        }
    }
}

