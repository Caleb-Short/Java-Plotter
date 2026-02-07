package lab6;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LineNumberer2 {
	
	private static void printWordCounts(String filename) throws FileNotFoundException {
	    File file = new File(filename);
	    Scanner scanner = new Scanner(file);
	    int lineNumber = 1;

	    while (scanner.hasNextLine()) {
	        String line = scanner.nextLine();
	        Scanner lineScanner = new Scanner(line);
	        int wordCount = 0;
	        while (lineScanner.hasNext()) {
	            lineScanner.next();
	            wordCount++;
	        }
	        System.out.println("Line " + lineNumber + ": " + wordCount + " word(s)");
	        lineNumber++;
	        lineScanner.close();
	    }

	    scanner.close();
	}

    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("../project5/src/lab5/SimpleLoops.java");
        
        System.out.println("\n Word Counts from story.txt \n");
        printWordCounts("story.txt");



        System.out.println("Found file: " + file.exists());
        System.out.println("Absolute path: " + file.getAbsolutePath() + "\n");

        Scanner scanner = new Scanner(file);
        int lineCount = 1;

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            System.out.println(lineCount + " " + line);
            lineCount++;
        }

        scanner.close();
    }
}
