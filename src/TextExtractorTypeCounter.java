import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TextExtractorTypeCounter {
    public static void main(String[] args) {

        Scanner CnslScnr = new Scanner(System.in);

        String fileName = CnslScnr.next();
        try {
            // 1. Load and parse the local HTML file


            File TextFile = new File(fileName);
            Scanner scanner = new Scanner(TextFile);

            int Letter = 0;
            int Number = 0;
            int Other = 0;
            int[] LettersList = new int[26];
            int[] NumbersList = new int[10];
            int[] OthersList = new int[20];
            TETCounterCase tetCounterCase = new TETCounterCase();

            scanner.useDelimiter("");

            while (scanner.hasNext()) {
                char ch = scanner.next().charAt(0);
                if (Character.isLetter(ch)) {
                    Letter++;
                    tetCounterCase.setLettersList(ch);


                } else if (Character.isDigit(ch)) {
                    Number++;
                    tetCounterCase.setNumbersList(ch);

                } else {
                    Other++;
                    tetCounterCase.setOthersList(ch);
                }
            }
            scanner.close();

            int i = 0;

            System.out.println("Letters: " + Letter);
            for (char c = 'a'; c <= 'z';  c++) {
                System.out.print(c + ") " + tetCounterCase.LettersListReturn(i) + " ");
                i = i + 1;
            }

            System.out.println();
            System.out.println("Numbers: " + Number);
            i = 0;
            for (i = 0; i < 10; i++) {
                System.out.print(i + ") " + tetCounterCase.NumbersListReturn(i) + " ");
            }

            System.out.println();
            System.out.println("Special characters) " + Other);
            tetCounterCase.OthersListPrint();

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found");
            ;
        }
    }
}
