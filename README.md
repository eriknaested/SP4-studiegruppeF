# PensionistHub – Funktionelle krav

## Formål

PensionistHub skal gøre det nemt for pensionister at finde arrangementer, tilmelde sig dem og komme i kontakt med andre deltagere. Målet er at styrke fællesskabet og gøre det lettere at deltage i sociale aktiviteter.

## Domænet

Systemet samler arrangementer for pensionister på et enkelt sted. En arrangør opretter et event med oplysninger om, hvad der skal ske, hvor og hvornår, og hvor mange der kan deltage. Brugerne kan se de planlagte events, finde dem der passer til deres interesser og melde sig til, så længe der er ledige pladser. På eventerne kan de se, hvem der ellers deltager, og bruge kommentarerne til at stille spørgsmål eller aftale praktiske ting, fx samkørsel.

## Entiteter

- **Bruger:** En person på mindst 60 år med navn, brugernavn, adgangskode, e-mail, fødselsår og eventuelt en beskrivelse af sig selv (bio).
- **Event:** Et arrangement med titel, beskrivelse, sted, start- og sluttidspunkt og et maksimalt antal deltagere.
- **Kategori:** En type aktivitet, som bruges til at gruppere events.
- **Tilmelding:** Angiver, at en bruger deltager i et bestemt event.
- **Kommentar:** En tekst, som en bruger skriver til et event, med tidspunkt for oprettelsen.

## Funktionelle krav

### Brugere og profiler

1. En person skal kunne oprette sig som bruger.
2. En bruger skal kunne logge ind og ud.
3. En bruger skal kunne se og redigere sin egen profil.
4. En bruger skal kunne se, hvilke events vedkommende er tilmeldt.

### Events

5. En bruger skal kunne se en oversigt over events.
6. En bruger skal kunne se detaljer om et event, herunder deltagere og antal ledige pladser.
7. En bruger skal kunne tilmelde og afmelde sig et event.

### Kommentarer

8. En bruger skal kunne læse og skrive kommentarer til et event.
9. Man kan se tidspunkt for kommentarer.

## Regler

- Man skal være mindst 60 år for at oprette sig.
- Et brugernavn må kun bruges af én bruger.
- Man skal være logget ind for at bruge systemets funktioner.
- En bruger må kun redigere sin egen profil.
- En bruger kan kun være tilmeldt det samme event én gang.
- Et event kan ikke have flere deltagere end det maksimale antal.
- Man kan ikke tilmelde sig et event, der er afsluttet.
- Et events sluttidspunkt skal ligge efter starttidspunktet.

## Relationer

- En bruger kan være tilmeldt mange events, og et event kan have mange deltagere.
- Et event kan have flere kategorier, og en kategori kan omfatte mange events.
- Et event kan have mange kommentarer.
- Hver kommentar er skrevet af én bruger og hører til ét event.