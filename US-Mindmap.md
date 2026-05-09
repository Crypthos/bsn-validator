# BSN Validator - Persoonlijk Werkplan (TDD)

## 0) Statusoverzicht

| Story | Status | % |
| --- | --- | --- |
| Story 1 - Formaatvalidatie | Gereed | 100% |
| Story 2 - 11-proef validatie | Gereed | 100% |
| Story 3 - REST endpoint | Gereed | 100% |
| Story 4 - HTML pagina | Deels gereed | 70% |
| Story 5 - Integratie/API tests | Gereed | 100% |
| Story 6 - Sonar + refactor | Niet gestart | 0% |

---

## 1) Waar sta ik nu?

De backend van de BSN-validator is functioneel:

- `BsnValidator` valideert formaat en 11-proef.
- `BsnValidationController` biedt `POST /api/bsn/validate`.
- `BsnControllerTest` test de endpoint met geldige en ongeldige invoer.
- `BsnHtmlPageTest` test dat de HTML-pagina bestaat en de juiste UI-elementen bevat.
- `index.html` bevat een statische BSN-validator UI.
- `bsn-validator.css` bevat de styling in een aparte CSS-map.

Belangrijk: de HTML-pagina heeft nu nog geen JavaScript-logica. De knop is visueel aanwezig, maar verstuurt nog geen request naar de REST endpoint.

---

## 2) TDD-regel voor de volgende stap

Voor de volgende stap moet eerst een test worden toegevoegd of aangepast die faalt.

Gewenste RED:

- De HTML-pagina bevat een gekoppeld JavaScript-bestand.
- De pagina bevat code die `POST /api/bsn/validate` aanroept.
- Het resultaatgebied kan een geldig of ongeldig resultaat tonen.

Daarna pas JavaScript toevoegen om de test groen te maken.

---

## 3) Kleine user stories

## Story 1 - Formaatvalidatie

**Als gebruiker** wil ik dat BSN-invoer zonder 9 cijfers ongeldig is,  
**zodat** evidente fouten meteen worden afgekeurd.

Acceptatie:

- `null` is ongeldig
- lengte kleiner dan 9 is ongeldig
- lengte groter dan 9 is ongeldig
- niet-numerieke invoer is ongeldig

Status: Gereed (100%)

---

## Story 2 - 11-proef validatie

**Als gebruiker** wil ik dat een 9-cijferig BSN ook de officiele 11-proef haalt,  
**zodat** alleen echte geldige BSN's positief terugkomen.

Acceptatie:

- bekende geldige test-BSN's zijn geldig
- bekende ongeldige 9-cijferige nummers zijn ongeldig

Status: Gereed (100%)

---

## Story 3 - REST endpoint

**Als client** wil ik een endpoint waar ik een BSN stuur en JSON terugkrijg,  
**zodat** andere systemen mijn validator kunnen gebruiken.

Acceptatie:

- endpoint accepteert BSN-input
- JSON-response bevat minimaal invoer en valid/invalid
- foute input geeft een consistente response

Status: Gereed (100%)

Geimplementeerd:

- `POST /api/bsn/validate`
- request: `{"bsn": "..."}`
- response: `{"bsn": "...", "valid": true/false}`
- controller: `BsnValidationController`

---

## Story 4 - HTML pagina

**Als gebruiker** wil ik via een simpel formulier BSN invullen,  
**zodat** ik zonder Postman direct kan testen.

Acceptatie:

- inputveld en knop zichtbaar
- resultaatmelding zichtbaar op pagina
- pagina is netjes gestyled
- knop roept de bestaande REST endpoint aan
- resultaatmelding toont geldig of ongeldig

Status: Deels gereed (70%)

Gereed:

- `src/main/resources/static/index.html`
- `src/main/resources/static/css/bsn-validator.css`
- centrale BSN-input UI
- DigiD/Rijksoverheid-achtige stijl
- Nederlandse vlag als visueel merk-element
- `BsnHtmlPageTest`

Nog te implementeren:

- JavaScript-bestand toevoegen, bijvoorbeeld `src/main/resources/static/js/bsn-validator.js`
- HTML linken aan dat JavaScript-bestand
- submit/click handler toevoegen
- `fetch("api/bsn/validate", ...)` of `fetch("/api/bsn/validate", ...)` uitvoeren
- `resultMessage` vullen met `Geldig BSN` of `Ongeldig BSN`
- eventueel styling toevoegen voor geldige/ongeldige melding

---

## Story 5 - Integratie/API tests

**Als developer** wil ik endpoint tests,  
**zodat** ik zeker weet dat controller en validator samen goed werken.

Acceptatie:

- test op geldige BSN response
- test op ongeldige BSN response
- test op null of korte invoer

Status: Gereed (100%)

Geimplementeerd in `BsnControllerTest`:

- `testValidBsnEndpoint`
- `testInvalidBsnEndpoint`
- `testNullBsnEndpoint`
- `testShortBsnEndpoint`

---

## Story 6 - Sonar + refactor

**Als teamlid** wil ik Sonar-issues oplossen,  
**zodat** code maintainable en schoon is.

Acceptatie:

- belangrijke issues opgelost
- geen overbodige complexiteit
- testnamen en methoden duidelijk
- unit tests starten geen Spring-context als dat niet nodig is

Status: Niet gestart (0%)

---

## 4) Eerstvolgende concrete actie

De volgende implementatiestap is Story 4 afmaken:

1. RED: voeg een test toe die controleert dat `index.html` een script linkt, bijvoorbeeld `js/bsn-validator.js`.
2. GREEN: maak `src/main/resources/static/js/bsn-validator.js`.
3. GREEN: voeg JavaScript toe dat de input naar `/api/bsn/validate` stuurt.
4. GREEN: toon het resultaat in `#resultMessage`.
5. REFACTOR: verplaats eventuele styling voor valid/invalid status naar `bsn-validator.css`.

Daarna pas Story 6 oppakken:

- `@SpringBootTest` uit pure unit tests halen waar mogelijk.
- Testnamen verduidelijken.
- Sonar draaien en issues oplossen.

---

## 5) Commit-strategie

Aanbevolen volgende commits:

1. `test: add html page test for bsn validator ui`
2. `feat: add styled bsn validator html page`
3. `refactor: move bsn validator styling to css file`
4. `test: require html page to load validator script`
5. `feat: connect bsn validator page to api endpoint`
6. `refactor: clean up tests and sonar findings`

---

## 6) Zelfcheck voor commit

- [ ] Nieuwe test faalt eerst om de juiste reden.
- [ ] Productiecode is minimaal genoeg om de test groen te maken.
- [ ] HTML, CSS en JavaScript staan gescheiden.
- [ ] De pagina gebruikt de bestaande endpoint, geen dubbele validatielogica in JavaScript.
- [ ] Alle tests draaien groen met `.\mvnw.cmd test`.
