public class EncryptDecrypt {

    public static String encrypt(String text, String password) {
        char[] msg = text.toCharArray();
        char[] pass = password.toCharArray();
        for (int i = 0; i < msg.length; i++) {
            msg[i] = (char) (msg[i] ^ pass[i % pass.length]);
        }
        return new String(msg);
    }

    public static String decrypt(String text, String password) {
        // XOR encryption is symmetric
        return encrypt(text, password);
    }
}
