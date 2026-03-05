/**
 * Wzorując się na przykładzie 4 zmień program z zadania 8, tak aby podstawy i wysokość
 * trapezu były wprowadzane jako parametry wywołania programu. Nowy program
 * nazwij PoleTrapezuArgs. Dodaj komentarze, które będą opisywały konwersję napisów
 * na liczby typu int.
 */
public class PoleTrapezuArgs {
    public static void main(String[] args) {
        //
        float a1 = Float.parseFloat(args[0]);
        float a2 = Float.parseFloat(args[1]);
        float w = Float.parseFloat(args[2]);
        //
        float pole = (a1 + a2) * w / 2;
        //
        System.out.printf("Trapeza, która ma podstawy %.1f a %.1f oraz wysokośc %.1f ma pole %.1f", a1, a2, w, pole);
    }
}
