import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileInspector {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();

        File currentDirectory = new File(System.getProperty("user.dir") + "/src");
        chooser.setCurrentDirectory(currentDirectory);

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            Path filePath = selectedFile.toPath();

            try {
                InputStream in = new BufferedInputStream(Files.newInputStream(filePath));
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));

                String line;

                while ((line = reader.readLine()) != null) {
                    System.out.println(line);

                    lineCount++;
                    charCount += line.length();

                    if (!line.trim().isEmpty()) {
                        String[] words = line.trim().split("\\s+");
                        wordCount += words.length;
                    }
                }

                reader.close();

                System.out.println("\nFile Summary");
                System.out.println("File Name: " + selectedFile.getName());
                System.out.println("Number of Lines: " + lineCount);
                System.out.println("Number of Words: " + wordCount);
                System.out.println("Number of Characters: " + charCount);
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
