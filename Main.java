public class Main {
    public static void main(String[] args) {
        StudentRegistration registration = new StudentRegistration();

        // Uji coba 1: Sukses
        try {
            System.out.println("--- Test 1: Data Valid ---");
            registration.register("Alivia", 20);
        } catch (InvalidNameException | InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Uji coba 2: Nama Kosong
        try {
            System.out.println("\n--- Test 2: Nama Kosong ---");
            registration.register("", 22);
        } catch (InvalidNameException e) {
            System.out.println("Caught Custom Error: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("Caught Custom Error: " + e.getMessage());
        }

        // Uji coba 3: Umur di bawah 16
        try {
            System.out.println("\n--- Test 3: Umur Tidak Valid ---");
            registration.register("jaeje", 15);
        } catch (InvalidNameException e) {
            System.out.println("Caught Custom Error: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("Caught Custom Error: " + e.getMessage());
        }
    }
}