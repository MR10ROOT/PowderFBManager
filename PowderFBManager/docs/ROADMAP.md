# Kierunek rozwoju Powder FB Manager

## 0.2.0 — wersja fundamentowa

Cel: przejście od pojedynczego ekranu demonstracyjnego do wielomodułowej aplikacji lokalnej.

Zawiera pulpit, nawigację, podstawową analitykę demonstracyjną, lokalny planer, centrum społeczności, ekran bezpieczeństwa i ustawienia wyglądu.

## 0.3.0 — jakość i wygoda pracy

Proponowane prace:

- Wydzielenie ViewModeli dla pulpitu, planera, ustawień i przyszłego połączenia Meta.
- Przejście z bezpośredniej obsługi stanu w UI do `StateFlow` i `UiState`.
- Migracja danych planera do Room, jeśli pojawią się kategorie, etykiety, załączniki lub historia.
- Edycja wpisu, wyszukiwanie, filtrowanie i sortowanie planera.
- Przypomnienia lokalne z użyciem WorkManager lub AlarmManager, po dopracowaniu wymagań dla dokładności czasu i zgód.
- Testy jednostkowe repozytorium i testy UI podstawowych przepływów.
- Lepsza obsługa błędów i komunikaty Snackbar.
- Dostępność i dopracowanie interfejsu na tabletach.

## 0.4.0 — przygotowanie integracji

- Interfejs `MetaRepository` niezależny od UI.
- Implementacja demonstracyjna repozytorium.
- Ustandaryzowane modele odpowiedzi, błędów i stanów ładowania.
- Ustawienia połączenia i widok wyboru zasobu, ale bez zgadywania dostępności endpointów.
- Dokumentacja przepływów użytkownika i wymaganych zgód.

## 0.5.0 — integracja Meta po weryfikacji

Zakres zależy od aktualnych możliwości Graph API oraz uprawnień zatwierdzonych dla aplikacji. Kandydatami są:

- oficjalne logowanie OAuth;
- wybór strony lub zasobu, do którego użytkownik ma dostęp;
- rzeczywiste statystyki, jeżeli są dostępne dla wybranego zasobu;
- publikacja treści, jeśli dozwolona dla danej konfiguracji;
- obsługa komentarzy lub wiadomości wyłącznie w granicach oficjalnego API.

Nie należy obiecywać konkretnej funkcji przed sprawdzeniem aktualnych wymagań Meta, statusu aplikacji i dostępnych uprawnień.

## 1.0.0 — kandydat do stabilnego wydania

- pełny zestaw testów;
- obsługa migracji danych;
- polityka prywatności i proces usuwania danych;
- monitoring błędów bez wycieku sekretów;
- sprawdzona integracja i obsługa odłączania konta;
- dokumentacja dla użytkownika i procesu odzyskiwania po błędach.
