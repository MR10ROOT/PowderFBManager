# Ręczna lista testowa dla wersji 0.2.0

Testy należy wykonać na emulatorze i przynajmniej jednym urządzeniu fizycznym. Poniższe punkty są planem weryfikacji, a nie deklaracją, że testy zostały już wykonane.

## Start i nawigacja

- [ ] Aplikacja uruchamia się bez błędu.
- [ ] Pojawia się ekran Pulpit.
- [ ] Dolna nawigacja przełącza Start, Wyniki, Planer, Społeczność i Więcej.
- [ ] Kafle pulpitu otwierają odpowiednie widoki.
- [ ] Centrum bezpieczeństwa oraz Ustawienia mają działający przycisk powrotu.
- [ ] Systemowy przycisk Wstecz zamyka podstrony i nie gubi danych planera.
- [ ] Przewijanie działa na małych i dużych ekranach.

## Planer

- [ ] Próba zapisu pustego tytułu jest zablokowana.
- [ ] Można dodać wpis z samym tytułem.
- [ ] Można dodać wpis z treścią i terminem.
- [ ] Nowy wpis pojawia się na liście.
- [ ] Wpis pozostaje po zamknięciu i ponownym uruchomieniu aplikacji.
- [ ] Usunięcie jednego wpisu usuwa tylko wybrany element.
- [ ] Usunięcie wszystkich wpisów wymaga potwierdzenia.
- [ ] Po usunięciu wszystkich wpisów lista jest pusta również po ponownym uruchomieniu.

## Motyw

- [ ] Motyw Systemowy respektuje ustawienie Androida.
- [ ] Motyw Jasny pozostaje jasny po ponownym uruchomieniu.
- [ ] Motyw Ciemny pozostaje ciemny po ponownym uruchomieniu.
- [ ] Tekst, karty i kontrolki pozostają czytelne w każdym motywie.

## Dane demonstracyjne i prywatność

- [ ] Wartości w statystykach są oznaczone jako demonstracyjne.
- [ ] Status Meta pokazuje brak integracji.
- [ ] Żaden ekran nie sugeruje, że wpis został opublikowany na Facebooku.
- [ ] W planerze nie pojawia się żądanie hasła do Facebooka.
- [ ] W ekranie bezpieczeństwa widać, że nie zapisano tokenu.
- [ ] Funkcja czyszczenia usuwa dane planera, ale nie zmienia ustawień motywu.

## Przed wydaniem publicznym

- [ ] Pełna kompilacja Debug i Release.
- [ ] Testy jednostkowe modelu i warstwy zapisu.
- [ ] Testy na różnych rozmiarach ekranów i wersjach Androida.
- [ ] Audyt uprawnień aplikacji i manifestu.
- [ ] Polityka prywatności i opis przetwarzania danych.
- [ ] Testy dostępności: TalkBack, kontrast, rozmiar czcionki.
- [ ] Weryfikacja docelowego procesu OAuth i API zgodnie z aktualną dokumentacją Meta.
