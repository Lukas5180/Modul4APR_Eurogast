import java.util.ArrayList;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class Main {
    public static void main(String[] args) {

        GregorianCalendar date1 = new GregorianCalendar(2019, Calendar.DECEMBER,12);
        GregorianCalendar date2 = new GregorianCalendar(2017,Calendar.MAY,12);
        GregorianCalendar date3 = new GregorianCalendar(2025,Calendar.AUGUST,10);
        GregorianCalendar date4 = new GregorianCalendar(2020,Calendar.APRIL,30);
        GregorianCalendar date5 = new GregorianCalendar(2025,Calendar.JULY,20);

        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

        String datum1 = sdf.format(date1.getTime());
        String datum2 = sdf.format(date2.getTime());
        String datum3 = sdf.format(date3.getTime());
        String datum4 = sdf.format(date4.getTime());
        String datum5 = sdf.format(date5.getTime());

        ArrayList<Artikel> artikelListe = new ArrayList<>();

        artikelListe.add(new Artikel("1","Sekt",90.23, datum1,24));
        artikelListe.add(new Artikel("2","Fanta",9.90, datum2,23));
        artikelListe.add(new Artikel("3","Cola",9.90, datum3,23));
        artikelListe.add(new Artikel("4","Beinschinken",12.23,datum4,45));
        artikelListe.add(new Artikel("5","Speck",5.23,datum5,45));

        Kommandozeilenmenue kommando = new Kommandozeilenmenue(artikelListe);

        kommando.start();

    }
}
