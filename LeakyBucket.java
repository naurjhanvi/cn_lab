import java.util.Scanner;
public class LeakyBucket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int capacity = 5;
        int rate = 3;
        int remaining = 0;

        System.out.print("Enter number of packets: ");
        int n = sc.nextInt();
        System.out.println("Enter packet sizes:");
        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        System.out.println("Clock\tPacket\tAccepted\tSent\tRemaining");

        for (int i = 0; i < n; i++) {

            int accepted;

            if (remaining + a[i] > capacity) {
                accepted = -1;
            } else {
                accepted = a[i];
                remaining += a[i];
            }

            int sent = Math.min(remaining, rate);
            remaining -= sent;

            if (accepted == -1)
                System.out.println((i + 1) + "\t" + a[i] + "\tDropped\t" + sent + "\t" + remaining);
            else
                System.out.println((i + 1) + "\t" + a[i] + "\t" + accepted + "\t" + sent + "\t" + remaining);
        }
        sc.close();
    }
}