## Student Informatie

Voornaam: Kevin

Achternaam: Newland

Studentennummer: 500779456

## Opdracht Software Testing

### 1. Git log

```
Plaats hier de resultaten van het volgende commando: git log --pretty=format:"%hx %ad%x09%s" --date=short`
dae3e32 2026-05-09	test(BsnHtmlPageTest): enhance HTML page test to verify CSS link and UI elements
9b2e6f2 2026-05-09	feat(index.html, bsn-validator.css): add complete HTML structure and styling for BSN Validator
5220761 2026-05-09	feat(index.html): add initial HTML structure for BSN Validator
2e55fec 2026-05-09	:test_tube:feat(US-Mindmap): update status of completed stories and add implementation details for BSN validation feat(BsnHtmlPageTest): add test for HTML page rendering with BSN form and result area
ae0f1ee 2026-05-09	test(BsnControllerTest): update BSN validation test to use nullValue matcher
ebf4852 2026-05-09	feat(pom.xml): add spring-boot-starter-test dependency for improved testing support
ed6af16 2026-05-09	docs(US-Mindmap): add status overview table and per-story status labels
ed0aa58 2026-04-28	refactor(BsnValidationController): add class-level request mapping and update POST endpoint path
fffe902 2026-04-28	feat(BsnValidationController): add POST endpoint for BSN validation with request and response models
d8b5e02 2026-04-28	docs(README-SOFTWARETESTING): update student information and add recent git log output
147d123 2026-04-27	test(BsnControllerTest): fix assertion order for null and short BSN validation responses
b4f0052 2026-04-27	test(BsnControllerTest): add MockMvc validation for invalid, null, and short BSN inputs
67566e3 2026-04-27	style(BsnValidationController): remove unnecessary blank line for code cleanliness
1660cf1 2026-04-27	test(deps): add spring-boot-webmvc-test dependency for enhanced testing support
b0ccad8 2026-04-27	test(deps): add spring-boot-webmvc-test dependency for enhanced testing support
40360a9 2026-04-27	:art: refactor(BsnRequest, BsnResponse): update toString format for improved readability
ea2f87e 2026-04-08	feat(test): enhance BsnValidationControllerTest with additional test cases and MockMvc setup
e4600ed 2026-04-07	:white_check_mark: feat(test): add BsnValidationControllerTest for testing BSN validation endpoints
23fa4ce 2026-03-31	:bug: feat(BsnResponse): add isValid method to retrieve validation status
23325ef 2026-03-31	:bug: refactor(BsnValidator): make constructor private to prevent instantiation
a051a56 2026-03-31	:bug: feat(BsnResponse): add BsnResponse model for encapsulating BSN validation results
d1ec3bd 2026-03-31	:bug: refactor(test): rename BsnRestTestApplicationTests to BsnValidatorTest for clarity
76aafe9 2026-03-31	:bug: feat(Controller): add BsnValidationController class for handling BSN validation requests
57b8ba9 2026-03-31	:bug: feat(BsnRequest): add BsnRequest model with getter, setter, and constructors
5bbcc15 2026-03-31	:bug: test(BsnRestTest): add tests for invalid BSN cases including blank input and update valid BSN test
a124042 2026-03-31	:bug: feat(BsnValidator): enhance BSN validation to include blank check and improve code clarity
d28ecb1 2026-03-30	:bug: feat(BsnValidator): improve BSN validation logic to ensure only digits are processed
f84d69f 2026-03-27	:fire: fix(test): removed invalid BSN test case for clarity
4d35f81 2026-03-27	:bug: refactor(pom): add packaging type to pom.xml
e81174a 2026-03-15	:necktie: fix(test): comment out invalid BSN test case for clarity
1d4174e 2026-03-15	:necktie: fix(test): comment out invalid BSN test case for clarity
f2a4ae4 2026-03-15	:bug: refactor(pom): update artifact details and add SonarQube properties
155dca7 2026-03-15	:bug: refactor(test): rename test methods for clarity and update test cases
1b1c050 2026-03-15	:bug: fix(bsn): reject BSN validation with non-numeric characters
d4fa671 2026-03-15	:fire: Remove unused contextLoads test
272d341 2026-03-15	:bug: Update BsnValidator logic to check BSN length
ff45f62 2026-03-15	:heavy_plus_sign: Add README for Software Testing assignment
0953323 2026-03-15	:bug: Fix BSN validation tests and add case for non-numeric characters
933ea6e 2026-03-12	:heavy_plus_sign: Implement BsnValidator class with initial validation method
79933b9 2026-03-12	:test_tube: Add unit tests for BsnValidator class
5eabfba 2026-03-04	Initial commit
```

### 2. Sonarqube

Een gedateerde screenshot van het overzicht van de volgende kwaliteitspoorten(https://docs.sonarqube.org/latest/user-guide/quality-gates/): Reliability, Security, Maintainability, Coverage en Duplications. Geef een korte bespreking van de resultaten.

![](/replace-this-with-path-to-your-png-file/dated-screenshot-sonarqube-qualitygates.png)  

### 3. Test Driven Development

Uw beste testklasse codefragmenten met een reden waarom de eenheidstests "goede" tests zijn. Geef een link naar de testklasse en de klasse die wordt getest in Git.

Huidige TDD-status:

- `BsnValidatorTest` test de pure BSN-validatieregels.
- `BsnControllerTest` test de REST endpoint `POST /api/bsn/validate`.
- `BsnHtmlPageTest` test dat de HTML-pagina beschikbaar is en de verwachte UI-elementen bevat.
- De HTML UI is statisch gemaakt en de CSS is gescheiden in `src/main/resources/static/css/bsn-validator.css`.

Voorbeeld goede test:

```java
@Test
void htmlPageShowsBsnFormAndResultArea() throws Exception {
    mockMvc.perform(get("/index.html"))
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("<form")))
            .andExpect(content().string(containsString("href=\"css/bsn-validator.css\"")))
            .andExpect(content().string(containsString("id=\"bsnInput\"")))
            .andExpect(content().string(containsString("id=\"validateButton\"")))
            .andExpect(content().string(containsString("id=\"resultMessage\"")));
}
```

Waarom dit een goede test is:

- De test controleert zichtbaar gebruikersgedrag: de pagina moet bestaan.
- De test controleert de belangrijkste UI-elementen uit de user story.
- De test controleert dat styling via een apart CSS-bestand wordt geladen.
- De test bevat nog geen JavaScript-validatielogica, omdat die story nog niet volledig is geimplementeerd.

Volgende implementatie:

1. Voeg eerst een falende test toe die controleert dat de HTML een JavaScript-bestand linkt.
2. Maak daarna `src/main/resources/static/js/bsn-validator.js`.
3. Laat JavaScript de bestaande endpoint `/api/bsn/validate` aanroepen.
4. Toon `Geldig BSN` of `Ongeldig BSN` in `#resultMessage`.

[link-to-your-class-under-test](/somerepo/path-to-file)

[link-to-your-test-class](/somerepo/path-to-file)

### 4. Code Reviews

Screenshots van de codebeoordelingen die je hebt uitgevoerd op de code van een andere student als opmerkingen in Gitlab: Geef een link naar de opmerkingen in Gitlab.

![](/replace-this-with-path-to-your-png-file/screenshot-code-reviews.png) 

[link-naar-commentaar-op-iemands-code](/somerepo/path-to-file)



