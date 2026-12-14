import java.util.Scanner;
public class CRC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter message: ");
        String msg = sc.nextLine();
        System.out.print("Enter generator: ");
        String gen = sc.nextLine();
        int n = msg.length();
        int m = gen.length();
        int[] data = new int[n + m - 1];
        int[] div = new int[m];

        for (int i = 0; i < n; i++)
            data[i] = msg.charAt(i) - '0';
        for (int i = 0; i < m; i++)
            div[i] = gen.charAt(i) - '0';
        // CRC calculation
        for (int i = 0; i < n; i++) {
            if (data[i] == 1) {
                for (int j = 0; j < m; j++)
                    data[i + j] ^= div[j];
            }
        }
        System.out.print("Checksum code: " + msg);
        for (int i = n; i < n + m - 1; i++)
            System.out.print(data[i]);

        System.out.print("\nEnter received checksum code: ");
        String received = sc.nextLine();
        int[] check = new int[received.length()];
        for (int i = 0; i < received.length(); i++)
            check[i] = received.charAt(i) - '0';
        // Check received data
        for (int i = 0; i < received.length() - m + 1; i++) {
            if (check[i] == 1) {
                for (int j = 0; j < m; j++)
                    check[i + j] ^= div[j];
            }
        }

        boolean error = false;

        for (int bit : check) {
            if (bit != 0)
                error = true;
        }

        if (error)
            System.out.println("CRC error detected");
        else
            System.out.println("Data is valid");

        sc.close();
    }
}