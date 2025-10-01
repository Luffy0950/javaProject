import java.util.Scanner;

public class Project {

    // ============================
    // ============================
    // Encrypts text by shifting letters and digits forward by "shift" positions
    public static String caesarEncrypt(String text, int shift) {
        StringBuilder sb = new StringBuilder();
        shift = shift % 26; // keep the shift within the alphabet range

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if(Character.isDigit(ch)){
                return "error";
            }

            if (Character.isLetter(ch)) { 
                // For letters: decide base ('A' for uppercase, 'a' for lowercase)
                char base = Character.isUpperCase(ch) ? 'A' : 'a';
                // Apply Caesar shift formula
                ch = (char) ((ch - base + shift + 26) % 26 + base);
            }
            sb.append(ch);
        }
        return sb.toString();
    }

    // ============================
    //  CAESAR CIPHER DECRYPTION
    // ============================
    // Decrypts by applying the reverse shift
    public static String caesarDecrypt(String text, int shift) {
        // Decryption is just encryption with (26 - shift)
        for(int i=0;i<text.length();i++){
            if(Character.isDigit(text.charAt(i))){
                return "error";
            }
        }
        return caesarEncrypt(text, (26 - (shift % 26)) % 26);
    }

    // ============================
    //  STRAIGHT P-BOX
    // ============================
    // Rearranges text by reversing it
    public static String straightPBox(String input) {
        return new StringBuilder(input).reverse().toString();
    }

    // ============================
    // ============================
    // Duplicates characters at even indexes (0, 2, 4, …)
    public static String expansionPBox(String input) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            sb.append(input.charAt(i)); // add current character
            if (i % 2 == 0) {  // so as u can see this is modulo i%2==0 so its checks if the index is even this is how it duplicates
                sb.append(input.charAt(i)); // duplicate if index is even
            }
        }
        return sb.toString();
    }

    // ============================

    // Keeps only characters at odd indexes (1, 3, 5, …)
    public static String compressionPBox(String input) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < input.length(); i += 2) {
            sb.append(input.charAt(i));
        }
        return sb.toString();
    }

    // ============================
    //  MAIN PROGRAM
    // ============================
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    char again; // to control repetition of the program

    do {
        // Input plaintext
        System.out.print("\nEnter plaintext: ");
        String text = sc.nextLine();

        // Check if input contains numbers
        boolean hasNumber = false;
        for (int i = 0; i < text.length(); i++) {
            if (Character.isDigit(text.charAt(i))) {
                hasNumber = true;
                break;
            }
        }

        if (hasNumber) {
            System.out.println("Error: Numbers are not allowed in the input.");
        } else {
            // Input Caesar cipher key
            System.out.print("Enter key (integer shift): ");
            int key = sc.nextInt();
            sc.nextLine(); // consume newline

            // Perform Caesar Cipher Encryption & Decryption
            String enc = caesarEncrypt(text, key);
            String dec = caesarDecrypt(enc, key);

            // Display results
            System.out.println("\n[Caesar Encryption]: " + enc);
            System.out.println("[Caesar Decryption]: " + dec);

            // P-Box menu
            System.out.println("1. Straight P-Box (Reverse)");
            System.out.println("2. Expansion P-Box (Duplicate some chars)");
            System.out.println("3. Compression P-Box (Keep only odd indexes)");
            System.out.println("4. Apply All");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            // Execute selected P-Box
            switch (choice) {
                case 1:
                    System.out.println("Straight P-Box Result: " + straightPBox(text));
                    break;
                case 2:
                    System.out.println("Expansion P-Box Result: " + expansionPBox(text));
                    break;
                case 3:
                    System.out.println("Compression P-Box Result: " + compressionPBox(text));
                    break;
                case 4:
                    System.out.println("Straight P-Box Result: " + straightPBox(text));
                    System.out.println("Expansion P-Box Result: " + expansionPBox(text));
                    System.out.println("Compression P-Box Result: " + compressionPBox(text));
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }

        // Ask user if they want to run again
        System.out.print("\nDo you want to try again? (y/n): ");
        again = sc.next().charAt(0);
        sc.nextLine(); // consume newline

    } while (again == 'y' || again == 'Y'); // loop until user says no

    // Exit message
    System.out.println("\nProgram ended. Goodbye!");
    sc.close();
}
}