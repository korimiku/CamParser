package src.utils;

import java.io.File;
import java.io.FileWriter;
import java.util.List;

public class FileUtils {

    public static void writeToFile(File file, List<String> text) {
        try {
            FileWriter fw = new FileWriter(file);
            for(String string : text) {
                fw.write(string + "\n");
            }
            fw.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

}
