
import javax.swing.JFileChooser;
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;

public class PersonReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser(new File(System.getProperty("user.dir")));
        chooser.setDialogTitle("Select Person CSV (e.g., PersonTestData.txt)");
        if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file selected. Exiting.");
            return;
        }
        Path file = chooser.getSelectedFile().toPath();
        ArrayList<Person> people = new ArrayList<>();
        try {
            InputStream in = new BufferedInputStream(Files.newInputStream(file));
            BufferedReader reader = new BufferedReader(new InputStreamReader(in));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] f = line.split("\\s*,\\s*");
                if (f.length != 5) continue;
                String id = f[0], first = f[1], last = f[2], title = f[3];
                int yob = Integer.parseInt(f[4]);
                people.add(new Person(id, first, last, title, yob));
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
        System.out.printf("%-8s %-14s %-14s %-8s %s%n", "ID", "Firstname", "Lastname", "Title", "YOB");
        System.out.println("==============================================================");
        for (Person p : people) {
            System.out.printf("%-8s %-14s %-14s %-8s %d%n", p.getID(), p.getFirstName(), p.getLastName(), p.getTitle(), p.getYOB());
        }
        System.out.println("--------------------------------------------------------------");
        System.out.println("Records shown: " + people.size());
    }
}
