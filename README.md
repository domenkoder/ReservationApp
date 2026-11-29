# Moj IT servis – Rezervacija servisnega termina

Aplikacija **Moj IT servis** je mobilna aplikacija v ogrodju Android, namenjena naročanju računalniških naprav na servis ali pregled. Uporabniku omogoča enostaven vnos podatkov, izbiro vrste posega, določitev datuma ter uro obiska in potrditev zahtevka.

---

## Pregled aplikacije

Aplikacija sestoji iz dveh glavnih zaslonov:

1. **Izbira napravo (`MainActivity`)**
   - Začetni zaslon z izbiro naprave (Računalnik, Telefon, Tiskalnik).
   - Sodoben uporabniški vmesnik s slikovnimi karticami, ikonami in kratkimi opisi posameznih storitev.
   - Navigacija preko eksplicitnega `Intent`-a s prenosom izbrane naprave na naslednji zaslon.

2. **Obrazec za rezervacijo (`RezervacijaActivity`)**
   - Pomični obrazec (`ScrollView`) za vnos kontaktnih podatkov.
   - Vnosna polja z ustreznimi zaslonskimi tipkovnicami za ime, e-poštni naslov, telefonsko številko ter večvrstični opis težave.
   - Padajoči seznam (`Spinner`) za izbiro vrste posega (*Diagnostika*, *Popravilo*, *Nadgradnja*, *Drugo*).
   - Interaktivna izbirnika datuma (`DatePickerDialog`) in ure (`TimePickerDialog`).
   - Izbira želenega načina kontakta (*E-pošta*, *Telefonski klic*, *SMS*).
   - Validacija podatkov ter potrditveno pogovorno okno (`AlertDialog`) s povzetkom rezervacije.

---

## Tehnologije in struktura

- **Jezik:** Java
- **Orodja:** Android SDK, Material3 Design Components
- **UI gradniki:** `ScrollView`, `Spinner`, `RadioGroup`, `DatePickerDialog`, `TimePickerDialog`, `AlertDialog`

### Struktura projekta

```
app/src/main/
├── java/com/domenkoder/reservationapp/
│   ├── MainActivity.java
│   └── RezervacijaActivity.java
└── res/
    ├── drawable/          # Vektorske ikone in prilagojene oblike gradnikov
    ├── layout/            # Datoteke postavitev zaslonov in prilagojenih elementov
    └── values/            # Barvne palete, tematske nastavitve in nizi besedil
```
