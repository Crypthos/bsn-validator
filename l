147d123x 2026-04-27	test(BsnControllerTest): fix assertion order for null and short BSN validation responses
b4f0052x 2026-04-27	test(BsnControllerTest): add MockMvc validation for invalid, null, and short BSN inputs
67566e3x 2026-04-27	style(BsnValidationController): remove unnecessary blank line for code cleanliness
1660cf1x 2026-04-27	test(deps): add spring-boot-webmvc-test dependency for enhanced testing support
b0ccad8x 2026-04-27	test(deps): add spring-boot-webmvc-test dependency for enhanced testing support
40360a9x 2026-04-27	:art: refactor(BsnRequest, BsnResponse): update toString format for improved readability
ea2f87ex 2026-04-08	feat(test): enhance BsnValidationControllerTest with additional test cases and MockMvc setup
e4600edx 2026-04-07	:white_check_mark: feat(test): add BsnValidationControllerTest for testing BSN validation endpoints
23fa4cex 2026-03-31	:bug: feat(BsnResponse): add isValid method to retrieve validation status
23325efx 2026-03-31	:bug: refactor(BsnValidator): make constructor private to prevent instantiation
a051a56x 2026-03-31	:bug: feat(BsnResponse): add BsnResponse model for encapsulating BSN validation results
d1ec3bdx 2026-03-31	:bug: refactor(test): rename BsnRestTestApplicationTests to BsnValidatorTest for clarity
76aafe9x 2026-03-31	:bug: feat(Controller): add BsnValidationController class for handling BSN validation requests
57b8ba9x 2026-03-31	:bug: feat(BsnRequest): add BsnRequest model with getter, setter, and constructors
5bbcc15x 2026-03-31	:bug: test(BsnRestTest): add tests for invalid BSN cases including blank input and update valid BSN test
a124042x 2026-03-31	:bug: feat(BsnValidator): enhance BSN validation to include blank check and improve code clarity
d28ecb1x 2026-03-30	:bug: feat(BsnValidator): improve BSN validation logic to ensure only digits are processed
f84d69fx 2026-03-27	:fire: fix(test): removed invalid BSN test case for clarity
4d35f81x 2026-03-27	:bug: refactor(pom): add packaging type to pom.xml
e81174ax 2026-03-15	:necktie: fix(test): comment out invalid BSN test case for clarity
1d4174ex 2026-03-15	:necktie: fix(test): comment out invalid BSN test case for clarity
f2a4ae4x 2026-03-15	:bug: refactor(pom): update artifact details and add SonarQube properties
155dca7x 2026-03-15	:bug: refactor(test): rename test methods for clarity and update test cases
1b1c050x 2026-03-15	:bug: fix(bsn): reject BSN validation with non-numeric characters
d4fa671x 2026-03-15	:fire: Remove unused contextLoads test
272d341x 2026-03-15	:bug: Update BsnValidator logic to check BSN length
ff45f62x 2026-03-15	:heavy_plus_sign: Add README for Software Testing assignment
0953323x 2026-03-15	:bug: Fix BSN validation tests and add case for non-numeric characters
933ea6ex 2026-03-12	:heavy_plus_sign: Implement BsnValidator class with initial validation method
79933b9x 2026-03-12	:test_tube: Add unit tests for BsnValidator class
5eabfbax 2026-03-04	Initial commit