import java.util.*;
import java.io.*;

class ExpenseTracker {

    static class Expense {
        String category, date;
        double amount;

        Expense(String c, double a, String d) {
            category = c;
            amount = a;
            date = d;
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        ArrayList<Expense> list = new ArrayList<>();

        while (true) {
            System.out.println("\n1.Add 2.View 3.Report 4.Save 5.Load 6.Exit");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    sc.nextLine();
                    System.out.print("Category: ");
                    String c = sc.nextLine();

                    System.out.print("Amount: ");
                    double a = sc.nextDouble();

                    sc.nextLine();
                    System.out.print("Date: ");
                    String d = sc.nextLine();

                    list.add(new Expense(c, a, d));
                    break;

                case 2:
                    for (Expense e : list)
                        System.out.println(e.category + " " + e.amount + " " + e.date);
                    break;

                case 3:
                    double total = 0;
                    HashMap<String, Double> map = new HashMap<>();

                    for (Expense e : list) {
                        total += e.amount;
                        map.put(e.category,
                                map.getOrDefault(e.category, 0.0) + e.amount);
                    }

                    String maxCat = "";
                    double max = 0;

                    for (String k : map.keySet()) {
                        if (map.get(k) > max) {
                            max = map.get(k);
                            maxCat = k;
                        }
                    }

                    System.out.println("Monthly Total: " + total);
                    System.out.println("Highest Category: " + maxCat);
                    break;

                case 4:
                    PrintWriter pw = new PrintWriter("expense.txt");

                    for (Expense e : list)
                        pw.println(e.category + "," + e.amount + "," + e.date);

                    pw.close();
                    break;

                case 5:
                    list.clear();

                    Scanner file = new Scanner(new File("expense.txt"));

                    while (file.hasNextLine()) {
                        String[] x = file.nextLine().split(",");
                        list.add(new Expense(
                                x[0],
                                Double.parseDouble(x[1]),
                                x[2]
                        ));
                    }

                    file.close();
                    break;

                case 6:
                    return;
            }
        }
    }
}