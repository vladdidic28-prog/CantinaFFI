# Cantina FFI - Lucrarea de laborator nr. 4 (JAVA, USM)

Standul propriu: clase abstracte, interfete si polimorfism.
Stand: **Ceainaria Frunza** (ceaiuri calde si reci, patiserie, gustari sarate), continuarea lucrarii nr. 3.
Parametri: `N = 7` -> procent fix **7%**, prag **130 lei** (reducere 15 lei), top **4** produse
(`src/lab4/ParametriLab4.java`; N ramane in `src/lab3/Parametri.java`).

Starea finala a lucrarii nr. 3 este marcata cu eticheta Git `lab3-final`.

## Rulare (JDK 17+)
```
bash run.sh lab4.Lab4E1Demo   # Etapa 1: Produs si Bautura abstracte, categorie()
bash run.sh lab4.Lab4E2Demo   # Etapa 2: interfetele Perisabil si PreparatLaComanda
bash run.sh lab4.Lab4E3Demo   # Etapa 3: Catalog polimorf, valoarea stocului, CeaiVrac
bash run.sh lab4.Lab4E4Demo   # Etapa 4: Comparable, Comparator, top(k, criteriu)
bash run.sh lab4.Lab4E5Demo   # Etapa 5: regulile de reducere interschimbabile
bash run.sh lab4.ZiLaStand    # Etapa 6: o zi la stand, versiunea 2
bash run.sh lab3.Etapa4Demo   # demonstratiile lab3 se compileaza si ruleaza in continuare
```
Sau manual: `javac -encoding UTF-8 -d out src/lab3/*.java src/lab4/*.java && java -cp out lab4.ZiLaStand`.

## Structura
- `lab3`: `Produs` (abstracta, `Comparable<Produs>`) -> `Bautura` (abstracta) -> `BauturaCalda` / `BauturaRece`;
  `Produs` -> `Patiserie`, `Gustare`, `MeniuCombo`; `Comanda`, `LinieComanda`, `Bon`, `Meniu`
- `lab4`: interfetele `Perisabil`, `PreparatLaComanda`, `RegulaReducere`; `Catalog`, `Comparatori`,
  `ReducereProcentFix`, `ReducerePestePrag`, `RegulaPerecheCeai`, `CeaiVrac`, `ZiLaStand`, `ParametriLab4`
- `docs/diagrama_clase_lab4_*.png` - diagramele de clase; `docs/output/` - rezultatele rularilor;
  `docs/verificare/` - fisierul care arata ca `new Produs(...)` nu se compileaza
