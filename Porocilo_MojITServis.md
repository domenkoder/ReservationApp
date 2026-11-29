# Poročilo o izdelavi mobilne aplikacije Moj IT servis

**Predmet:** Razvoj mobilnih aplikacij  
**Naloga:** Naloga 8 – Rezervacija servisnega termina  
**Tehnologija:** Android SDK, Java, XML Layouts  

---

## 1. Opis aplikacije

Aplikacija **Moj IT servis** je demonstracijska mobilna aplikacija za rezervacijo termina popravila ali pregleda računalniških naprav. Omogoča enostaven in pregleden vnos podatkov v dveh korakih:
1. **Začetni zaslon (`MainActivity`):** Izbira naprave (Računalnik, Telefon ali Tiskalnik) s slikovnimi karticami in kratkimi opisi.
2. **Obrazec za rezervacijo (`RezervacijaActivity`):** Pomični obrazec z vnosnimi polji za kontaktne podatke, opis težave, izbirnikom vrste posega, pogovornima oknoma za izbiro datuma in ure ter potrditvenim dialogom s povzetkom.

---

## 2. Podrobnosti implementacije

### Sklop A: Začetni zaslon in navigacija
- **Eksplicitni Intent:** Klik na posamezno napravo ustvari eksplicitni `Intent`, ki prenese izbrano napravo v `RezervacijaActivity` preko dodatka `EXTRA_DEVICE_TYPE`.
- **Uporabniški vmesnik:** Kartice naprav vsebujejo ustrezne ikone, naslove, opise in desne puščice za navigacijo. Slikovnim elementom so nastavljeni opisi delovanja (`contentDescription`).
- **Prilagojen naslov:** Naslov v zgornji vrstici obrazca dinamično izpiše izbrano napravo (npr. `Rezervacija • Računalnik`).

### Sklop B: Vnosni obrazec in izbirniki
- **Pomično okno (`ScrollView`):** Omogoča nemoteno delovanje in preglede na napravah različnih velikosti zaslonov.
- **Tipkovnice in namigi:**
  - *Ime in priimek:* `inputType="textPersonName|textCapWords"`
  - *E-poštni naslov:* `inputType="textEmailAddress"`
  - *Telefon:* `inputType="phone"`
  - *Opis težave:* `inputType="textMultiLine|textCapSentences|textAutoCorrect"` z večvrstičnim vnosom.
  - Vsa polja vsebujejo ustrezne namige (`hint`) ter privzete podatke.
- **Padajoči seznam (`Spinner`):** Napolnjen iz vira `string-array` (`Diagnostika`, `Popravilo`, `Nadgradnja`, `Drugo`) z uporabo prilagojenega `ArrayAdapter` in poslušalca `OnItemSelectedListener`.

### Sklop C: Datum, ura, način kontakta in validacija
- **Izbirnik datuma in ure:** Ob kliku na polje za datum ali uro se odpre ustrezno tematsko oblikovano pogovorno okno (`DatePickerDialog` oz. `TimePickerDialog`).
- **Način kontakta (`RadioGroup`):** Omogoča izbiro med možnostmi *E-pošta*, *Telefonski klic* in *SMS*. Ob spremembi izbire se prikaže obvestilo `Toast`.
- **Validacija podatkov:** Ob pritisku na gumb *POTRDI REZERVACIJO* aplikacija preveri obvezna vnosna polja in poskrbi, da izbrani datum/ura ne padeta v preteklost.
- **Povzetek rezervacije (`AlertDialog`):** Pri ustreznih podatkih se odpre prilagojeno okno s povzetkom vseh vnesenih parametrov ter gumboma *POTRDI* (prikaže obvestilo o uspešni oddaji in zapre dejavnost) in *PREKLIČI* (ohrani uporabnika na obrazcu).

---

## 3. Odgovori na vprašanja iz učnega lista

### 1. V čem se pri `EditText` razlikujejo vrednosti `inputType="textEmailAddress"`, `"phone"` in `"textMultiLine"`?
- `textEmailAddress` prilagodi tipkovnico z dodanam znako `@` in `.` za lažji vnos e-poštnih naslovov.
- `phone` odpre številčno tipkovnico s telefonskimi znaki (`+`, `*`, `#`).
- `textMultiLine` omogoča vnos več vrstic besedila, pri čemer tipka Enter ustvari novo vrstico namesto preklopa na naslednje polje.

### 2. Kakšna je naloga razredov `ArrayAdapter` in `Spinner` ter metode `onItemSelected()`?
- `Spinner` je UI gradnik (padajoči seznam) za izbiro ene vrednosti iz nabora možnosti.
- `ArrayAdapter` deluje kot most med podatkovnim virom (npr. tabelo v `strings.xml`) in prikazom v gradniku `Spinner`.
- `onItemSelected()` je klicna metoda poslušalca `OnItemSelectedListener`, ki se izvede ob uporabnikovi izbiri posameznega elementa.

### 3. Zakaj uporabimo `RadioGroup`, če ponujamo tri medsebojno izključujoče možnosti?
`RadioGroup` omogoča samodejno medsebojno izključevanje (*mutual exclusion*) med vsemi gumbi `RadioButton` znotraj skupine. S tem je zagotovljeno, da je v vsakem trenutku lahko izbrana natanko ena možnost.

### 4. Kakšna je razlika med `AlertDialog` in `DatePickerDialog` oziroma `TimePickerDialog`?
- `AlertDialog` je splošno pogovorno okno za prikaz obvestil ali potrditvenih vprašanj z naborom gumbov (npr. POTRDI/PREKLIČI).
- `DatePickerDialog` in `TimePickerDialog` sta namensko prilagojeni pogovorni okni z grafičnim koledarjem oziroma uro za hiter in natančen vnos časovnih parametrov.

### 5. Kako s pomočjo `Intent` in `putExtra` prenesemo izbrano napravo v drugo dejavnost?
V dejavnosti `MainActivity` ustvarimo eksplicitni `Intent` (npr. `new Intent(this, RezervacijaActivity.class)`), z metodo `intent.putExtra("EXTRA_DEVICE_TYPE", deviceName)` dodamo niz z imenom naprave ter zaženemo novo dejavnost s `startActivity(intent)`. V `RezervacijaActivity` podatek preberemo z `getIntent().getStringExtra(...)`.

### 6. Kdaj se v aplikaciji izvede potrditvena in kdaj preklicna veja dialoga?
- **Potrditvena veja (`POTRDI`):** Izvede se ob kliku na gumb *POTRDI* v dialogu s povzetkom. Prikaže obvestilo `Toast` o uspešni oddaji rezervacije in zapre dejavnost z `finish()`.
- **Preklicna veja (`PREKLIČI`):** Izvede se ob kliku na gumb *PREKLIČI* ali ob zaprtju dialoga, kar zapre pogovorno okno in obdrži uporabnika na obrazcu za morebitne spremembe.

---

## 4. Struktura datotek v projektu

```
app/src/main/
├── java/com/domenkoder/reservationapp/
│   ├── MainActivity.java
│   └── RezervacijaActivity.java
└── res/
    ├── drawable/
    │   ├── bg_button_primary.xml
    │   ├── bg_card_info.xml
    │   ├── bg_card_white.xml
    │   ├── bg_icon_bubble.xml
    │   ├── bg_input_field.xml
    │   ├── bg_spinner_dropdown.xml
    │   ├── ic_arrow_back.xml
    │   ├── ic_calendar.xml
    │   ├── ic_chevron_down.xml
    │   ├── ic_chevron_right.xml
    │   ├── ic_clock.xml
    │   ├── ic_computer.xml
    │   ├── ic_phone.xml
    │   └── ic_printer.xml
    ├── layout/
    │   ├── activity_main.xml
    │   ├── activity_rezervacija.xml
    │   ├── dialog_summary.xml
    │   ├── spinner_dropdown_item.xml
    │   └── spinner_item.xml
    └── values/
        ├── colors.xml
        ├── strings.xml
        └── themes.xml
```
