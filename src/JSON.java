import java.util.ArrayList;

public class JSON implements Exporter {
    public void export(ArrayList<Artikel> exportliste) {
        for (Artikel artikel : exportliste) {
            System.out.println(artikel);
        }
    }
}
