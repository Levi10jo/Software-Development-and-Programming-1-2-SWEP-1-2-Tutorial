package AB10_BTeil;

public class Pruefung {
    private String lehrveranstaltung; 
    private int creditpoints;
    private double note;
    
    private static Pruefung[] allePruefungen = new Pruefung[0];  // Start mit leerem Array
    private static int anzahl = 0;
    
    public Pruefung() {
        registrierePruefung(this); //kommt erst in Teilaufgabe d) 
    }
    
   
    
    public Pruefung(String lv, int c, double n) {
        lehrveranstaltung = lv;
        creditpoints = c;
        note = n;
        
        registrierePruefung(this); //kommt erst in Teilaufgabe d)
    }
    
    private static void registrierePruefung(Pruefung p) {
        // Mitwachsendes Array (wie bei dir, aber statisch)
        Pruefung[] hilfsArray = new Pruefung[allePruefungen.length + 1];
        for(int i = 0; i < allePruefungen.length; i++) {
            hilfsArray[i] = allePruefungen[i];
        }
        
        hilfsArray[allePruefungen.length] = p;
        allePruefungen = hilfsArray;
        
        anzahl++;  // Anzahl erhöhen
    }
    
    // STATISCHE Methode, um alle Prüfungen zu erhalten
    public static Pruefung[] getAllePruefungen() {
        return allePruefungen;
    }
    
    // STATISCHE Methode, um die Anzahl zu erhalten
    public static int getAnzahl() {
        return anzahl;
    }
    
    // Restliche Getter und Setter bleiben gleich
    public String getLehrveranstaltung() {
        return lehrveranstaltung;
    }
    
    public void setLehrveranstaltung(String lv) {
        lehrveranstaltung = lv;
    }
    
    public int getCreditpoints() {
        return creditpoints;
    }
    
    public void setCreditpoints(int c) {
        creditpoints = c;
    }
    
    public double getNote() {
        return note;
    }
    
    public void setNote(double n) {
        note = n;
    }
    
    public String toString() {
        return "Prüfung mit den folgenden Eigenschaften:\nLehrveranstaltung: " + lehrveranstaltung + 
               "\nCreditpoints: " + creditpoints + "\nNote: " + note;
    }
}