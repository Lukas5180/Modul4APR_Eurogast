import java.util.Scanner;

public class Kommandozeilenmenue {

    Scanner scan;


    public Kommandozeilenmenue() {
        this.scan = new Scanner(System.in);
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
                    this.fehler();
                    break;
            }
        scan.close();
    }

    public void JSONExport()
    {
        System.out.println("AUSGABE");
    }

    public void CSVExport()
    {
        System.out.println("RECHNEN 1+1 = 2");
    }

    public void fehler()
    {
        System.out.println("Ungültige Auwahl, bitte 1,2 oder 3 eingeben");
    }

}