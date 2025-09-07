
import java.io.*;
import java.nio.file.*;
import static java.nio.file.StandardOpenOption.CREATE;
import java.util.ArrayList;
import java.util.Scanner;

public class ProductGenerator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Product> products = new ArrayList<>();
        boolean done = false;
        do {
            String id = SafeInput.getRegExString(in, "Enter Product ID (6 digits)", "^\\d{6}$");
            String name = SafeInput.getNonZeroLenString(in, "Enter product name");
            String desc = SafeInput.getNonZeroLenString(in, "Enter description");
            double cost = SafeInput.getDouble(in, "Enter cost (e.g., 125.00)");
            products.add(new Product(id, name, desc, cost));
            done = SafeInput.getYNConfirm(in, "Are you done?");
        } while (!done);
        File workingDirectory = new File(System.getProperty("user.dir"));
        String outName = SafeInput.getNonZeroLenString(in, "Enter output filename (e.g., ProductTestData.txt)");
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\" + outName);
        try {
            OutputStream out = new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out));
            for (Product p : products) {
                String rec = p.toCSV();
                writer.write(rec, 0, rec.length());
                writer.newLine();
            }
            writer.close();
            System.out.println("Data file written!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


