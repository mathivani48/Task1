package Task1;

import java.io.*;
import java.util.Scanner;

/**
 * FileUtilityDemo
 * This Java class demonstrates basic file handling operations: 
 * writing (creating), reading, and modifying a text file.
 */

public class FileHandlingDemo {

	    // Define the filename for all operations
	    private static final String FILENAME = "sample_document.txt";

	    public static void main(String[] args) {
	        // 1. Demonstrate Writing/Creating a File
	        System.out.println("--- 1. WRITE Operation (Create File) ---");
	        String initialContent = "Hello, world! This is the initial content.\n"
	                              + "We will now demonstrate file reading and modification.\n"
	                              + "This line will be targeted for replacement.";
	        writeFile(initialContent, false); // false means overwrite, effectively creating/resetting the file

	        // 2. Demonstrate Reading a File
	        System.out.println("\n--- 2. READ Operation ---");
	        String fileContent = readFile();
	        System.out.println("Content of the file:\n" + fileContent);

	        // 3. Demonstrate Modifying a File (Replace a specific word/phrase)
	        System.out.println("\n--- 3. MODIFY Operation (In-Place Replacement) ---");
	        String oldPhrase = "targeted for replacement";
	        String newPhrase = "**successfully modified**";
	        modifyFile(oldPhrase, newPhrase);

	        // 4. Verify Modification by Reading Again
	        System.out.println("\n--- 4. READ Operation (Verification) ---");
	        String modifiedContent = readFile();
	        System.out.println("Content of the file after modification:\n" + modifiedContent);
	        
	        // 5. Clean up - Optional: delete the file
	        // deleteFile();
	    }

	    /**
	     * Writes content to the specified file.
	     * @param content The string content to write.
	     * @param append If true, content is appended; otherwise, the file is overwritten.
	     */
	    public static void writeFile(String content, boolean append) {
	        try (FileWriter writer = new FileWriter(FILENAME, append)) {
	            writer.write(content);
	            System.out.println("Successfully " + (append ? "appended" : "wrote") + " content to " + FILENAME);
	        } catch (IOException e) {
	            System.err.println("An error occurred during writing: " + e.getMessage());
	        }
	    }

	    /**
	     * Reads and returns the entire content of the specified file.
	     * @return The complete content of the file as a String.
	     */
	    public static String readFile() {
	        StringBuilder content = new StringBuilder();
	        try (BufferedReader reader = new BufferedReader(new FileReader(FILENAME))) {
	            String line;
	            while ((line = reader.readLine()) != null) {
	                content.append(line).append("\n");
	            }
	        } catch (FileNotFoundException e) {
	            System.err.println("File not found: " + FILENAME);
	            return "";
	        } catch (IOException e) {
	            System.err.println("An error occurred during reading: " + e.getMessage());
	            return "";
	        }
	        return content.toString();
	    }

	    /**
	     * Modifies the file by replacing a specific old phrase with a new phrase.
	     * This is done by reading the whole file, performing the replacement in memory, 
	     * and writing the entire modified content back.
	     * @param oldPhrase The phrase to search for.
	     * @param newPhrase The phrase to replace the oldPhrase with.
	     */
	    public static void modifyFile(String oldPhrase, String newPhrase) {
	        // 1. Read the entire content
	        String fileContent = readFile();
	        if (fileContent.isEmpty()) {
	            System.out.println("Modification skipped. File is empty or could not be read.");
	            return;
	        }

	        // 2. Modify the content in memory
	        String modifiedContent = fileContent.replaceAll(oldPhrase, newPhrase);
	        
	        // Check if a replacement actually happened
	        if (modifiedContent.equals(fileContent)) {
	             System.out.println("Modification failed: Phrase '" + oldPhrase + "' not found.");
	             return;
	        }

	        // 3. Write the modified content back (overwriting the original)
	        writeFile(modifiedContent, false); 
	        System.out.println("Successfully modified file: Replaced '" + oldPhrase + "' with '" + newPhrase + "'");
	    }

	    /**
	     * Deletes the specified file. (Optional cleanup function)
	     */
	    public static void deleteFile() {
	        File file = new File(FILENAME);
	        if (file.delete()) {
	            System.out.println("\nSuccessfully deleted the file: " + FILENAME);
	        } else {
	            System.err.println("\nFailed to delete the file: " + FILENAME);
	        }
	    }
	}

