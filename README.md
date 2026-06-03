# Ispit – Nadogradnja postojeće Cookie Clicker aplikacije

U priloženom projektu već su implementirani:

- Početni ekran (Start Screen)
- Credits ekran
- Ekran igre (Game Screen)
- Osnovna logika Cookie Clicker aplikacije

Vaš zadatak je da postojeću aplikaciju nadogradite i implementirate sljedeće funkcionalnosti.

---

## 1. Navigacija

Potrebno je implementirati navigaciju između svih ekrana aplikacije.

Korisnik mora imati mogućnost da:

- Sa početnog ekrana pokrene igru.
- Sa početnog ekrana otvori Credits ekran.
- Vrati se na prethodni ekran kada je to potrebno.

---

## 2. Očuvanje stanja aplikacije

Prilikom promjene orijentacije uređaja (rotacije ekrana):

- Broj kolačića mora ostati sačuvan.
- Broj kupljenih nadogradnji mora ostati sačuvan.
- Cijene nadogradnji moraju ostati sačuvane.

Napredak igrača ne smije biti izgubljen nakon rotacije uređaja.

---

## 3. Baza podataka

Potrebno je koristiti lokalnu bazu podataka.

Za svaki rezultat potrebno je sačuvati:

- Score (ukupan broj osvojenih kolačića).

Zahtjevi:

- Rezultati moraju ostati sačuvani nakon zatvaranja aplikacije.
- Potrebno je omogućiti pregled sačuvanih rezultata unutar aplikacije.

---

## 4. Prilagodljiv korisnički interfejs

Aplikacija mora biti prilagodljiva različitim veličinama ekrana.

### Telefon

- Elementi mogu biti raspoređeni vertikalno.

### Tablet

- Potrebno je efikasnije iskoristiti prostor ekrana.
- Dio sa igrom i dio sa nadogradnjama trebaju biti prikazani jedan pored drugog kada je to moguće.

---

## 5. Organizacija projekta

Kod mora biti organizovan u više datoteka i logički raspoređen po paketima.

Primjer organizacije:

```text
com.example.cookieclicker
│
├── MainActivity.kt
│
├── screens
│   ├── StartScreen.kt
│   ├── CreditsScreen.kt
│   └── CookieGameScreen.kt
│
├── components
│   └── UpgradeItem.kt
│
├── data
│   └── (baza podataka)
│
└── ui.theme
```

Nije dozvoljeno držati kompletnu logiku aplikacije u jednoj datoteci.

---

## Bodovanje

Ocjenjivat će se:

- Ispravnost implementacije navigacije.
- Očuvanje stanja aplikacije.
- Implementacija baze podataka.
- Prilagodljivost različitim veličinama ekrana.
- Organizacija projekta.
- Kvalitet i čitljivost koda.
