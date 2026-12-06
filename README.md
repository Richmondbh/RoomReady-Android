# RoomReady

Android-app för att kontrollera utrustningen i klassrum och mötesrum. Välj ett rum, kontrollera projektor eller skärm, ljud och nätverk, och spara resultatet. Kontrollhistoriken visar tidigare besök med datum och resultat per punkt.

## Kör lokalt

Öppna projektmappen i Android Studio. Använd Android SDK Platform 35 och en Gradle-JDK på minst 17. Synkronisera projektet och välj **Run** på en emulator eller en Android-enhet med API 26 eller senare.

## Så hänger koden ihop

| Fil | Uppgift |
| --- | --- |
| `MainActivity.kt` | Laddar rumsvalet och byter fragment. |
| `RoomsFragment.kt` | Visar tre exempelrum och vägar till kontroll och historik. |
| `ChecklistFragment.kt` | Läser valen med View Binding och sparar en daterad kontroll. |
| `InspectionDatabase.kt` | Skriver och läser kontroller i en lokal SQLite-tabell. |
| `HistoryFragment.kt` | Visar rummets historik och öppnar resultatet för en kontroll. |
| `res/layout` | Innehåller XML-layouterna som View Binding kopplar till Kotlin-koden. |
| `res/values` och `res/values-sv` | Innehåller engelska och svenska strängresurser. |

Appen fungerar offline. Rummen är fiktiva och databasen börjar med tom historik. I stående och smala fönster visas alternativen lodrätt. I breda liggande fönster visas alternativen på en rad. På större skärmar får innehållet mer marginal.

## Prova appen

1. Öppna historiken för **Klassrum 101**. En ny installation visar att historiken är tom.
2. Starta en kontroll. Försök spara utan att ha kontrollerat någon punkt. Appen ska be dig kontrollera minst en punkt.
3. Markera skärmen som **Underkänd**, ljudet som **Godkänd** och lämna nätverket som **Ej kontrollerad**. Rotera enheten medan checklistan visas och kontrollera att valen finns kvar. Spara sedan kontrollen.
4. Öppna rummets historik. Raden ska visa en underkänd punkt. Tryck på raden och kontrollera de tre resultaten. Historiken för ett annat rum ska vara tom.
5. Byt språk till engelska från rumsvalet. Öppna kontrollen igen. Gränssnittet och statusvärdena ska visas på engelska. Starta om appen och kontrollera att språkvalet och historiken finns kvar.
6. Prova listan och checklistan i både stående och liggande läge, gärna även på en surfplatteemulator.

Projektet använder samma grundidéer som kurskompendiet för XML, View Binding och strängresurser. Fragment används för navigation inom en aktivitet, och SQLite sparar kontrollhistoriken.
