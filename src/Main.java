import static Arrays.arrZahlen.*;

void main() {
    int[] a1 = {1, 3, 0, 0, 0, 0, 0, 0, 0};
    int[] b1 = {8, 7, 0, 0, 0, 0, 0, 0, 0};
    System.out.println("Summe: " + Arrays.toString(Summe(a1, b1)));

    int[] a2 = {8, 3, 0, 0, 0, 0, 0, 0, 0};
    int[] b2 = {5, 4, 0, 0, 0, 0, 0, 0, 0};
    System.out.println("Differenz: " + Arrays.toString(Differenz(a2, b2)));

    int[] a3 = {2, 3, 6, 0, 0, 0, 0, 0, 0};
    System.out.println("Multiplikation mit: " + Arrays.toString(Multiplikation(a3, 2)));

    System.out.println("Subtraktion: " + Arrays.toString(Subtraction(a3, 2)));
}