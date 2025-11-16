import java.util.*;

// ===================== SHOWTIME CLASS =====================

class Showtime {
    String time;
    String[] seats;

    public Showtime(String time, int totalSeats) {
        this.time = time;
        this.seats = new String[totalSeats];
        Arrays.fill(seats, "O");
    }

    public void displaySeats() {
        System.out.println("\nSeat Map for " + time + ":");
        for (int i = 0; i < seats.length; i++) {
            System.out.print((i + 1) + ":" + seats[i] + "   ");
            if ((i + 1) % 10 == 0) System.out.println();
        }
        System.out.println();
    }

    public boolean bookSeat(int seatNo) {
        if (seats[seatNo - 1].equals("X")) return false;
        seats[seatNo - 1] = "X";
        return true;
    }

    public boolean cancelSeat(int seatNo) {
        if (seats[seatNo - 1].equals("O")) return false;
        seats[seatNo - 1] = "O";
        return true;
    }
}


// ===================== MOVIE CLASS =====================

class Movie {
    String title;
    ArrayList<Showtime> showtimes = new ArrayList<>();

    public Movie(String title) {
        this.title = title;
    }

    public void addShowtime(Showtime st) {
        showtimes.add(st);
    }

    public void display() {
        System.out.println("\nMovie: " + title);
        for (int i = 0; i < showtimes.size(); i++) {
            System.out.println((i + 1) + ". " + showtimes.get(i).time);
        }
    }
}


// ===================== THEATER CLASS =====================

class Theater {
    String name;
    ArrayList<String> locations = new ArrayList<>();

    public Theater(String name) {
        this.name = name;
    }

    public void addLocation(String loc) {
        locations.add(loc);
    }

    public void displayLocations() {
        System.out.println("\nLocations for " + name + ":");
        for (int i = 0; i < locations.size(); i++) {
            System.out.println((i + 1) + ". " + locations.get(i));
        }
    }
}


// ===================== SNACK MENU CLASS =====================

class SnackMenu {

    static Map<String, Integer> menu = new LinkedHashMap<>();

    static {

        // Popcorn - Multiplex Pricing
        menu.put("Popcorn Salted (Small)", 350);
        menu.put("Popcorn Salted (Medium)", 450);
        menu.put("Popcorn Salted (Large)", 550);

        menu.put("Popcorn Caramel (Small)", 450);
        menu.put("Popcorn Caramel (Medium)", 550);
        menu.put("Popcorn Caramel (Large)", 650);

        menu.put("Popcorn Peri-Peri (Small)", 400);
        menu.put("Popcorn Peri-Peri (Medium)", 500);
        menu.put("Popcorn Peri-Peri (Large)", 600);

        // Food
        menu.put("Veg Burger", 250);
        menu.put("Cheese Burger", 300);
        menu.put("Pizza Margherita", 450);
        menu.put("Pizza Cheese Burst", 550);
        menu.put("White Sauce Pasta", 350);
        menu.put("Red Sauce Pasta", 350);
        menu.put("French Fries", 220);
        menu.put("Peri Peri Fries", 260);

        // Beverages
        menu.put("Cold Drink (Medium)", 180);
        menu.put("Cold Drink (Large)", 220);
        menu.put("Tea", 120);
        menu.put("Hot Coffee", 180);
        menu.put("Cold Coffee", 220);
        menu.put("Mineral Water Bottle", 60);
    }

    public static int showMenuAndGetBill(Scanner sc, Map<String, Integer> orderDetails) {

        while (true) {
            System.out.println("\n===== SNACK MENU =====");

            int index = 1;
            for (String item : menu.keySet()) {
                System.out.println(index + ". " + item + " - Rs " + menu.get(item));
                index++;
            }
            System.out.println(index + ". Done Ordering");

            System.out.print("Choose item: ");
            int choice = sc.nextInt();

            if (choice == index) break;

            if (choice <= 0 || choice > menu.size()) {
                System.out.println("Invalid choice!");
                continue;
            }

            String selectedItem = (String) menu.keySet().toArray()[choice - 1];
            int price = menu.get(selectedItem);

            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();

            int total = price * qty;

            orderDetails.put(selectedItem + " (x" + qty + ")", total);

            System.out.println(selectedItem + " added! Total = Rs " + total);
        }

        int total = 0;
        for (String key : orderDetails.keySet()) {
            total += orderDetails.get(key);
        }

        return total;
    }

    public static void printSnackBill(Map<String, Integer> orderDetails) {
        System.out.println("\n===== SNACK BILL =====");
        for (String key : orderDetails.keySet()) {
            System.out.println(key + " - Rs " + orderDetails.get(key));
        }
    }
}


// ===================== MAIN PROGRAM =====================

public class MovieBookingSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Movie> movies = new ArrayList<>();
    static ArrayList<Theater> theaters = new ArrayList<>();

    public static void main(String[] args) {

        seedTheaters();
        seedMovies();

        while (true) {

            // ====== THEATER CHOOSING ======
            System.out.println("\n===== THEATER CHAINS =====");
            for (int i = 0; i < theaters.size(); i++) {
                System.out.println((i + 1) + ". " + theaters.get(i).name);
            }

            System.out.print("Choose theater (0 to exit): ");
            int tChoice = sc.nextInt();
            if (tChoice == 0) break;

            Theater selectedTheater = theaters.get(tChoice - 1);
            selectedTheater.displayLocations();

            System.out.print("Choose location: ");
            int locChoice = sc.nextInt();
            String chosenLocation = selectedTheater.locations.get(locChoice - 1);

            System.out.println("\nSelected: " + selectedTheater.name + " - " + chosenLocation);


            // ====== MOVIE CHOOSING ======
            System.out.println("\n===== MOVIES =====");
            for (int i = 0; i < movies.size(); i++) {
                System.out.println((i + 1) + ". " + movies.get(i).title);
            }

            System.out.print("Choose movie: ");
            int movieChoice = sc.nextInt();
            Movie selectedMovie = movies.get(movieChoice - 1);

            selectedMovie.display();

            System.out.print("Choose showtime: ");
            int showChoice = sc.nextInt();

            Showtime selectedShow = selectedMovie.showtimes.get(showChoice - 1);

            int seatPrice = 350;
            int ticketTotal = 0;


            // ====== SEAT MENU ======
            while (true) {
                System.out.println("\n1. View Seats");
                System.out.println("2. Book Seat");
                System.out.println("3. Cancel Seat");
                System.out.println("4. Proceed to Snacks");
                System.out.print("Enter choice: ");
                int option = sc.nextInt();

                if (option == 1) selectedShow.displaySeats();

                else if (option == 2) {
                    System.out.print("Enter seat number: ");
                    int seat = sc.nextInt();
                    if (selectedShow.bookSeat(seat)) {
                        ticketTotal += seatPrice;
                        System.out.println("Seat booked!");
                    } else System.out.println("Seat already booked!");
                }

                else if (option == 3) {
                    System.out.print("Enter seat to cancel: ");
                    int seat = sc.nextInt();
                    if (selectedShow.cancelSeat(seat)) {
                        ticketTotal -= seatPrice;
                        System.out.println("Seat canceled!");
                    } else System.out.println("Seat was not booked!");
                }

                else if (option == 4) break;
            }


            // ====== SNACK ORDERING ======
            Map<String, Integer> snackOrder = new LinkedHashMap<>();
            int snackTotal = SnackMenu.showMenuAndGetBill(sc, snackOrder);


            // ====== BILLING ======
            SnackMenu.printSnackBill(snackOrder);

            System.out.println("\n===== FINAL BILL =====");
            System.out.println("Ticket Total : Rs " + ticketTotal);
            System.out.println("Snacks Total : Rs " + snackTotal);
            System.out.println("--------------------------");
            System.out.println("GRAND TOTAL : Rs " + (ticketTotal + snackTotal));
            System.out.println("===========================");
        }

        System.out.println("\nThank you for using Movie Booking System!");
    }

    // ====== MOVIES ======
    public static void seedMovies() {

        Movie m1 = new Movie("Avengers: Endgame");
        m1.addShowtime(new Showtime("10:00 AM", 30));
        m1.addShowtime(new Showtime("1:00 PM", 30));
        m1.addShowtime(new Showtime("4:00 PM", 30));

        Movie m2 = new Movie("Inception");
        m2.addShowtime(new Showtime("11:00 AM", 30));
        m2.addShowtime(new Showtime("2:00 PM", 30));

        Movie m3 = new Movie("Haq");
        m3.addShowtime(new Showtime("9:30 AM", 30));
        m3.addShowtime(new Showtime("12:30 PM", 30));

        Movie m4 = new Movie("War 2");
        m4.addShowtime(new Showtime("10:45 AM", 30));
        m4.addShowtime(new Showtime("3:00 PM", 30));

        Movie m5 = new Movie("Thamma");
        m5.addShowtime(new Showtime("1:15 PM", 30));
        m5.addShowtime(new Showtime("6:00 PM", 30));

        Movie m6 = new Movie("Baaghi 4");
        m6.addShowtime(new Showtime("9:00 AM", 30));
        m6.addShowtime(new Showtime("12:00 PM", 30));
        m6.addShowtime(new Showtime("5:00 PM", 30));

        Movie m7 = new Movie("Jolly LLB 3");
        m7.addShowtime(new Showtime("10:00 AM", 30));
        m7.addShowtime(new Showtime("1:00 PM", 30));

        movies.add(m1); movies.add(m2); movies.add(m3);
        movies.add(m4); movies.add(m5); movies.add(m6); movies.add(m7);
    }

    // ====== THEATERS ======
    public static void seedTheaters() {

        Theater pvr = new Theater("PVR");
        pvr.addLocation("Ambience Mall Gurugram");
        pvr.addLocation("DLF City Center Mall Gurugram");
        pvr.addLocation("MGF Mall Gurugram");
        pvr.addLocation("Elan Mercado Gurugram");

        Theater inox = new Theater("INOX");
        inox.addLocation("Sapphire Mall Sector 83 Gurugram");
        inox.addLocation("Ardee Mall Sector 52 Gurugram");

        Theater moviemax = new Theater("MovieMax");
        moviemax.addLocation("Ansal Plaza Gurugram");

        theaters.add(pvr);
        theaters.add(inox);
        theaters.add(moviemax);
    }
}