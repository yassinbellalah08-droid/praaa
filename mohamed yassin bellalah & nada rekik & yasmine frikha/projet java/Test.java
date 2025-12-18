public class Test {
    public static void main(String[] args) {
        System.out.println("=== USER TEST ===");

        UserDAO.insertUser("Bellalah", "Yassin", "yassin@example.com", "12345678", "Microsoft"); // make sure password >= 8 chars

        boolean exists = UserDAO.checkUser("yassin@example.com", "12345678");
        if (exists) {
            System.out.println("User yassin@example.com exists and password is correct!");
        } else {
            System.out.println("User not found or password incorrect.");
        }

        System.out.println("\n=== ACTIVITY TEST ===");

        ActivityDAO.insertActivity("Running", "Cardio", "2025-12-18", 1); // assuming user id 1 exists
        ActivityDAO.getActivitiesByUser(1);
    }
}
