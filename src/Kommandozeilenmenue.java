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
        String s = "-";
        while (!s.equals("3")) {
            menueAnzeigen();
            s = scan.nextLine();
            switch(s)
            {
                case "1":
                    this.ausgabe();
                    break;
                case "2":
                    this.rechnen();
                    break;
                case "3":
                    break;
                default:
                    this.fehler();
                    break;
            }
        }
        scan.close();
    }

    public void ausgabe()
    {
        System.out.println("AUSGABE");
    }

    public void rechnen()
    {
        System.out.println("RECHNEN 1+1 = 2");
    }

    public void fehler()
    {
        System.out.println("Sie koennen nur 1,2 oder 3 eingeben!");
    }

}
