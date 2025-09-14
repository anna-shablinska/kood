import java.util.Scanner;

// Видаляємо public з класу CypherTool
class CypherTool {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            // Show menu
            System.out.println("\nWelcome to the Cypher Tool!");
            System.out.println("Select operation:");
            System.out.println("1. Encrypt");
            System.out.println("2. Decrypt");
            System.out.println("Type 'exit' to quit.");

            String operationChoice = scanner.nextLine().trim();

            if (operationChoice.equals("exit")) {
                System.out.println("Exiting the Cypher Tool...");
                break;
            }

            // Validate operation choice
            if (!operationChoice.equals("1") && !operationChoice.equals("2")) {
                System.out.println("Invalid operation choice. Please try again.");
                continue;
            }

            // Show cipher choices
            System.out.println("Select cipher:");
            System.out.println("1. ROT13");
            System.out.println("2. Atbash");
            System.out.println("3. Caesar Cipher");

            String cipherChoice = scanner.nextLine().trim();

            // Validate cipher choice
            if (!cipherChoice.equals("1") && !cipherChoice.equals("2") && !cipherChoice.equals("3")) {
                System.out.println("Invalid cipher choice. Please try again.");
                continue;
            }

            // Get the message
            System.out.println("Enter the message:");
            String message = scanner.nextLine().trim();

            if (message.isEmpty()) {
                System.out.println("Message cannot be empty. Please try again.");
                continue;
            }

            // Perform encryption or decryption
            String result = "";
            try {
                if (operationChoice.equals("1")) { // Encrypt
                    if (cipherChoice.equals("1")) {
                        result = encryptRot13(message);
                        System.out.println("Encrypted message (ROT13):");
                    } else if (cipherChoice.equals("2")) {
                        result = encryptAtbash(message);
                        System.out.println("Encrypted message (Atbash):");
                    } else if (cipherChoice.equals("3")) {
                        result = encryptCaesar(message);
                        System.out.println("Encrypted message (Caesar):");
                    }
                } else if (operationChoice.equals("2")) { // Decrypt
                    if (cipherChoice.equals("1")) {
                        result = decryptRot13(message);
                        System.out.println("Decrypted message (ROT13):");
                    } else if (cipherChoice.equals("2")) {
                        result = decryptAtbash(message);
                        System.out.println("Decrypted message (Atbash):");
                    } else if (cipherChoice.equals("3")) {
                        result = decryptCaesar(message);
                        System.out.println("Decrypted message (Caesar):");
                    }
                }

                // Output the result
                System.out.println(result);

            } catch (Exception e) {
                System.out.println("An error occurred while processing your message. Please try again.");
            }
        }
        scanner.close();
    }

    // ===== ROT13 METHODS =====

    // Encrypt with ROT13
    public static String encryptRot13(String s) {
        return transformRot13(s);
    }

    // Decrypt with ROT13
    public static String decryptRot13(String s) {
        return transformRot13(s);
    }

    // Common method for ROT13 encryption and decryption
    private static String transformRot13(String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }

        StringBuilder result = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isLowerCase(c) ? 'a' : 'A';
                result.append((char) ((c - base + 13) % 26 + base));
            } else {
                result.append(c); // Non-alphabet characters are unchanged
            }
        }
        return result.toString();
    }

    // ===== ATBASH METHODS =====

    // Encrypt with Atbash cipher
    public static String encryptAtbash(String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }

        StringBuilder result = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isLowerCase(c) ? 'a' : 'A';
                result.append((char) (base + (25 - (c - base))));
            } else {
                result.append(c); // Non-alphabet characters are unchanged
            }
        }
        return result.toString();
    }

    // Decrypt with Atbash cipher (same as encryption)
    public static String decryptAtbash(String s) {
        return encryptAtbash(s);
    }

    // ===== CAESAR CIPHER METHODS =====

    // Encrypt with Caesar cipher (default shift of 3)
    public static String encryptCaesar(String s) {
        return encryptCaesar(s, 3);
    }

    public static String encryptCaesar(String s, int shift) {
        if (s == null || s.isEmpty()) {
            return s;
        }

        // Normalize shift to 0-25 range
        shift = ((shift % 26) + 26) % 26;

        StringBuilder result = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isLowerCase(c) ? 'a' : 'A';
                result.append((char) ((c - base + shift) % 26 + base));
            } else {
                result.append(c); // Non-alphabet characters are unchanged
            }
        }
        return result.toString();
    }

    // Decrypt with Caesar cipher (default shift of 3)
    public static String decryptCaesar(String s) {
        return decryptCaesar(s, 3);
    }

    public static String decryptCaesar(String s, int shift) {
        // For decryption, shift in the opposite direction
        return encryptCaesar(s, -shift);
    }
}

// Головний клас для запуску
public class Main {
    public static void main(String[] args) {
        CypherTool.main(args);
    }
}