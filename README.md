# Selenium Mini Project

QA Automation mini projekat sa **Java + Selenium WebDriver + TestNG + Maven** koristeci **Page Object Model (POM)** pattern.

## Tech Stack

| Tehnologija | Verzija | Opis |
|---|---|---|
| Java | 11+ | Programski jezik |
| Maven | 3.8+ | Build tool i dependency management |
| Selenium WebDriver | 4.18.1 | Browser automation |
| TestNG | 7.9.0 | Test framework |
| WebDriverManager | 5.7.0 | Automatski setup ChromeDriver-a |
| Chrome | latest | Browser za testove |

## Struktura projekta

```
selenium-mini-project/
├── pom.xml                          # Maven konfiguracija sa svim dependency-jima
├── testng-smoke.xml                 # TestNG suite - smoke testovi
├── testng-regression.xml            # TestNG suite - regression testovi
├── run-smoke.sh / .bat              # Skripte za pokretanje smoke testova
├── run-regression.sh / .bat         # Skripte za pokretanje regression testova
├── .github/workflows/ci.yml         # GitHub Actions CI konfiguracija
├── data/                            # Folder za test data (upload fajlovi itd.)
├── test-results/                    # Folder gde TestNG cuva rezultate
└── src/
    ├── main/java/com/miniproject/
    │   ├── base/
    │   │   └── BasePage.java        # Bazna klasa - zajednicke funkcije (click, type, pause...)
    │   ├── pages/
    │   │   ├── GoogleHomePage.java   # POM - Google pocetna (locatori u konstruktoru)
    │   │   └── GoogleResultsPage.java # POM - Google rezultati (locatori u konstruktoru)
    │   ├── utils/
    │   │   └── AssertionHelper.java  # Predefinisani assert-i
    │   └── config/
    │       └── Config.java           # Ucitava config.properties
    ├── main/resources/
    │   └── config.properties         # Base URL, search query, timeout-i
    └── test/java/com/miniproject/tests/
        ├── BaseTest.java             # Setup/teardown WebDriver-a
        └── GoogleSearchTest.java     # Smoke + regression testovi
```

## Preduslovi

Pre nego sto pocnes, instaliraj:

1. **Java JDK 11+**
   ```bash
   # Proveri verziju
   java -version
   ```
   Download: https://adoptium.net/

2. **Maven 3.8+**
   ```bash
   # Proveri verziju
   mvn -version
   ```
   Download: https://maven.apache.org/download.cgi

3. **Google Chrome** (latest stable)
   Download: https://www.google.com/chrome/

> **Napomena:** ChromeDriver se automatski instalira preko WebDriverManager-a — ne treba ti rucni setup!

## Setup projekta

```bash
# 1. Kloniraj repo
git clone https://github.com/<your-username>/selenium-mini-project.git
cd selenium-mini-project

# 2. Instaliraj dependency-je
mvn clean install -DskipTests
```

## Pokretanje testova

### Smoke testovi (brza provera kriticnih funkcija)
```bash
# Linux/Mac
./run-smoke.sh

# Windows
run-smoke.bat

# Ili direktno sa Maven-om
mvn clean test -DsuiteXmlFile=testng-smoke.xml
```

### Regression testovi (kompletna test suite)
```bash
# Linux/Mac
./run-regression.sh

# Windows
run-regression.bat

# Ili direktno sa Maven-om
mvn clean test -DsuiteXmlFile=testng-regression.xml
```

### Headless mode (bez otvaranja browsera - za CI)
```bash
mvn clean test -DsuiteXmlFile=testng-regression.xml -Dheadless=true
```

## Debugging sa pause()

Projekat ima ugradjenu `pause()` metodu koja radi slicno Playwright Inspector-u:

1. Dodaj `pause()` poziv u testu gde zelis da zaustavis izvrsavanje
2. Pokreni test
3. Browser ce ostati otvoren, a u terminalu ces videti:
   ```
   ========== TEST PAUSED ==========
   Current URL: https://www.google.com
   Page Title:  Google
   Inspect the browser, then press ENTER to continue...
   =================================
   ```
4. Inspektuj browser rucno (DevTools, elementi itd.)
5. Pritisni **Enter** u terminalu da nastavis test

Primer upotrebe u testu:
```java
GoogleHomePage homePage = new GoogleHomePage(driver);
homePage.open();
homePage.pause();  // Test se pauzira ovde
```

## Test rezultati

Nakon pokretanja testova, rezultati se nalaze u:
- `test-results/` — TestNG XML/HTML reporti

## CI/CD

Projekat koristi **GitHub Actions** za automatsko pokretanje testova:

- **Push na `main`/`master`** — pokrecu se smoke pa regression testovi
- **Pull Request** — isto, testovi moraju proci pre merge-a
- Testovi se pokrecu u **headless** modu na Ubuntu runner-u
- Test rezultati se uploaduju kao **artifacts** u GitHub-u

Workflow fajl: `.github/workflows/ci.yml`

## Kako dodati novi test

1. Napravi novu Page klasu u `src/main/java/com/miniproject/pages/` (locatori u konstruktoru)
2. Dodaj page actions kao metode
3. Napravi test klasu u `src/test/java/com/miniproject/tests/` koja extend-uje `BaseTest`
4. Koristi `@Test(groups = {"smoke"})` ili `@Test(groups = {"regression"})` anotaciju
5. Koristi `AssertionHelper` za assert-e
6. Dodaj klasu u `testng-smoke.xml` i/ili `testng-regression.xml`

## Konfiguacija

Izmeni `src/main/resources/config.properties`:

```properties
baseURL=https://www.google.com
searchQuery=Selenium WebDriver
expectedResultText=selenium.dev
implicitWaitSeconds=10
pageLoadTimeoutSeconds=30
```
