package B_Teil_AB7;

public class Person {

    private String name;
    private String vorname;
    private int geburtsTag;
    private int geburtsMonat;
    private int geburtsJahr;
    private boolean konsistent = true;

    public Person() {
        // Leerer Konstruktor
    }

    public Person(String name, String vorname, int gT, int gM, int gJ) {
        this.name = name;
        this.vorname = vorname;
        setGeburtsMonat(gM);  // Monat zuerst prüfen
        setGeburtsTag(gT);    // dann Tag, da abhängig von Monat
        setGeburtsJahr(gJ);
    }

    // Getter und Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVorname() {
        return vorname;
    }

    public void setVorname(String vorname) {
        this.vorname = vorname;
    }

    public int getGeburtsTag() {
        return geburtsTag;
    }

    public void setGeburtsTag(int gT) {
        if (!konsistent) return;

        // Monate mit 31 Tagen
        if (geburtsMonat == 1 || geburtsMonat == 3 || geburtsMonat == 5 ||
            geburtsMonat == 7 || geburtsMonat == 8 ||
            geburtsMonat == 10 || geburtsMonat == 12) {

            if (gT >= 1 && gT <= 31) {
                this.geburtsTag = gT;
            } else {
                System.out.println("Ungültiger Tag für diesen Monat.");
                konsistent = false;
            }
        }
        // Februar
        else if (geburtsMonat == 2) {
            if (gT >= 1 && gT <= 28) {   // einfache Version ohne Schaltjahr
                this.geburtsTag = gT;
            } else {
                System.out.println("Ungültiger Tag im Februar.");
                konsistent = false;
            }
        }
        // Monate mit 30 Tagen
        else if (geburtsMonat == 4 || geburtsMonat == 6 ||
                 geburtsMonat == 9 || geburtsMonat == 11) {

            if (gT >= 1 && gT <= 30) {
                this.geburtsTag = gT;
            } else {
                System.out.println("Ungültiger Tag für diesen Monat.");
                konsistent = false;
            }
        }
    }

    public int getGeburtsMonat() {
        return geburtsMonat;
    }

    public void setGeburtsMonat(int gM) {
        if (gM < 1 || gM > 12) {
            System.out.println("Ungültiger Monat!");
            konsistent = false;
        } else {
            this.geburtsMonat = gM;
        }
    }

    public int getGeburtsJahr() {
        return geburtsJahr;
    }

    public void setGeburtsJahr(int gJ) {
        this.geburtsJahr = gJ;
    }

    // Schöne Textausgabe
    public String toString() {
        return "Person: " + vorname + " " + name + "\n"
             + "Geboren am: " + geburtsTag + "." + geburtsMonat + "." + geburtsJahr;
    }

    // Altersberechnung – vollständig korrekt
    public int alter(int tag, int monat, int jahr) {
        if (!konsistent) {
            System.out.println("Daten sind inkonsistent.");
            return -1;
        }

        int alter = jahr - geburtsJahr;

        if (monat < geburtsMonat) {
            alter -= 1;
        } else if (monat == geburtsMonat && tag < geburtsTag) {
            alter -= 1;
        }

        return alter;
    }
}
