//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class HtmlTextExtractorCounter {
    public static void main(String[] args) {
        try {
            // 1. Load and parse the local HTML file
            File TextFile = new File("Test.txt");
            Scanner scanner = new Scanner(TextFile);

            int Letter = 0;
            int Number = 0;
            int Other = 0;

            scanner.useDelimiter("");

            while (scanner.hasNext()) {
                char ch = scanner.next().charAt(0);
                if (Character.isLetter(ch)) {
                    Letter++;
                } else if (Character.isDigit(ch)) {
                    Number++;
                } else {
                    Other++;
                }
            }
            scanner.close();
            System.out.println("Letters: " + Letter);
            System.out.println("Numbers: " + Number);
            System.out.println("Other Characters: " + Other);


        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found");;
        }
    }
}