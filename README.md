# Powder FB Manager for Android

**Wersja projektu: 0.2.0**  
**Application ID:** `pl.powder.fbmanager`  
**versionCode:** `3`  
**Technologie:** Kotlin, Jetpack Compose, Material 3  
**Minimalny Android:** Android 8.0 / API 26  
**Compile SDK / Target SDK:** 35  
**JDK:** 17

Powder FB Manager to niezależny projekt Android, którego celem jest stworzenie prywatnego panelu do organizacji pracy nad stroną i treściami społecznościowymi. Wersja 0.2.0 rozwija początkowy ekran demonstracyjny w wieloekranową aplikację z lokalnym planerem.

> **Ważne:** 0.2.0 nie jest jeszcze połączona z Facebookiem ani usługami Meta. Wartości w pulpicie i analityce są przykładowe. Aplikacja nie loguje się na konto, nie odczytuje danych strony, nie publikuje postów i nie wysyła wiadomości.

## Co nowego w 0.2.0

### 1. Nawigacja i organizacja aplikacji
- Dolna nawigacja: Start, Wyniki, Planer, Społeczność, Więcej.
- Osobne ekrany dla każdego głównego obszaru.
- Podstrony Bezpieczeństwo i Ustawienia z nawigacją powrotną.
- Karty pulpitu prowadzą do odpowiednich modułów.
- Układ przewijany, dostosowany do mniejszych ekranów i tabletów.

### 2. Pulpit
- Ekran powitalny Powder.
- Szybkie skróty do planera i statystyk.
- Karty przykładowych wskaźników.
- Widoczny status integracji Meta.
- Informacje o trybie lokalnym i demonstracyjnym.
- Sekcja najważniejszych narzędzi.

### 3. Moduł statystyk
- Przełączanie widoku 7 / 30 / 90 dni.
- Wykres słupkowy aktywności.
- Karty z przykładowym zasięgiem, interakcjami i liczbą obserwujących.
- Opis, że dane są makietą i muszą zostać zastąpione danymi z dozwolonego źródła API.

### 4. Lokalny planer publikacji
- Dodawanie wpisów z tytułem, treścią/pomysłem i terminem.
- Wyświetlanie zapisanych pomysłów na liście.
- Usuwanie pojedynczych wpisów.
- Trwały zapis lokalny przez SharedPreferences i JSON.
- Dane planera pozostają na urządzeniu w prywatnym obszarze aplikacji.
- Brak automatycznej publikacji i brak wysyłania treści do Meta.

### 5. Centrum społeczności
- Przygotowany obszar na przyszłe moduły komentarzy, informacji o odbiorcach i przypomnień.
- Jasne wskazanie, że funkcje wymagają oficjalnego API, odpowiednich uprawnień i połączenia.
- Brak udawanych danych z prawdziwej strony.

### 6. Bezpieczeństwo i prywatność
- Widoczny stan połączenia i tokenów.
- Informacje o bezpiecznym OAuth.
- Zasada minimalnych uprawnień.
- Ostrzeżenie przed wpisywaniem hasła Facebooka w aplikacji.
- Przycisk do usunięcia lokalnych wpisów planera z potwierdzeniem.
- `allowBackup=false` i wyłączony ruch cleartext HTTP w manifeście.

### 7. Ustawienia
- Motyw systemowy, jasny i ciemny, zapamiętywany po ponownym uruchomieniu.
- Informacje o wersji i użytych technologiach.
- Obsługa dynamicznych kolorów Androida 12+.

## Struktura projektu

```text
PowderFBManager/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/pl/powder/fbmanager/
│       │   ├── MainActivity.kt
│       │   ├── data/
│       │   │   ├── PlannerPost.kt
│       │   │   └── PlannerStorage.kt
│       │   └── ui/
│       │       ├── PowderRoot.kt
│       │       └── Screens.kt
│       └── res/
├── docs/
│   ├── CHANGELOG.md
│   └── META_INTEGRATION_PLAN.md
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

### Podział odpowiedzialności
- `MainActivity.kt` uruchamia aplikację, ustawia motyw i tworzy lokalny magazyn danych.
- `PowderRoot.kt` odpowiada za nawigację, stan aplikacji i połączenie ekranów.
- `Screens.kt` zawiera interfejsy poszczególnych modułów.
- `PlannerPost.kt` opisuje model pojedynczego wpisu planera.
- `PlannerStorage.kt` zapisuje i odczytuje wpisy lokalne.

## Otwieranie projektu w Android Studio

1. Rozpakuj archiwum ZIP.
2. W Android Studio wybierz **Open** i wskaż folder `PowderFBManager` (folder zawierający główny `settings.gradle.kts`).
3. Użyj JDK 17 dla Gradle.
4. Zainstaluj Android SDK Platform 35 oraz odpowiednie Build Tools z SDK Manager.
5. Wykonaj Gradle Sync.
6. Uruchom aplikację na emulatorze albo urządzeniu z Androidem 8.0 lub nowszym.

W tym archiwum nie ma binarnego Gradle Wrappera (`gradlew`, `gradlew.bat`, `gradle-wrapper.jar`). Jeżeli Android Studio poprosi o skonfigurowanie Gradle, użyj zgodnej instalacji Gradle 8.11.1 lub wygeneruj wrapper poleceniem `gradle wrapper --gradle-version 8.11.1` w katalogu projektu. Wymagania wynikają z użytej wersji Android Gradle Plugin 8.9.2.

## Co jest potrzebne do prawdziwej integracji Meta

1. Utworzenie aplikacji w Meta for Developers i skonfigurowanie właściwych produktów logowania.
2. Zdefiniowanie scenariuszy użytkownika i wymaganych uprawnień dla konkretnych operacji.
3. Zaimplementowanie oficjalnego przepływu OAuth, obsługi anulowania, błędów, wygaśnięcia i cofnięcia tokenu.
4. Pobranie listy stron/zasobów wyłącznie w zakresie dozwolonym dla zalogowanego użytkownika.
5. Użycie Graph API wyłącznie dla endpointów i uprawnień dostępnych dla danej aplikacji, konta i wersji API.
6. Obsługa zgód, zasad platformy, przeglądu aplikacji oraz polityki prywatności.
7. Bezpieczne przechowywanie sekretów po stronie serwera, jeśli architektura będzie ich wymagała. Nie umieszczaj sekretu aplikacji Meta w kodzie APK.
8. Testy integracyjne na kontach testowych i testy odmowy uprawnień.

Szczegóły dalszej architektury znajdują się w `docs/META_INTEGRATION_PLAN.md`.

## Ograniczenia 0.2.0

- Brak prawdziwego logowania Meta / OAuth.
- Brak połączenia z Graph API.
- Dane analityczne są przykładowe.
- Planer jest listą lokalnych notatek, a nie harmonogramem systemowym.
- Brak automatycznej publikacji, wiadomości, zaproszeń i moderacji.
- Brak powiadomień systemowych.
- Brak synchronizacji między urządzeniami.
- Brak testów jednostkowych i instrumentacyjnych w tym wydaniu.
- Brak Gradle Wrappera w archiwum.

## Kierunek 0.3.0

Proponowany następny etap:
1. Wydzielenie ViewModeli i repozytoriów oraz dodanie testów.
2. Zastąpienie SharedPreferences przez DataStore lub Room, jeśli pojawią się bardziej rozbudowane dane.
3. Walidacja i edycja wpisów planera.
4. Lokalna obsługa przypomnień z jasnym wyborem zgód użytkownika.
5. Warstwa `MetaRepository` z interfejsem i implementacją mock, przygotowana do późniejszego podłączenia oficjalnego API.
6. Dopiero po skonfigurowaniu aplikacji Meta: OAuth, wybór strony i pobieranie rzeczywistych danych.
