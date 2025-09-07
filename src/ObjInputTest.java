public class ObjInputTest {
    public static void main(String[] args) {
        SafeInputObj sio = new SafeInputObj();
        System.out.println("=== SafeInputObj Test ===");
        String id = sio.getRegExString("Enter ID (6 digits)", "^\\d{6}$");
        String first = sio.getNonZeroLenString("Enter first name");
        int yob = sio.getRangedInt("Enter year of birth", 1000, 9999);
        double cost = sio.getDouble("Enter a cost (e.g., 12.50)");
        boolean done = sio.getYNConfirm("Are you done?");
        System.out.println("Summary:");
        System.out.println("ID = " + id);
        System.out.println("FirstName = " + first);
        System.out.println("YOB = " + yob);
        System.out.println("Cost = " + String.format("%.2f", cost));
        System.out.println("Done = " + (done ? "Yes" : "No"));
    }
}
