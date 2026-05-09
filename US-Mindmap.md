# BSN Validator – Persoonlijk Werkplan (TDD)

## 0) Statusoverzicht (stories)

| Story | Status | % |
| --- | --- | --- |
| Story 1 — Formaatvalidatie | Gereed | 100% |
| Story 2 — 11-proef validatie | Gereed | 100% |
| Story 3 — REST endpoint | Gereed | 100% |
| Story 4 — HTML pagina | Niet gestart | 0% |
| Story 5 — Integratie/API tests | Gereed | 100% |
| Story 6 — Sonar + refactor | Niet gestart | 0% |

---

## 1) Waar sta ik nu?

Op basis van mijn huidige bestanden:

- `src/test/java/com/newlanditsolutions/bsnresttest/BsnRestTestApplicationTests.java`
- `src/main/java/com/newlanditsolutions/bsnresttest/BsnValidator.java`

### Wat gaat goed
- Ik heb al meerdere tests geschreven (null, te kort, te lang, non-numeric).
- Ik heb een aparte `BsnValidator` klasse gemaakt, wat prima is voor SRP (single responsibility).
- Ik ben al bezig met een test-first mindset.

### Wat nog beter moet (belangrijk)
1. **Een test lijkt inhoudelijk fout**
   - `assertTrue(BsnValidator.isValidBsn("123456789"))` is waarschijnlijk geen geldige BSN volgens de 11-proef.
2. **Regex-check in validator klopt niet**
   - `bsn.matches("[a-zA-Z]/g")` is geen juiste Java-regex voor “alleen cijfers”.
3. **11-proef nog niet geïmplementeerd**
   - Er wordt nu alleen op null/lengte/regex gecontroleerd.
4. **`@SpringBootTest` voor unit test is te zwaar**
   - Voor pure validator-tests is een simpele unit test voldoende; Spring context opstarten is dan niet nodig.

---

## 2) Is een `BsnValidator` klasse tegen TDD?

**Nee.**  
TDD betekent niet “geen klasse maken”. Het betekent:

1. Eerst falende test (RED)
2. Minimaal code om test te laten slagen (GREEN)
3. Opruimen/refactoren (REFACTOR)

Dus een `BsnValidator` klasse maken is juist goed, **zolang hij ontstaat vanuit falende tests**.

---

## 3) Wat is een assert en hoe kies ik de juiste?

Een **assert** is een controle in je test: “dit verwacht ik”.

### Meest gebruikte asserts
- `assertTrue(...)` → verwacht `true`
- `assertFalse(...)` → verwacht `false`
- `assertEquals(expected, actual)` → verwacht exacte waarde
- `assertThrows(...)` → verwacht exception
- `assertNotNull(...)` → verwacht niet-null

### Keuzehulp
- Geeft methode een boolean? → `assertTrue` of `assertFalse`
- Geeft methode een waarde/object? → `assertEquals`
- Verwacht je fout? → `assertThrows`

In jouw geval (`isValidBsn` geeft boolean) zijn `assertTrue` en `assertFalse` logisch.

---

## 4) Kleine user stories (in volgorde)

## Story 1 — Formaatvalidatie
**Als gebruiker** wil ik dat BSN invoer zonder 9 cijfers ongeldig is,  
**zodat** evidente fouten meteen worden afgekeurd.

**Acceptatie**
- `null` → ongeldig
- lengte < 9 → ongeldig
- lengte > 9 → ongeldig
- niet-numeriek → ongeldig

**Status**: Gereed (100%)

---

## Story 2 — 11-proef validatie
**Als gebruiker** wil ik dat een 9-cijferig BSN ook de officiële 11-proef haalt,  
**zodat** alleen echte geldige BSN’s positief terugkomen.

**Acceptatie**
- Bekende geldige test-BSN’s → geldig
- Bekende ongeldige 9-cijferige nummers → ongeldig

**Status**: Gereed (100%)

---

## Story 3 — REST endpoint
**Als client** wil ik een endpoint waar ik een BSN stuur en JSON terugkrijg,  
**zodat** andere systemen mijn validator kunnen gebruiken.

**Acceptatie**
- Endpoint accepteert BSN input
- JSON response bevat minimaal: invoer + valid/invalid
- Foute input geeft nette, consistente response

**Status**: Gereed (100%)

Geïmplementeerd:
- `POST /api/bsn/validate` accepteert JSON `{"bsn": "..."}` via `BsnRequest`
- Geeft `BsnResponse` terug met `bsn` + `valid`
- Controller: `BsnValidationController` onder `/api/bsn`

---

## Story 4 — HTML pagina
**Als gebruiker** wil ik via een simpel formulier BSN invullen,  
**zodat** ik zonder Postman direct kan testen.

**Acceptatie**
- Inputveld + knop
- Resultaatmelding zichtbaar op pagina (geldig/ongeldig)

**Status**: Niet gestart (0%)

---

## Story 5 — Integratie/API tests
**Als developer** wil ik endpoint tests,  
**zodat** ik zeker weet dat controller + validator samen goed werken.

**Acceptatie**
- Test op geldige BSN response
- Test op ongeldige BSN response

**Status**: Gereed (100%)

Geïmplementeerd in `BsnControllerTest`:
- `testValidBsnEndpoint` → geldig BSN `111111110` → `valid: true`
- `testInvalidBsnEndpoint` → ongeldig BSN `123456782` → `valid: false`
- `testNullBsnEndpoint` → null BSN → `valid: false`
- `testShortBsnEndpoint` → te kort BSN → `valid: false`

---

## Story 6 — Sonar + refactor
**Als teamlid** wil ik Sonar-issues oplossen,  
**zodat** code maintainable en schoon is.

**Acceptatie**
- Belangrijke issues opgelost
- Geen overbodige complexiteit
- Testnamen en methoden duidelijk

**Status**: Niet gestart (0%)

---

## 5) Eerstvolgende concrete acties (nu doen)

Stories 1, 2, 3, 5 zijn afgerond. Resterend:

1. **Story 4** — HTML pagina maken met inputveld + knop; resultaat tonen via fetch naar `/api/bsn/validate`.
2. **Story 6** — Sonar draaien, issues oplossen (code smells, coverage, duplicatie).
3. Controleer of `BsnValidatorTest` nog `@SpringBootTest` gebruikt — zo ja, verwijder voor pure unit test.

---

## 6) Commit-strategie (atomaire commits)

Voorbeeldvolgorde:

1. `test: add failing tests for BSN format and checksum rules`
2. `feat: implement BSN format validation and 11-proof algorithm`
3. `refactor: simplify validator and improve test naming`
4. `feat: add REST endpoint for BSN validation`
5. `test: add controller/integration tests for validation endpoint`
6. `feat: add simple HTML form for BSN validation`
7. `chore: address Sonar findings and cleanup`

---

## 7) Definitie van “ik ben goed op weg”

Ik ben goed op weg als:
- Tests eerst komen en eerst falen
- Validator niet alleen lengte checkt maar ook 11-proef
- Endpoint + UI werken op basis van diezelfde validator
- Commits klein en logisch zijn
- Sonar feedback verwerkt is

---

## 8) Korte zelfcheck vóór commit

- [ ] Testnaam beschrijft gedrag (niet alleen technisch)
- [ ] Test kan falen om de juiste reden
- [ ] Geen “toevallige” groene test met fout testdata
- [ ] Productiecode is minimaal genoeg om test te laten slagen
- [ ] Geen onnodige framework-opstart in unit tests