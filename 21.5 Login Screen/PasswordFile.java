import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class PasswordFile {
    private File file;

    public PasswordFile(String path) {
        file = new File(path);
    }

    public void load(PasswordStore store) throws FileNotFoundException {
        if (!file.exists()) {
            return;
        }
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                int comma = line.lastIndexOf(',');
                if (comma > 0) {
                    store.restore(line.substring(0, comma),
                        line.substring(comma + 1));
                }
            }
        }
    }

    public void save(PasswordStore store) throws FileNotFoundException {
        // YOUR CODE HERE: one username,hash line per account
    }
}
