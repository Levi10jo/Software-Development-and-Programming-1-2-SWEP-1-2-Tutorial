package AB10_BTeil;

import swep.InputTools;

public class Hauptprogramm {
    public static void main(String[] args) {
        
        int abfrage = InputTools.readInteger("Wie viele Prüfungen sollen erstellt werden: ");
        
        // Prüfungen erstellen - sie werden automatisch in der Klasse gespeichert
        for(int i = 0; i < abfrage; i++) {
            System.out.println("\n--- Prüfung " + (i+1) + " von " + abfrage + " ---");
            String lehrveranstaltung = InputTools.readString("Bitte Lehrveranstaltung eingeben: ");
            int creditpoints = InputTools.readInteger("Bitte die erreichten Creditpoints eingeben: ");
            double note = InputTools.readDouble("Note: ");
            
            // Neue Prüfung erstellen (wird automatisch im statischen Array gespeichert)
            new Pruefung(lehrveranstaltung, creditpoints, note);
        }
        
        // Alle Prüfungen aus der Klasse holen
        Pruefung[] pruefungen = Pruefung.getAllePruefungen();
        
        // Bubble Sort für aufsteigende Sortierung nach Note
        for(int i = 0; i < pruefungen.length - 1; i++) {
            for(int j = 0; j < pruefungen.length - 1 - i; j++) {
                if(pruefungen[j].getNote() > pruefungen[j+1].getNote()) {
                    // Tauschen
                    Pruefung hilfsvariable = pruefungen[j];
                    pruefungen[j] = pruefungen[j+1];
                    pruefungen[j+1] = hilfsvariable;
                }
            }
        }
        
        // Sortierte Prüfungen ausgeben
        System.out.println("\n=== Sortierte Prüfungen (aufsteigend nach Note) ===");
        for(Pruefung p : pruefungen) {
            System.out.println(p);
            System.out.println("---");
        }
        
        // Anzahl der Prüfungen ausgeben (über statische Methode)
        System.out.println("Anzahl der erstellten Prüfungen: " + Pruefung.getAnzahl());
    }
}