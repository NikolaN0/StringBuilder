/*Scrivi un programma Java che abbia un metodo che prenda due stringhe e le compari lessico-graficamente.
Il metodo dovrà restituire "Le due stringhe sono uguali" o "Le due stringhe sono differenti" basandosi sul risultato del confronto.
Per la creazione della stringa di risultato dovrebbe essere utilizzato StringBuilder.
*/

public class Main {
    public static void main (String[] args) {
        String stringa1 = "Gatto";
        String stringa2 = "Gatto";
        compare(stringa1, stringa2);
    }
    public static void compare (String stringa1, String stringa2) {
        StringBuilder compare;
        if (stringa1.equals(stringa2)) {
            compare = new StringBuilder("Le due stringhe sono uguali");
        }
        else compare = new StringBuilder("Le due stringhe sono differenti");
        System.out.println(compare);
    }
}
