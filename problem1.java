import java.util.*;

class SmartPasswordGenerator {
    static String generate(String name, String pan, String dob) {
        String special = "@#$%&";
        Random r = new Random();

        return name.substring(0, 2).toUpperCase()
                + pan.substring(pan.length() - 4)
                + dob.replace("/", "").substring(0, 4)
                + special.charAt(r.nextInt(special.length()))
                + r.nextInt(100);
    }

    static String strength(String p) {
        boolean u = false, l = false, d = false, s = false;

        for (char c : p.toCharArray()) {
            if (Character.isUpperCase(c)) u = true;
            else if (Character.isLowerCase(c)) l = true;
            else if (Character.isDigit(c)) d = true;
            else s = true;
        }

        int score = 0;
        if (u) score++;
        if (l) score++;
        if (d) score++;
        if (s) score++;

        if (p.length() >= 12 && score == 4) return "Strong";
        if (p.length() >= 8) return "Medium";
        return "Weak";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Users: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {
            System.out.println("\nUser " + i);

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("PAN: ");
            String pan = sc.nextLine();

            System.out.print("DOB(dd/mm/yyyy): ");
            String dob = sc.nextLine();

            String pass = generate(name, pan, dob);

            System.out.println("Password: " + pass);
            System.out.println("Strength: " + strength(pass));
        }
    }
}