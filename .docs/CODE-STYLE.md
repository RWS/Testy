<!--LLM_GENERATED_START-->
# Code style

The conventions below are observed in the Java source and tests; they are not aspirations.

## Enforced by tooling

No Java formatter or linter configuration was found. `pom.xml` sets Java source/target to 17 and configures a TestNG suite, but neither enforces formatting or style.

## Naming

- Unit test classes commonly end in `Test` (for example, `src/test/java/com/sdl/unit/extjs6/grid/GridTest.java`); browser integration tests commonly end in `IntegrationTest` (for example, `src/test/java/com/sdl/selenium/extjs6/button/ButtonIntegrationTest.java`).
- TestNG test methods use descriptive camelCase names, such as `getPathSelectorCorrectlyFromConstructors` in `GridTest`.

## File and folder organisation

- Shared browser abstractions live under `src/main/java/com/sdl/selenium/web/`, with focused subpackages such as `form`, `button`, and `table`.
- UI-specific controls live under framework-named packages such as `extjs6/form` and `materialui/button`.
- Unit tests mirror those package families under `src/test/java/com/sdl/unit/`; browser integration tests are under `src/test/java/com/sdl/selenium/`.

## Boundaries

The code uses shared web abstractions beneath framework-specific controls: `extjs6/grid/Grid.java` extends `web/table/Table`, and `extjs6/tree/Tree.java` extends `WebLocator`. This is an observed design pattern, not an architecture rule enforced by a dedicated test or linter.

## Patterns to follow

- Prefer the shared `web` abstractions for general browser behavior, then add UI-specific behavior in the matching framework package. `src/main/java/com/sdl/selenium/extjs6/grid/Grid.java` is a representative example.
- The configured Maven unit suite is TestNG XML at `src/test/resources/unit/testng-unit.xml`. TestNG tests using data providers are present; JUnit 5 tests also exist, so check the suite configuration when adding or moving tests.

<!--LLM_GENERATED_END-->

<!-- CODE-STYLE.md template v1.2.0 (rws-init skill).
     This line is provenance, not a to-do — leave it in place once the file is real,
     unlike the brackets above.
     The LLM_GENERATED markers above are how a later run tells generated content from
     anything a person adds. Keep human-written text outside them. -->
