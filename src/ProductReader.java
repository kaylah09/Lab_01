

import javax.swing.JFileChooser;
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;

public class ProductReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser(new File(System.getProperty("user.dir")));
        chooser.setDialogTitle("Select Product CSV (e.g., ProductTestData.txt)");
        if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file selected. Exiting.");
            return;
        }
        Path file = chooser.getSelectedFile().toPath();
        ArrayList<Product> items = new ArrayList<>();
        try {
            InputStream in = new BufferedInputStream(Files.newInputStream(file));
            BufferedReader reader = new BufferedReader(new InputStreamReader(in));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] f = line.split("\\s*,\\s*");
                if (f.length != 4) continue;
                String id = f[0], name = f[1], desc = f[2];
                double cost = Double.parseDouble(f[3]);
                items.add(new Product(id, name, desc, cost));
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
        System.out.printf("%-8s %-16s %-32s %s%n", "ID", "Name", "Description", "Cost");
        System.out.println("=======================================================================");
        for (Product p : items) {
            System.out.printf("%-8s %-16s %-32s %.2f%n", p.getID(), p.getName(), p.getDescription(), p.getCost());
        }
        System.out.println("-----------------------------------------------------------------------");
        System.out.println("Records shown: " + items.size());
    }
}
