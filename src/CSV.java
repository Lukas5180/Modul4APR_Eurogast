import java.util.ArrayList;

public class CSV implements Exporter {

    @Override
    public void export(ArrayList<Artikel> exportliste) {
        System.out.println("Nummer;Bezeichnung;Einkaufspreis;Ablaufdatum;Kategorienummer");
        for (Artikel artikel : exportliste) {
            System.out.println(
                    artikel.getNummer()+";" + artikel.getBezeichnung() + ";" +artikel.getEinkaufspreis() + ";" + artikel.getAblaufdatum() +";" + artikel.getKategorienummer()
            );
        }
    }
}
