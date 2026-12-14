public class SlidingWindow {
    public static void main(String[] args) {

        int window = 4;
        int total = 10;
        int frame = 0;

        while (frame < total) {

            int end = Math.min(frame + window, total);

            // Sender sends frames
            for (int i = frame; i < end; i++)
                System.out.println("Sending frame " + i);

            // Receiver sends ACK
            for (int i = frame; i < end; i++) {
                System.out.println("Received frame " + i);
                System.out.println("ACK received for frame " + i);
            }

            frame = end;
        }

        System.out.println("Transmission completed");
    }
}