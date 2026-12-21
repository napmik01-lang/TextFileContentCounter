public class TETCounterCase {
    int[] LettersList = new int[26];
    int[] NumbersList = new int[10];
    int[] OthersList = new int[20];

    public void setLettersList(char ch) {
        switch (ch) {
            case 'a':
                LettersList[0]++;
                break;
            case 'b':
                LettersList[1]++;
                break;
            case 'c':
                LettersList[2]++;
                break;
            case 'd':
                LettersList[3]++;
                break;
            case 'e':
                LettersList[4]++;
                break;
            case 'f':
                LettersList[5]++;
                break;
            case 'g':
                LettersList[6]++;
                break;
            case 'h':
                LettersList[7]++;
                break;
            case 'i':
                LettersList[8]++;
                break;
            case 'j':
                LettersList[9]++;
                break;
            case 'k':
                LettersList[10]++;
                break;
            case 'l':
                LettersList[11]++;
                break;
            case 'm':
                LettersList[12]++;
                break;
            case 'n':
                LettersList[13]++;
                break;
            case 'o':
                LettersList[14]++;
                break;
            case 'p':
                LettersList[15]++;
                break;
            case 'q':
                LettersList[16]++;
                break;
            case 'r':
                LettersList[17]++;
                break;
            case 's':
                LettersList[18]++;
                break;
            case 't':
                LettersList[19]++;
                break;
            case 'u':
                LettersList[20]++;
                break;
            case 'v':
                LettersList[21]++;
                break;
            case 'w':
                LettersList[22]++;
                break;
            case 'x':
                LettersList[23]++;
                break;
            case 'y':
                LettersList[24]++;
                break;
            case 'z':
                LettersList[25]++;
                break;
            }
        }

    public void setNumbersList(char ch) {
        switch (ch) {
            case '0':
                NumbersList[0]++;
                break;
            case '1':
                NumbersList[1]++;
                break;
            case '2':
                NumbersList[2]++;
                break;
            case '3':
                NumbersList[3]++;
                break;
            case '4':
                NumbersList[4]++;
                break;
            case '5':
                NumbersList[5]++;
                break;
            case '6':
                NumbersList[6]++;
                break;
            case '7':
                NumbersList[7]++;
                break;
            case '8':
                NumbersList[8]++;
                break;
            case '9':
                NumbersList[9]++;
                break;
        }
    }

    public void setOthersList(char ch) {
        switch (ch) {
            case ' ':
                OthersList[0]++;
                break;
            case '\n':
                OthersList[1]++;
                break;
            case '\t':
                OthersList[2]++;
                break;
            case '.':
                OthersList[3]++;
                break;
            case ',':
                OthersList[4]++;
                break;
            case '\'':
                OthersList[5]++;
                break;
            case '"':
                OthersList[6]++;
                break;
            case '-':
                OthersList[7]++;
                break;
            case '!':
                OthersList[8]++;
                break;
            case '?':
                OthersList[9]++;
                break;
            case ':':
                OthersList[10]++;
                break;
            case ';':
                OthersList[11]++;
                break;
            case '(':
                OthersList[12]++;
                break;
            case ')':
                OthersList[13]++;
                break;
            case '[':
                OthersList[14]++;
                break;
            case ']':
                OthersList[15]++;
                break;
            case '\r':
                OthersList[16]++;
                break;
            case '/':
                OthersList[17]++;
                break;
            case '&':
                OthersList[18]++;
                break;
            case '*':
                OthersList[19]++;
                break;
        }
    }

    public int LettersListReturn(int i) {
        return LettersList[i];
    }

    public int NumbersListReturn(int i) {
        return NumbersList[i];
    }

    public int OthersListReturn(int i) {
        return OthersList[i];
    }

    public void OthersListPrint() {

        System.out.print("Space: " + OthersList[0] + " ");
        System.out.print("Newline: " + OthersList[1] + " ");
        System.out.print("Tab: " + OthersList[2] + " ");
        System.out.print("Period: " + OthersList[3] + " ");
        System.out.print("Comma: " + OthersList[4] + " ");
        System.out.println();
        System.out.print("Apostrophe: " + OthersList[5] + " ");
        System.out.print("Quotation mark: " + OthersList[6] + " ");
        System.out.print("Hyphen: " + OthersList[7] + " ");
        System.out.print("Exclamation mark: " + OthersList[8] + " ");
        System.out.print("Question mark: " + OthersList[9] + " ");
        System.out.println();
        System.out.print("Colon: " + OthersList[10] + " ");
        System.out.print("Semicolon: " + OthersList[11] + " ");
        System.out.print("Left parenthesis: " + OthersList[12] + " ");
        System.out.print("Right parenthesis: " + OthersList[13] + " ");
        System.out.print("Left square bracket: " + OthersList[14] + " ");
        System.out.println();
        System.out.print("Right square bracket: " + OthersList[15] + " ");
        System.out.print("Carriage return: " + OthersList[16] + " ");
        System.out.print("Slash: " + OthersList[17] + " ");
        System.out.print("Ampersand: " + OthersList[18] + " ");
        System.out.println("Asterisk: " + OthersList[19]);
    }

}
