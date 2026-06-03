import java.util.Scanner;

public class LibraryCO2 {

    static int[] fenwick;
    static int n;

    static void update(int index, int value) {
        while (index <= n) {
            fenwick[index] += value;
            index += index & (-index);
        }
    }

    static int query(int index) {
        int sum = 0;

        while (index > 0) {
            sum += fenwick[index];
            index -= index & (-index);
        }

        return sum;
    }

    static int rangeQuery(int left, int right) {
        return query(right) - query(left - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Days: ");
        n = sc.nextInt();

        fenwick = new int[n + 1];

        while (true) {

            System.out.println("\n===== LIBRARY CO2 =====");
            System.out.println("1. Add Books Issued");
            System.out.println("2. Total Books Issued Till Day");
            System.out.println("3. Books Issued Between Days");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Day Number: ");
                    int day = sc.nextInt();

                    System.out.print("Enter Books Issued: ");
                    int books = sc.nextInt();

                    update(day, books);

                    System.out.println("Record Updated Successfully");
                    break;

                case 2:
                    System.out.print("Enter Day: ");
                    int d = sc.nextInt();

                    System.out.println(
                        "Total Books Issued Till Day " + d +
                        " = " + query(d)
                    );
                    break;

                case 3:
                    System.out.print("Enter Start Day: ");
                    int l = sc.nextInt();

                    System.out.print("Enter End Day: ");
                    int r = sc.nextInt();

                    System.out.println(
                        "Books Issued Between Days = " +
                        rangeQuery(l, r)
                    );
                    break;

                case 4:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}