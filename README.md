# Nepali Date Converter

A small Java library for converting dates between the **Gregorian (AD)** and
**Bikram Sambat (BS)** calendars.

- **Coordinates:** `com.bidhutkarki:nepali-date-converter:1.0.0`
- **Java:** 17+
- **Dependencies:** none at runtime (JUnit 5 for tests only)

## Install

Add the dependency (after installing to your local/remote repository):

```xml
<dependency>
    <groupId>com.bidhutkarki</groupId>
    <artifactId>nepali-date-converter</artifactId>
    <version>1.0.0</version>
</dependency>
```

## Usage

```java
import com.bidhutkarki.nepalidate.DateConverter;
import com.bidhutkarki.nepalidate.NepaliDate;
import com.bidhutkarki.nepalidate.NepaliMonth;
import java.time.LocalDate;

// AD -> BS
NepaliDate bs = DateConverter.adToBs(LocalDate.of(2023, 4, 14));
System.out.println(bs);            // 2080-01-01
System.out.println(bs.getMonth()); // BAISHAKH

// BS -> AD
LocalDate ad = DateConverter.bsToAd(NepaliDate.of(2080, 1, 1));
System.out.println(ad);            // 2023-04-14

// Convenience interop on NepaliDate
NepaliDate today = NepaliDate.fromLocalDate(LocalDate.now());
LocalDate back   = today.toLocalDate();

// Build a BS date with a named month
NepaliDate d = NepaliDate.of(2076, NepaliMonth.POUSH, 16); // = 2020-01-01 AD
```

## API

| Type | Purpose |
| --- | --- |
| `DateConverter` | Static `adToBs(LocalDate)` and `bsToAd(NepaliDate)` conversions. |
| `NepaliDate` | Immutable, validated BS date. Getters, `compareTo`, `equals`/`hashCode`, `toLocalDate()`, `fromLocalDate(...)`. |
| `NepaliMonth` | Enum of the 12 BS months (`BAISHAKH` … `CHAITRA`). |

## Supported range

Conversions are anchored at **BS 2000-01-01 = AD 1943-04-14** and are backed by a
published days-per-month table covering **BS 2000 through BS 2090** (roughly AD 1943
through AD 2033). Dates outside this range throw `IllegalArgumentException`.

> BS months have a variable number of days published year by year, so conversion relies
> on a lookup table rather than a formula. Values for far-future years may be revised by
> official calendars; verify before relying on dates near the end of the range.

## Build & test

```bash
mvn test        # run the test suite
mvn package     # build the jar
mvn install     # install to the local Maven repository
```
