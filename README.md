# Verkefni 4

Verkefnið er byggt á verkefni 3 (Ferðaplan) og er útfærsla á kvikmyndahúskerfi þar sem notandi getur skoðað kvikmyndir, pantað miða og bætt við nýjum kvikmyndum.

Forritið er byggt með Java 25, JavaFX 25.0.1 og verkefnisstjórnunartólinu Maven.

## Uppbygging verkefnis

```
is.vidmot
├── KvikmyndahusApp.java
├── controller/
│   ├── AdalController.java
│   ├── FerdController.java
│   ├── PantunDialogController.java
│   ├── EydaDialogController.java
│   └── NyKvikmyndDialogController.java
├── switcher/
│   ├── View.java
│   └── ViewSwitcher.java
is.vinnsla
├── Kvikmynd.java
└── Pantun.java
```

## Fyrir keyrslu

Gangið úr skugga að þið eruð með fyrrnefnd forritunarsöfn

- Java 25
- JavaFX 25.0.1
- Maven

## Keyrsla

```
mvn javafx:run
```

E�a í IntelliJ: opnið Maven panel hægra megin, farið í Plugins og tvísmellið á javafx:run.

Ef villa kemur upp, prófið að eyða target möppunni og reyna aftur.
