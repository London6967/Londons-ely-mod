# Londons Ely auf GitHub stellen

1. Entpacke die ZIP über „Alle extrahieren“. Öffne den Ordner mit build.gradle.
2. Installiere [GitHub Desktop](https://desktop.github.com/) und melde dich an.
3. Wähle **File → New repository**. Gib als Namen **Londons-Ely-Mod** ein.
   Wähle einen anderen Speicherort als den entpackten Ordner und klicke auf **Create repository**.
4. Öffne **Repository → Show in Explorer**. Kopiere den gesamten Inhalt des entpackten
   Projektordners hier hinein, einschließlich .github und .gitignore. Die Datei
   build.gradle soll direkt im neuen Ordner liegen. Kopiere weder die ZIP noch die alte JAR.
5. Schreibe bei **Summary** den Text **Recover Londons Ely Mod**.
   Klicke auf **Commit to main** und anschließend auf **Publish repository**.
   Lass **Keep this code private** für den ersten Test aktiviert.
6. Öffne auf GitHub den Tab **Actions** und dort **Check recovered mod**.
   Ein grüner Haken bedeutet, dass die automatischen Prüfungen erfolgreich waren.
   Bei einem Fehler öffne den roten Schritt und kopiere den ersten Fehler samt Dateinamen.
   Bei privaten Projekten können für Actions Nutzungslimits gelten.
7. Prüfe vor der Freigabe die Rechte an Code, Grafiken und Schriften. Wähle eine
   Open-Source-Lizenz für deinen Code, füge deren vollständigen Text als LICENSE hinzu
   und gleiche README.md sowie das Feld license in src/main/resources/fabric.mod.json ab.
   Behalte die mitgelieferte Schriftlizenz bei. Lade die Änderungen per Commit und Push hoch.
8. Wenn alles bereit ist, öffne auf GitHub **Settings → General → Danger Zone →
   Change repository visibility** und wähle **Public**. Damit wird auch die bisherige
   Commit-Historie sichtbar. Prüfe vorher, dass sie keine privaten Daten enthält.

## Vor einer neuen Spielversion

Teste die Mod mit JDK 21 und Gradle 9.2.1 über `gradle runClient`.
Öffne mit J das Menü und teste alle sechs Bereiche in einer Testwelt.
Die alte JAR enthält noch ihre ursprünglichen Lizenzangaben.
