import java.io.*;

import java.util.ArrayList;

import java.util.StringTokenizer;



// Week 7: Custom Exception class

class ClosetStorageException extends Exception {

    public ClosetStorageException(String message) {

        super(message);

    }

}



// Week 11 & 14: File Handling + Singleton Pattern (only one FileManager instance)

public class FileManager {

    private static FileManager instance;

    private static final String FILE_NAME = "closet_data.txt";



    private FileManager() {} // Private constructor for Singleton



    public static FileManager getInstance() {

        if (instance == null) {

            instance = new FileManager();

        }

        return instance;

    }



    // Week 7 & 11: File writing with throws & try-catch

    public void saveItems(ArrayList<ClothingItem> items) throws ClosetStorageException {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (ClothingItem item : items) {

                writer.write(item.toCSV());

                writer.newLine();

            }

        } catch (IOException e) {

            throw new ClosetStorageException("Failed to save closet data: " + e.getMessage());

        }

    }



    // Week 3, 4 & 11: ArrayList, StringTokenizer, and BufferedReader[cite: 1, 3]

    public ArrayList<ClothingItem> loadItems() {

        ArrayList<ClothingItem> list = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) return list;



        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                // Week 3: StringTokenizer to parse delimited records

                StringTokenizer st = new StringTokenizer(line, "|");

                if (st.countTokens() == 4) {

                    String name = st.nextToken();

                    String category = st.nextToken();

                    String color = st.nextToken();

                    String path = st.nextToken();

                    list.add(new ClothingItem(name, category, color, path));

                }

            }

        } catch (IOException e) {

            System.out.println("Error loading file: " + e.getMessage());

        }

        return list;

    }

}
