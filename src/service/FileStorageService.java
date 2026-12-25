
package service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.IOException;

public class FileStorageService {

    private final String folderName = "data";

    // Save an object into a file
    public void saveObject(String fileName, Object object) {

        try {
            File folder = new File(folderName);

            if (!folder.exists()) {
                folder.mkdirs();
            }

            FileOutputStream fileOut =
                    new FileOutputStream(folderName + File.separator + fileName);

            ObjectOutputStream objectOut =
                    new ObjectOutputStream(fileOut);

            objectOut.writeObject(object);

            objectOut.close();
            fileOut.close();

            System.out.println(fileName + " saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving " + fileName);
            e.printStackTrace();
        }
    }

    // Load an object from a file
    public Object loadObject(String fileName) {

        File file = new File(folderName + File.separator + fileName);

        if (!file.exists()) {
            return null;
        }

        try {
            FileInputStream fileIn = new FileInputStream(file);

            ObjectInputStream objectIn =
                    new ObjectInputStream(fileIn);

            Object object = objectIn.readObject();

            objectIn.close();
            fileIn.close();

            System.out.println(fileName + " loaded successfully!");

            return object;

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading " + fileName);
            e.printStackTrace();
            return null;
        }
    }
}
