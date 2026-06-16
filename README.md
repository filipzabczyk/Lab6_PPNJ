# Edytor Obrazów JavaFX

Projekt wykonany w ramach przedmiotu **Platformy Programistyczne .NET i Java**.

## Opis projektu

Aplikacja okienkowa napisana w technologii **JavaFX**, umożliwiająca wczytywanie, wyświetlanie, modyfikowanie oraz zapisywanie obrazów w formacie JPG.

Projekt został zrealizowany zgodnie z wymaganiami laboratoryjnymi.

## Zasada działania programu

Program umożliwia użytkownikowi wczytanie obrazu w formacie JPG z dysku komputera, jego wyświetlenie oraz wykonanie podstawowych operacji przetwarzania obrazu.

Po uruchomieniu aplikacji użytkownik może:

- wczytać obraz w formacie JPG lub JPEG,
- wyświetlić obraz w oknie aplikacji,
- zapisać obraz do nowego pliku,
- przeskalować obraz do nowych wymiarów,
- obrócić obraz o 90° w lewo,
- obrócić obraz o 90° w prawo,
- utworzyć negatyw obrazu,
- wykonać progowanie obrazu,
- wykonać konturowanie obrazu.

Aplikacja sprawdza poprawność wprowadzanych danych, obsługuje sytuacje błędne oraz informuje użytkownika o poprawnym wykonaniu operacji.

## Struktura projektu

```text
src/main/java/org/example
├── Main.java
├── ImageController.java
└── ImageOperations.java
```

## Opis klas

### Main.java

Klasa odpowiedzialna za uruchomienie aplikacji JavaFX oraz utworzenie głównego okna programu.

### ImageController.java

Klasa odpowiedzialna za:

- obsługę interfejsu graficznego,
- wczytywanie obrazów,
- wyświetlanie obrazów,
- zapisywanie obrazów,
- obsługę przycisków,
- obsługę komunikatów dla użytkownika.

### ImageOperations.java

Klasa odpowiedzialna za przetwarzanie obrazów:

- skalowanie,
- obrót,
- negatyw,
- progowanie,
- konturowanie.

## Wykorzystane technologie

- Java 17
- JavaFX 17
- Maven
- IntelliJ IDEA

## Uruchomienie projektu

1. Otworzyć projekt w IntelliJ IDEA.

2. Załadować zależności Maven.

3. Skonfigurować środowisko Java 17 (JDK 17).

4. Uruchomić aplikację za pomocą konfiguracji Maven `javafx:run`
   lub uruchomić klasę `Main.java`, jeżeli JavaFX zostało poprawnie skonfigurowane.

5. Po uruchomieniu aplikacji użytkownik może:

   - wczytać obraz w formacie `.jpg` lub `.jpeg`,
   - wyświetlić obraz w oknie aplikacji,
   - zapisać obraz do nowego pliku,
   - wykonać dostępne operacje przetwarzania obrazu.
