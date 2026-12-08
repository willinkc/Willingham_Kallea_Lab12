import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import static java.nio.file.StandardOpenOption.CREATE;

public class DataSaver {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<>();

        boolean done = false;

        do {
            String firstName = SafeInput.getNonZeroLenString(in, "Enter first name");
            String lastName = SafeInput.getNonZeroLenString(in, "Enter last name");
            String id = SafeInput.getRegExString(in, "Enter 6 digit ID", "\\d{6}");
            String email = SafeInput.getNonZeroLenString(in, "Enter email");
            int year = SafeInput.getRangedInt(in, "Enter year of birth", 1000, 2026);

            String record = firstName + ", " + lastName + ", " + id + ", " + email + ", " + year;

            records.add(record);

            done = SafeInput.getYNConfirm(in, "Are you finished entering records");

        } while (!done);

        String fileName = SafeInput.getNonZeroLenString(in, "Enter file name");

        File file = new File(System.getProperty("user.dir") + "/src/" + fileName + ".csv");
        Path filePath = file.toPath();

        try {
            OutputStream out = new BufferedOutputStream(Files.newOutputStream(filePath, CREATE, java.nio.file.StandardOpenOption.TRUNCATE_EXISTING));
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out));

            for (String record : records) {
                writer.write(record);
                writer.newLine();
            }

            writer.close();

            System.out.println("File saved successfully!");
        }
        catch (IOException e) {
            System.out.println("File error occurred");
        }
    }
}
