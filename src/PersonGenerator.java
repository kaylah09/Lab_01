import java.io.*;
import java.nio.file.*;
import static java.nio.file.StandardOpenOption.CREATE;
import java.util.ArrayList;
import java.util.Scanner;

public class PersonGenerator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Person> folks = new ArrayList<>();
        boolean done = false;
        do {
            String ID = SafeInput.getRegExString(in, "Enter the ID (6 digits)", "^\\d{6}$");
            String FirstName = SafeInput.getNonZeroLenString(in, "Enter first name");
            String LastName = SafeInput.getNonZeroLenString(in, "Enter last name");
            String Title = SafeInput.getNonZeroLenString(in, "Enter the title");
            int YOB = SafeInput.getRangedInt(in, "Enter the year of birth", 1000, 9999);
            folks.add(new Person(ID, FirstName, LastName, Title, YOB));
            done = SafeInput.getYNConfirm(in, "Are you done?");
        } while (!done);
        File workingDirectory = new File(System.getProperty("user.dir"));
        String outName = SafeInput.getNonZeroLenString(in, "Enter output filename (e.g., PersonTestData.txt)");
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\" + outName);
        try {
            OutputStream out = new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out));
            for (Person p : folks) {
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
