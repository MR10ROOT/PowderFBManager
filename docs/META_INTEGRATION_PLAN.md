# Plan przyszłej integracji Meta

Ten dokument opisuje bezpieczny kierunek integracji. Nie oznacza, że funkcje są już zaimplementowane.

## Docelowy podział warstw

```text
Compose UI
   |
   v
ViewModel / stan ekranu
   |
   v
Repozytoria domenowe
   |----------------------|
   v                      v
PlannerRepository     MetaRepository
   |                      |
   v                      v
Room / DataStore       Meta API client
                          |
                          v
                    Oficjalne Graph API
```

Interfejs Compose nie powinien samodzielnie wykonywać żądań HTTP ani przechowywać tokenów. Widoki powinny komunikować się z ViewModelami, a te z repozytoriami. Integrację warto zacząć od interfejsu `MetaRepository` oraz implementacji demonstracyjnej, dzięki czemu aplikacja będzie testowalna bez prawdziwego konta.

## Przykładowe moduły docelowe

- `MetaAuthRepository`: stan uwierzytelnienia i obsługa przepływu logowania.
- `PageRepository`: lista stron, do których użytkownik może legalnie uzyskać dostęp.
- `InsightsRepository`: dostępne metryki statystyczne.
- `PublishingRepository`: tworzenie i publikowanie treści, jeśli typ strony, konto, aplikacja i uprawnienia na to pozwalają.
- `CommunityRepository`: dostępne komentarze lub wiadomości, tylko w granicach oficjalnych API i przyznanych uprawnień.

## Zasady bezpieczeństwa

- Nigdy nie prosić użytkownika o hasło do Facebooka.
- Korzystać z oficjalnego logowania OAuth i aktualnych zaleceń Meta.
- Nie umieszczać App Secret w aplikacji mobilnej.
- Żądać minimalnych uprawnień, potrzebnych dla wybranej funkcji.
- Obsługiwać brak zgody, anulowanie, błąd sieci, wygaśnięcie tokenu i cofnięcie dostępu.
- Ograniczać logowanie danych i nigdy nie logować tokenów.
- Zapewnić możliwość rozłączenia konta i usunięcia danych lokalnych.
- Przy funkcjach serwerowych chronić endpointy, sesje i dane użytkownika.

## Etapy wdrożenia

1. Zarejestrować aplikację i skonfigurować ją w panelu Meta for Developers.
2. Określić dokładne przypadki użycia oraz endpointy, które są potrzebne.
3. Sprawdzić aktualną dokumentację, dostępność uprawnień i wymagania App Review dla każdego przypadku użycia.
4. Zaprojektować przepływ OAuth zgodny z aktualną dokumentacją Meta.
5. Zaimplementować obsługę tokenów bez osadzania sekretów w APK.
6. Dodać repozytorium i mapowanie błędów API.
7. Dodać testy dla braku uprawnień, wygasłego tokenu, pustej listy stron i błędów sieci.
8. Zaktualizować politykę prywatności i wymagane informacje dla użytkowników.

## Ważne ograniczenie

Dostępność funkcji Meta zmienia się zależnie od typu konta, rodzaju strony/zasobu, wersji API, statusu aplikacji, regionu i zatwierdzonych uprawnień. Nie należy zakładać, że dowolny endpoint będzie dostępny. Każdą funkcję trzeba potwierdzić w bieżącej dokumentacji Meta przed implementacją.
