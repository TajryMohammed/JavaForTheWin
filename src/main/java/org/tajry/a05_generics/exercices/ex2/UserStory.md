# Exercice 2 : “Liste triable générique”

## User Story
En tant qu’utilisateur, je veux pouvoir créer une liste générique qui peut stocker n’importe quel type d’objet comparable et la trier, afin de pouvoir réutiliser la même structure pour différents types de données ordonnables.

## Tâches

1. Créer une classe `ListeTriable<T extends Comparable<T>>` avec :
    - Une liste interne pour stocker les éléments (`ArrayList<T>`).
    - Une méthode `ajouter(T item)` pour ajouter un élément.
    - Une méthode `trier()` qui trie la liste.
    - Une méthode `afficher()` pour afficher tous les éléments.

2. Dans la classe `Main`, tester :
    - Une `ListeTriable<Integer>` avec plusieurs nombres.
    - Une `ListeTriable<String>` avec plusieurs chaînes.
    - Trier les listes et afficher le résultat.