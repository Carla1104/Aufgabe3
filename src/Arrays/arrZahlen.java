package Arrays;
import java.util.Arrays;
public class arrZahlen {

    public static int[] Summe(int[] a, int[] b) {
        int n = a.length;
        int [] ergebniss = new int[n+1]; //wenn es ein mehr bit hat

        int bit = 0;
        for (int i = n - 1; i >= 0; i--) {
            int suma = a[i] + b[i] + bit;
            ergebniss[i + 1] = suma % 10;
            bit = suma / 10;
        }
        ergebniss[0] = bit;

        if (ergebniss[0] == 0) {
            return Arrays.copyOfRange(ergebniss, 1, ergebniss.length);
        } else {
            return ergebniss;
        }
    }

    public static int[] Differenz(int[] a, int[] b) {
        int n = a.length;
        int [] ergebniss = new int[n];
        int bit = 0;
        for (int i = n - 1; i >= 0; i--) {
            int diff = a[i] - b[i] - bit;
            if (diff < 0 ) {
                diff += 10;
                bit = 1;
            }
            else {
                bit = 0;
            }
            ergebniss[i] = diff;
        }
        return ergebniss;
    }

    public static int[] Multiplikation(int[] a, int ziffer) {
        int n = a.length;
        int [] ergebniss = new int[n+1];
        int bit = 0;
        for (int i = n - 1; i >= 0; i--) {
            int mul = a[i] * ziffer + bit;
            ergebniss[i+1] = mul % 10;
            bit = mul / 10;
        }
        ergebniss[0] = bit;
        if (ergebniss[0] == 0) {
            return Arrays.copyOfRange(ergebniss, 1, ergebniss.length);
        }
        else {
            return ergebniss;
        }
    }

    public static int[] Subtraction(int[] a, int ziffer) {
        int n = a.length;
        int [] ergebniss = new int[n];

        int rest = 0;
        for (int i = 0; i < n; i++) {
            int current = rest * 10 + a[i];
            ergebniss[i] = current / ziffer;
            rest = current % ziffer;
        }
        return ergebniss;
    }
}
