import java.util.*;
import java.io.*;

class TextSteganography {

    static String encode(String msg) {
        StringBuilder sb = new StringBuilder();

        for (char c : msg.toCharArray())
            sb.append((char)(c + 5));

        return sb.toString();
    }

    static String decode(String msg) {
        StringBuilder sb = new StringBuilder();

        for (char c : msg.toCharArray())
            sb.append((char)(c - 5));

        return sb.toString();
    }

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.print("Secret Message: ");
        String secret = sc.nextLine();

        String encoded = encode(secret);

        PrintWriter pw = new PrintWriter("hidden.txt");
        pw.print(encoded);
        pw.close();

        Scanner file = new Scanner(new File("hidden.txt"));

        String data = "";
        while (file.hasNextLine())
            data += file.nextLine();

        file.close();

        System.out.println("Encoded File Saved.");
        System.out.println("Recovered Message: " + decode(data));
    }
}