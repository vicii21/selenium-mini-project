# Selenium Mini Project

QA Automation mini projekat: **Java + Selenium WebDriver + TestNG + Maven** sa **Page Object Model (POM)** patternom.

---

## Tech Stack

| Tehnologija | Verzija | Opis |
|---|---|---|
| Java | 11+ | Programski jezik |
| Maven | 3.8+ | Build tool i dependency management |
| Selenium WebDriver | 4.18.1 | Browser automation |
| TestNG | 7.9.0 | Test framework (grupe, suite-ovi, reporti) |
| WebDriverManager | 5.7.0 | Automatski setup ChromeDriver-a |
| Google Chrome | latest | Browser za testove |

---

## Preduslovi

### 1. Java JDK 11+

```bash
java -version
```

Ako nemas: https://adoptium.net/

### 2. Maven 3.8+

```bash
mvn -version
```

Ako nemas: https://maven.apache.org/download.cgi

Na Windows-u dodaj Maven `bin/` folder u `PATH` environment varijablu.

### 3. Google Chrome (latest)

https://www.google.com/chrome/

> ChromeDriver se **automatski** instalira preko WebDriverManager-a. Ne treba rucni setup.

---

## Kreiranje projekta od nule

Ako zelis da reprodukujes ovaj projekat iz praznog direktorijuma:

### Korak 1: Napravi direktorijum i inicijalizuj Maven

```bash
mkdir selenium-mini-project
cd selenium-mini-project
```

### Korak 2: Napravi `pom.xml`

Dodaj ove dependency-je:

```xml
<dependencies>
    <!-- Selenium WebDriver -->
    <dependency>
        <groupId>org.seleniumhq.selenium</groupId>
        <artifactId>selenium-java</artifactId>
        <version>4.18.1</version>
    </dependency>

    <!-- TestNG -->
    <dependency>
        <groupId>org.testng</groupId>
        <artifactId>testng</artifactId>
        <version>7.9.0</version>
        <scope>test</scope>
    </dependency>

    <!-- WebDriverManager -->
    <dependency>
        <groupId>io.github.bonigarcia</groupId>
        <artifactId>webdrivermanager</artifactId>
        <version>5.7.0</version>
    </dependency>
</dependencies>
```

Takodje dodaj `maven-surefire-plugin` da bi mogao da pokreces TestNG suite-ove:

```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-surefire-plugin</artifactId>
    <version>3.2.5</version>
    <configuration>
        <suiteXmlFiles>
            <suiteXmlFile>${suiteXmlFile}</suiteXmlFile>
        </suiteXmlFiles>
        <reportsDirectory>${project.basedir}/test-results</reportsDirectory>
    </configuration>
</plugin>
```

### Korak 3: Napravi folder strukturu

```bash
mkdir -p src/main/java/com/miniproject/{base,pages,utils,config}
mkdir -p src/main/resources
mkdir -p src/test/java/com/miniproject/tests
mkdir -p data
mkdir -p test-results
```

### Korak 4: Napravi klase (redosled)

1. `Config.java` — ucitava `config.properties`
2. `BasePage.java` — zajednicke metode (click, type, wait, login, logout, pause)
3. Page klase (`GoogleHomePage.java`, `GoogleResultsPage.java`) — locatori u konstruktoru
4. `AssertionHelper.java` — predefinisani assert-i
5. `BaseTest.java` — WebDriver setup/teardown + helper metode
6. Test klase (`GoogleSearchTest.java`) — testovi sa grupama

### Korak 5: TestNG suite XML-ovi

Napravi `testng-smoke.xml` i `testng-regression.xml` u root-u projekta.

### Korak 6: Git init i push

```bash
git init
git add -A
git commit -m "Initial commit"
git branch -M main
git checkout -b stage
git push -u origin main
git push -u origin stage
```

---

## Struktura projekta

```
selenium-mini-project/
├── pom.xml                              # Maven config + dependency-ji
├── testng-smoke.xml                     # TestNG suite - smoke testovi
├── testng-regression.xml                # TestNG suite - regression testovi
├── run-smoke.sh / .bat                  # Skripte za pokretanje smoke
├── run-regression.sh / .bat             # Skripte za pokretanje regression
├── .github/workflows/ci.yml             # GitHub Actions CI
├── data/                                # Test data za upload fajlove
├── test-results/                        # TestNG rezultati (auto-generisano)
└── src/
    ├── main/java/com/miniproject/
    │   ├── base/
    │   │   └── BasePage.java            # Zajednicke metode: click, type, wait,
    │   │                                # login, logout, signIn, pause, uploadFile
    │   ├── pages/
    │   │   ├── GoogleHomePage.java       # POM: locatori u konstruktoru
    │   │   └── GoogleResultsPage.java   # POM: locatori u konstruktoru
    │   ├── utils/
    │   │   └── AssertionHelper.java     # Predefinisani assert-i
    │   └── config/
    │       └── Config.java              # Ucitava config.properties
    ├── main/resources/
    │   └── config.properties            # baseURL, searchQuery, timeout-i
    └── test/java/com/miniproject/tests/
        ├── BaseTest.java                # Setup/teardown + helper metode
        └── GoogleSearchTest.java        # Smoke + regression testovi
```

---

## Konfiguracija

Izmeni `src/main/resources/config.properties`:

```properties
baseURL=https://www.google.com
searchQuery=Selenium WebDriver
expectedResultText=selenium.dev
implicitWaitSeconds=10
pageLoadTimeoutSeconds=30
```

---

## Pokretanje testova

### Smoke testovi (brza provera kriticnih funkcija)

```bash
# Linux/Mac
./run-smoke.sh

# Windows
run-smoke.bat

# Maven direktno
mvn clean test -DsuiteXmlFile=testng-smoke.xml
```

### Regression testovi (kompletna suite)

```bash
# Linux/Mac
./run-regression.sh

# Windows
run-regression.bat

# Maven direktno
mvn clean test -DsuiteXmlFile=testng-regression.xml
```

### Headless mode (bez browsera — za CI ili brze izvrsavanje)

```bash
mvn clean test -DsuiteXmlFile=testng-regression.xml -Dheadless=true
```

### Pokretanje specificne test klase

```bash
mvn clean test -Dtest=GoogleSearchTest
```

### Pokretanje specificnog test metoda

```bash
mvn clean test -Dtest=GoogleSearchTest#testGoogleHomePageLoads
```

### Pokretanje samo jedne grupe

```bash
mvn clean test -Dgroups=smoke
```

---

## Debugging sa pause()

`pause()` metoda radi slicno kao Playwright Inspector — pauzira test i daje ti kontrolu nad browserom.

### Kako koristiti

1. Dodaj `pause()` u testu gde zelis da zaustavis izvrsavanje:

```java
GoogleHomePage homePage = openGoogleHome();
homePage.pause();  // test se pauzira ovde
```

2. Pokreni test. U terminalu ces videti:

```
========== TEST PAUSED ==========
Current URL: https://www.google.com
Page Title:  Google
Inspect the browser, then press ENTER to continue...
=================================
```

3. Otvori DevTools u browseru, inspektuj elemente, testiraj locatore.
4. Kad zavrsis, pritisni **Enter** u terminalu da test nastavi.

> `pause()` ne koristi u CI — samo za lokalni debugging.

---

## Test rezultati

Nakon pokretanja, rezultati se nalaze u `test-results/` folderu:

- `junitreports/` — XML reporti
- `index.html` — otvori u browseru za vizuelni pregled

---

## Data folder

Folder `data/` sluzi za cuvanje fajlova koji se koriste u testovima — npr. fajlovi za upload. Primer upotrebe:

```java
String filePath = System.getProperty("user.dir") + "/data/test-upload.txt";
basePage.uploadFile(fileInputLocator, filePath);
```

---

## Branching strategija

```
main        ← production-ready, regression testovi
  └── stage ← integration branch, smoke testovi
        ├── feature/nova-stranica
        ├── fix/login-bug
        └── ...
```

### Pravila

| Grana | Svrha | CI testovi |
|---|---|---|
| `main` | Stabilan, production-ready kod | Smoke + Regression |
| `stage` | Integration — ovde se spajaju feature grane | Smoke |
| `feature/*`, `fix/*` | Razvoj novih stvari / bugfix | Po PR-u na stage |

### Workflow

1. Napravi feature granu iz `stage`:
   ```bash
   git checkout stage
   git pull origin stage
   git checkout -b feature/nova-stranica
   ```

2. Radi na feature grani, commituj promene.

3. Otvori PR prema `stage`. Smoke testovi se pokrecu automatski.

4. Posle review-a, merge u `stage`.

5. Kad je `stage` stabilan, otvori PR prema `main`. Pokrecu se smoke + regression testovi.

6. Merge u `main` — production-ready.

---

## CI/CD (GitHub Actions)

Workflow fajl: `.github/workflows/ci.yml`

### Sta se pokrece

| Event | Grana | Testovi |
|---|---|---|
| Push | `main` | Smoke + Regression |
| Push | `stage` | Smoke |
| PR | prema `main` | Smoke + Regression |
| PR | prema `stage` | Smoke |

### Kako radi

1. Checkout koda
2. Setup JDK 11 (Temurin)
3. Cache Maven dependency-ja
4. Instalacija Chrome-a
5. Pokretanje testova u headless modu
6. Upload test rezultata kao GitHub Artifacts

Test rezultate mozes preuzeti iz GitHub Actions taba na repo-u.

---

## Kako dodati novi test

1. **Nova stranica?** Napravi Page klasu u `src/main/java/com/miniproject/pages/`:
   - Locatore definisi u konstruktoru kao `By` polja
   - Extend-uj `BasePage`
   - Dodaj metode za akcije na toj stranici

2. **Nov test?** Napravi test klasu u `src/test/java/com/miniproject/tests/`:
   - Extend-uj `BaseTest`
   - Koristi `@Test(groups = {"smoke"})` ili `@Test(groups = {"regression"})`
   - Koristi `AssertionHelper` za assert-e
   - Koristi helper metode iz `BaseTest` (npr. `openGoogleHome()`, `searchGoogle()`)

3. **Dodaj klasu** u `testng-smoke.xml` i/ili `testng-regression.xml`

4. **Ne pisati logiku direktno u testu** — sve sto moze u metodu treba da bude u metodi (BasePage, Page klasa, ili BaseTest helper).
