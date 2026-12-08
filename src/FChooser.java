import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class FChooser {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();

        File currentDirectory = new File(System.getProperty("user.dir") + "/src");
        chooser.setCurrentDirectory(currentDirectory);

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            Path filePath = selectedFile.toPath();

            try {
                InputStream in = new BufferedInputStream(Files.newInputStream(filePath));
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));

                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }

                reader.close();
            }
            catch (IOException e) {
                System.out.println("File error occurred");
            }
        }
        else {
            JOptionPane.showMessageDialog(null, "Please select a file");
        }
    }
}
