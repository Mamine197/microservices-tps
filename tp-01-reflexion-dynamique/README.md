# TP 1 : Programmation dynamique par réflexion dans une architecture Microservices

## Compilation et exécution

```bash
javac -d out src/dao/*.java src/metier/*.java src/presentation/*.java
java -cp out presentation.Presentation2
```

## Sortie attendue

```text
[CONTAINER] DAO instancié : dao.DaoImpl
[CONTAINER] Métier instancié : metier.MetierImpl
[DAO] Récupération de la valeur depuis la source de données...
[METIER] Calcul effectué. Résultat : 200.0
Résultats = 200.0
```
