import java.util.ArrayList;
import java.util.Scanner;

public class Kommandozeilenmenue {

    Scanner scan;
    private ArrayList<Artikel> artikelListe;

    public Kommandozeilenmenue(ArrayList<Artikel> artikelListe) {
        this.scan = new Scanner(System.in);
        this.artikelListe = artikelListe;
    }

    public void menueAnzeigen() {
        System.out.println("Welches Format wollen Sie?");
        System.out.println("1) CSV-Ausgabe");
        System.out.println("2) JSON-Ausgabe");
        System.out.println("3) Abbrechen");
        System.out.print("Ihre Auswahl: ");
    }

    public void start() {
            menueAnzeigen();
            String eingabe = scan.nextLine();
            switch(eingabe) {
                case "1":
                    this.JSONExport();
                    break;
                case "2":
                    this.CSVExport();
                    break;
                case "3":
                    throw new IllegalArgumentException();
                default:
                    this.standardFormat();
                    break;
            }
        scan.close();
    }

    public void JSONExport()
    {
        JSON json = new JSON();
        json.export(artikelListe);
    }

    public void CSVExport()
    {
        CSV csv = new CSV();
        csv.export(artikelListe);
    }

    public void standardFormat()
    {
        CSV csv = new CSV();
        csv.export(artikelListe);
    }

}