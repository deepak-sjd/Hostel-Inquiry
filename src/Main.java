import java.util.*;

class Room {
    int roomNumber;
    int seater;
    int fee;
    boolean isAC;

    public Room(int roomNumber, int seater, int fee, boolean isAC) {
        this.roomNumber = roomNumber;
        this.seater = seater;
        this.fee = fee;
        this.isAC = isAC;
    }

    @Override
    public String toString() {
        return "Room " + roomNumber + " (" + seater + "-Seater): ₹" + fee + "/year" + (isAC ? " [AC]" : " [Non-AC]");
    }
}

class Hostel {
    String name;
    List<Room> rooms;
    List<String> facilities;

    public Hostel(String name) {
        this.name = name;
        this.rooms = new ArrayList<>();
        this.facilities = new ArrayList<>();
        generateRooms();
        addFacilities();
    }

    private void generateRooms() {
        for (int i = 1; i <= 20; i++) {
            int seater;
            boolean isAC = false;
            if (i % 5 == 0) {
                seater = 5;
            } else if (i % 3 == 0) {
                seater = 4;
            } else {
                seater = 3;
                isAC = true;
            }

            int fee = switch (seater) {
                case 3 -> 150000;
                case 4 -> 120000;
                default -> 90000;
            };

            rooms.add(new Room(i, seater, fee, isAC));
        }
    }

    private void addFacilities() {
        facilities.add("🧺 Laundry Service");
        facilities.add("📶 High-Speed Wi-Fi");
        facilities.add("🏋️ Gym Access");
        facilities.add("📚 Study Room");
        facilities.add("🛡️ 24x7 Security");
        facilities.add("🧹 Daily Room Cleaning");
    }

    public void showRooms() {
        System.out.println("\n🛏️ Rooms in Hostel " + name + ":");
        for (Room room : rooms) {
            System.out.println("   - " + room);
        }
    }

    public void showFacilities() {
        System.out.println("\n🏢 Facilities in Hostel " + name + ":");
        for (String facility : facilities) {
            System.out.println("   - " + facility);
        }
    }
}

class MessMenu {
    Map<String, Map<String, String>> weeklyMenu;
    Map<String, String> timing;

    public MessMenu() {
        weeklyMenu = new LinkedHashMap<>();
        timing = new HashMap<>();
        initializeMenu();
    }

    private void initializeMenu() {
        timing.put("🍳 Breakfast", "8:00 AM - 9:30 AM");
        timing.put("🍛 Lunch", "12:30 PM - 2:00 PM");
        timing.put("🍽️ Dinner", "7:30 PM - 9:00 PM");

        weeklyMenu.put("Monday", Map.of(
                "🍳 Breakfast", "Poha, Tea",
                "🍛 Lunch", "Rajma Chawal, Salad",
                "🍽️ Dinner", "Paneer Butter Masala, Roti"
        ));
        weeklyMenu.put("Tuesday", Map.of(
                "🍳 Breakfast", "Idli Sambar, Coffee",
                "🍛 Lunch", "Chole Puri",
                "🍽️ Dinner", "Dal Makhani, Rice"
        ));
        weeklyMenu.put("Wednesday", Map.of(
                "🍳 Breakfast", "Aloo Paratha, Curd",
                "🍛 Lunch", "Fried Rice, Manchurian",
                "🍽️ Dinner", "Mix Veg, Roti"
        ));
        weeklyMenu.put("Thursday", Map.of(
                "🍳 Breakfast", "Upma, Chutney",
                "🍛 Lunch", "Kadhi Chawal",
                "🍽️ Dinner", "Shahi Paneer, Naan"
        ));
        weeklyMenu.put("Friday", Map.of(
                "🍳 Breakfast", "Bread Butter, Jam",
                "🍛 Lunch", "Aloo Chole, Rice",
                "🍽️ Dinner", "Veg Biryani, Raita"
        ));
        weeklyMenu.put("Saturday", Map.of(
                "🍳 Breakfast", "Chana Kulcha",
                "🍛 Lunch", "Pav Bhaji",
                "🍽️ Dinner", "Kofta Curry, Rice"
        ));
        weeklyMenu.put("Sunday", Map.of(
                "🍳 Breakfast", "Paneer Sandwich",
                "🍛 Lunch", "Veg Pulao, Pickle",
                "🍽️ Dinner", "Special Thali"
        ));
    }

    public void showMessDetails() {
        System.out.println("\n🍽️ Mess Timetable:");
        for (Map.Entry<String, String> entry : timing.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\n📅 Weekly Mess Menu:");
        for (Map.Entry<String, Map<String, String>> entry : weeklyMenu.entrySet()) {
            System.out.println("\n📆 " + entry.getKey());
            Map<String, String> meals = entry.getValue();
            for (Map.Entry<String, String> meal : meals.entrySet()) {
                System.out.println("   " + meal.getKey() + ": " + meal.getValue());
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Hostel> hostels = List.of(
                new Hostel("NC1"), new Hostel("NC2"), new Hostel("NC3"),
                new Hostel("NC4"), new Hostel("NC5"), new Hostel("NC6"),
                new Hostel("ZakirA"), new Hostel("ZakirB"), new Hostel("ZakirC"), new Hostel("ZakirD"),
                new Hostel("Sukhana"), new Hostel("Shivalik"), new Hostel("Tagore"), new Hostel("LC")
        );

        MessMenu mess = new MessMenu();

        while (true) {
            System.out.println("\n📋 Welcome to Chandigarh University Hostel Management System");
            System.out.println("1. 🏨 View Hostels");
            System.out.println("2. 🍴 View Mess Timetable & Menu");
            System.out.println("3. 🧾 View Hostel Facilities");
            System.out.println("4. ❌ Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> {
                    System.out.println("\n🏨 Chandigarh University Hostels:");
                    for (int i = 0; i < hostels.size(); i++) {
                        System.out.println((i + 1) + ". " + hostels.get(i).name);
                    }
                    System.out.print("\n🔸 Enter the room number to view room: ");
                    int hostelChoice = sc.nextInt();
                    if (hostelChoice >= 1 && hostelChoice <= hostels.size()) {
                        Hostel selectedHostel = hostels.get(hostelChoice - 1);
                        selectedHostel.showRooms();
                    } else {
                        System.out.println("❌ Invalid hostel number.");
                    }
                }
                case 2 -> mess.showMessDetails();
                case 3 -> {
                    System.out.println("\n🏨 Chandigarh University Hostels:");
                    for (int i = 0; i < hostels.size(); i++) {
                        System.out.println((i + 1) + ". " + hostels.get(i).name);
                    }
                    System.out.print("\n🔸 Enter the room number  to view its facilities: ");
                    int hostelChoice = sc.nextInt();
                    if (hostelChoice >= 1 && hostelChoice <= hostels.size()) {
                        Hostel selectedHostel = hostels.get(hostelChoice - 1);
                        selectedHostel.showFacilities();
                    } else {
                        System.out.println("❌ Invalid hostel number.");
                    }
                }
                case 4 -> {
                    System.out.println("👋 Exiting CU Hostel Management System. Bye!");
                    return;
                }
                default -> System.out.println("❌ Invalid choice.");
            }
        }
    }
}
