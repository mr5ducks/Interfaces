import javax.swing.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class ShortLister {
    public static void main(String[] args) {
    JFileChooser chooser = new JFileChooser();
    int result = chooser.showOpenDialog(null);
    if (result == JFileChooser.APPROVE_OPTION) {
        File file = chooser.getSelectedFile();
        Filter filter = new ShortWordFilter();
        try (Scanner input = new Scanner(file)) {
            System.out.println("Short words (length < 5):");
            while (input.hasNext()) {
            String word = input.next();
            word = word.replaceAll("[^a-zA-Z]", "");
            if (filter.accept(word) && !word.isEmpty()) {
            System.out.println(word);
            }
            }

            } catch (FileNotFoundException e) {
            System.out.println("File not found.");
            }
        }
    }
}
