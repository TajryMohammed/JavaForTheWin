# Exercice 1 : “Boîte magique”

## User Story
En tant qu’utilisateur, je veux pouvoir stocker n’importe quel type d’objet dans une boîte et le récupérer ensuite, afin de pouvoir réutiliser la même boîte pour différents types de données sans créer de nouvelles classes pour chaque type.

## Tâches

1. Créer une classe `Boite<T>` générique avec :
    - Une propriété privée `contenu` de type `T`.
    - Une méthode `mettre(T item)` pour mettre un objet dans la boîte.
    - Une méthode `prendre()` pour récupérer l’objet de la boîte.

2. Dans la classe `Main`, tester votre boîte :
    - Créer une `Boite<String>` et y mettre une chaîne de caractères.
    - Créer une `Boite<Integer>` et y mettre un entier.
    - Afficher les contenus des boîtes.