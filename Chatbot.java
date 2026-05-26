import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Chatbot {

    // ── Innere Klasse Nachricht ───────────────────────────────
    static class Nachricht {
        String rolle;    // "Benutzer" oder "BechBot"
        String inhalt;   // der Text der Nachricht
        String zeit;     // Uhrzeit der Nachricht

        public Nachricht(String rolle, String inhalt) {
            this.rolle = rolle;
            this.inhalt = inhalt;
            this.zeit = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        }

        public String alsText() {
            return "[" + zeit + "] " + rolle.toUpperCase() + ": " + inhalt;
        }
    }

    // ── Chatverlauf ───────────────────────────────────────────
    static ArrayList<Nachricht> verlauf = new ArrayList<>();
    static String botName = "BechBot";

    // ── Hauptprogramm ─────────────────────────────────────────
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==================================================");
        System.out.println(" KI-CHATBOT – " + botName);
        System.out.println("==================================================");
        System.out.println("Willkommen! Ich bin " + botName + ".");
        System.out.println("Befehle: 'verlauf' | 'speichern' | 'statistik' | 'beenden'");
        System.out.println("--------------------------------------------------");

        while (true) {
            System.out.print("\nDu: ");
            String eingabe = scanner.nextLine().trim();

            // Leere Eingabe überspringen
            if (eingabe.isEmpty()) {
                System.out.println("Bitte gib etwas ein.");
                continue;
            }

            // Sonderbefehle prüfen
            if (eingabe.equalsIgnoreCase("beenden")) {
                nachrichtHinzufuegen("Benutzer", eingabe);
                String antwort = antwortGenerieren(eingabe);
                nachrichtHinzufuegen(botName, antwort);
                System.out.println("\n" + botName + ": " + antwort);
                break;

            } else if (eingabe.equalsIgnoreCase("verlauf")) {
                verlaufAnzeigen();
                continue;

            } else if (eingabe.equalsIgnoreCase("speichern")) {
                verlaufSpeichern();
                continue;

            } else if (eingabe.equalsIgnoreCase("statistik")) {
                statistikAnzeigen();
                continue;
            }

            // Normale Nachricht verarbeiten
            nachrichtHinzufuegen("Benutzer", eingabe);
            String antwort = antwortGenerieren(eingabe);
            nachrichtHinzufuegen(botName, antwort);
            System.out.println("\n" + botName + ": " + antwort);
        }

        scanner.close();
        System.out.println("\nProgramm beendet. Danke fürs Chatten!");
    }

    // ── Methode 1: Nachricht hinzufügen ──────────────────────
    static void nachrichtHinzufuegen(String rolle, String inhalt) {
        Nachricht nachricht = new Nachricht(rolle, inhalt);
        verlauf.add(nachricht);
    }

    // ── Methode 2: Antwort generieren – das Herzstück ────────
    static String antwortGenerieren(String eingabe) {
        String klein = eingabe.toLowerCase();

        if (enthaelt(klein, "hallo", "hi", "hey", "guten")) {
            return "Hallo! Ich bin " + botName + ", dein KI-Assistent. Wie kann ich dir helfen?";

        } else if (enthaelt(klein, "java", "python", "programmier", "code")) {
            return "Java und Python sind tolle Programmiersprachen! Java ist stark typisiert und plattformunabhängig. Python ist sehr beliebt in der KI-Entwicklung. Bei Bechtle lernst du beide!";

        } else if (enthaelt(klein, "ki", "künstliche", "intelligenz", "machine", "learning", "ai")) {
            return "Künstliche Intelligenz ist ein spannendes Feld! KI-Systeme lernen aus Daten und können Muster erkennen, Texte generieren oder Bilder analysieren. Bechtle setzt KI aktiv in der Softwareentwicklung ein.";

        } else if (enthaelt(klein, "bechtle", "firma", "unternehmen", "ausbildung")) {
            return "Bechtle ist eines der führenden IT-Unternehmen in Deutschland mit über 700 Mitarbeitern allein in Bonn. Die Ausbildung zum Fachinformatiker für Anwendungsentwicklung bietet tolle Zukunftsperspektiven!";

        } else if (enthaelt(klein, "was kannst", "wer bist", "was bist", "hilf")) {
            return "Ich bin " + botName + ", ein einfacher KI-Chatbot. Ich beantworte Fragen zu Programmierung, KI und IT. Frag mich einfach!";

        } else if (enthaelt(klein, "fehler", "bug", "problem", "funktioniert nicht")) {
            return "Bei Fehlern empfehle ich: 1) Code Zeile für Zeile durchgehen, 2) Fehlermeldung genau lesen, 3) Problem in kleinere Teile zerlegen. Debugging ist eine wichtige Fähigkeit!";

        } else if (enthaelt(klein, "danke", "super", "toll", "gut", "prima")) {
            return "Gerne! Ich helfe dir jederzeit weiter.";

        } else if (enthaelt(klein, "tschüss", "bye", "auf wiedersehen", "beenden")) {
            return "Auf Wiedersehen! Es war schön mit dir zu chatten.";

        } else {
            return "Interessante Frage! Leider habe ich dazu noch keine Antwort. Du kannst mich zu Programmierung, KI oder IT befragen.";
        }
    }

    // ── Hilfsmethode: prüft ob Eingabe ein Schlüsselwort enthält
    static boolean enthaelt(String eingabe, String... schluesselwoerter) {
        for (String wort : schluesselwoerter) {
            if (eingabe.contains(wort)) {
                return true;
            }
        }
        return false;
    }

    // ── Methode 3: Verlauf anzeigen ───────────────────────────
    static void verlaufAnzeigen() {
        System.out.println("\n==================================================");
        System.out.println("CHATVERLAUF");
        System.out.println("==================================================");

        if (verlauf.size() == 0) {
            System.out.println("Noch keine Nachrichten.");
        } else {
            for (int i = 0; i < verlauf.size(); i++) {
                System.out.println(verlauf.get(i).alsText());
            }
        }
        System.out.println("==================================================");
    }

    // ── Methode 4: Verlauf speichern ──────────────────────────
    static void verlaufSpeichern() {
        try {
            String dateiname = "chatverlauf_" +
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".txt";

            FileWriter writer = new FileWriter(dateiname);
            writer.write("CHATVERLAUF - " + botName + "\n");
            writer.write("==================================================\n");

            for (int i = 0; i < verlauf.size(); i++) {
                writer.write(verlauf.get(i).alsText() + "\n");
            }

            writer.write("==================================================\n");
            writer.write("Gesamt: " + verlauf.size() + " Nachrichten\n");
            writer.close();

            System.out.println("Verlauf gespeichert in: " + dateiname);

        } catch (IOException e) {
            System.out.println("Fehler beim Speichern.");
        }
    }

    // ── Methode 5: Statistik anzeigen ────────────────────────
    static void statistikAnzeigen() {
        int benutzerNachrichten = 0;
        int botNachrichten = 0;

        for (int i = 0; i < verlauf.size(); i++) {
            if (verlauf.get(i).rolle.equals("Benutzer")) {
                benutzerNachrichten++;
            } else {
                botNachrichten++;
            }
        }

        System.out.println("\nStatistiken:");
        System.out.println("   Deine Nachrichten:  " + benutzerNachrichten);
        System.out.println("   Bot-Antworten:      " + botNachrichten);
        System.out.println("   Gesamt:             " + verlauf.size());
    }
}