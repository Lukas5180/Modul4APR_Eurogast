import java.util.ArrayList;

public class JSON implements Exporter {
    public void export(ArrayList<Artikel> exportliste) {
        System.out.println("[");
        for( int i = 0; i < exportliste.size(); i++ ) {
            Artikel a = exportliste.get(i);
            System.out.println("{");
            System.out.println("Nummer: " + a.getNummer());
            System.out.println("Bezeichnung: " + a.getBezeichnung());
            System.out.println("Einkaufspreis: " + a.getEinkaufspreis());
            System.out.println("Ablaufdatum: " + a.getAblaufdatum());
            System.out.println("Kategorie: " + a.getKategorienummer());
            if(i > exportliste.size() - 1) {
                System.out.println("}");
            }
        }
    }
}
