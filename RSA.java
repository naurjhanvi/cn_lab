import java.util.Scanner;
import java.math.BigInteger;
import java.util.Random;

public class RSA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        BigInteger p = BigInteger.probablePrime(512, r);
        BigInteger q = BigInteger.probablePrime(512, r);

        BigInteger n = p.multiply(q);

        BigInteger phi = p.subtract(BigInteger.ONE)
                .multiply(q.subtract(BigInteger.ONE));

        BigInteger e = BigInteger.valueOf(65537);

        while (!phi.gcd(e).equals(BigInteger.ONE))
            e = e.add(BigInteger.ONE);

        BigInteger d = e.modInverse(phi);

        System.out.print("Enter message (number): ");
        BigInteger msg = sc.nextBigInteger();

        BigInteger encrypted = msg.modPow(e, n);
        BigInteger decrypted = encrypted.modPow(d, n);

        System.out.println("Encrypted message: " + encrypted);
        System.out.println("Decrypted message: " + decrypted);

        sc.close();
    }
}