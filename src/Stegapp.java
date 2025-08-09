import java.util.Scanner;

public class Stegapp {

    public static void run() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Hide Message\n2. Extract Message\n3. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try {
                if (choice == 1) {
                    System.out.print("Image path: ");
                    String imgPath = sc.nextLine();
                    System.out.print("Output image path: ");
                    String outPath = sc.nextLine();
                    System.out.print("Message: ");
                    String msg = sc.nextLine();
                    System.out.print("Password: ");
                    String pass = sc.nextLine();
                    msg = EncryptDecrypt.encrypt(msg, pass);
                    Steganography.hideMessage(imgPath, outPath, msg);
                    System.out.println("Message hidden successfully in " + outPath);
                } else if (choice == 2) {
                    System.out.print("Image path: ");
                    String imgPath = sc.nextLine();
                    System.out.print("Password: ");
                    String pass = sc.nextLine();
                    String hidden = Steganography.extractMessage(imgPath);
                    hidden = EncryptDecrypt.decrypt(hidden, pass);
                    System.out.println("Extracted Message: " + hidden);
                } else if (choice == 3) {
                    System.out.println("Goodbye!");
                    break;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
