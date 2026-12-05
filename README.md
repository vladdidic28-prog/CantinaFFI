# Cantina FFI - Lucrarea de laborator nr. 3 (JAVA, USM)

Stand: **Ceainaria Frunza** (ceaiuri calde si reci, patiserie, gustari sarate).
Parametri: `N = 7` -> minim produse **7**, reducere combo **11%**, cadou la fiecare al **6**-lea bon
(se schimba in `src/lab3/Parametri.java`).

## Rulare
```
bash run.sh Etapa2Demo   # id automat, validare, equals
bash run.sh Etapa3Demo   # ierarhia de clase, pret de baza vs pret final
bash run.sh Etapa4Demo   # Comanda (compozitie), stoc, BigDecimal, experiment
bash run.sh Etapa5Demo   # Bon, cadou, regula proprie
bash run.sh Etapa6Demo   # agregare (Meniu) si MeniuCombo
bash run.sh ZiLaStand    # Etapa 7: o zi la stand
```
Sau manual: `javac -encoding UTF-8 -d out src/lab3/*.java && java -cp out lab3.ZiLaStand` (JDK 17+).
Textele afisate sunt fara diacritice, ca sa arate corect in orice consola.

## Structura
- `Produs` -> `Bautura` -> `BauturaCalda` / `BauturaRece`; `Produs` -> `Patiserie`; `Produs` -> `Gustare`; `Produs` -> `MeniuCombo`
- `Comanda` contine `LinieComanda` (compozitie); `Bon` refera `Comanda` (agregare); `Meniu` refera `Produs` (agregare)
- `docs/diagrama_clase.png` - diagrama de clase; `docs/output/` - rezultatele rularilor
