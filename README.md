# Guide de démarrage — Jeu d’Othello

---
#### **Ligne de commande pour lancer l'archive: java -jar othello.jar**

---
Bienvenue dans notre jeu d’Othello en ligne de commande. Voici quelques explications pour vous aider à naviguer dans le menu et comprendre ce que propose chaque option.

---

## Démarrage du programme

Lorsque vous lancez le jeu, le menu principal apparaît à l’écran :

```
====================================
    BIENVENUE AU JEU D'ORTHELLO    
====================================
1. Humain vs Humain
2. Humain vs IA
3. IA vs IA
0. Quitter
Choisissez une option:
```

---

## Les différentes options

### 1. Humain vs Humain

Deux joueurs humains s’affrontent sur le même ordinateur. Vous jouez chacun votre tour en saisissant vos coups via la console(Ligne et colonne). C’est un mode simple pour s’amuser entre amis.

---

### 2. Humain vs IA

Ici, vous jouez contre une Intelligence Artificielle. Avant de commencer, le jeu vous demande quelques paramètres :

- **Élagage alpha-bêta ?**  
  Répondez `o` (oui) pour activer cette optimisation ou `n` (non) pour la désactiver.  
  Avec l’élagage, l’IA joue plus rapidement.

- **Profondeur de recherche :**  
  Indiquez un nombre entier (par exemple `4`). Plus la profondeur est grande, plus l’IA prend du temps à réfléchir, mais elle joue de manière plus stratégique.

Un conseil : commencez avec une profondeur faible (2 ou 3) pour des parties plus rapides.

---

### 3. IA vs IA

Dans ce mode, deux IA s’affrontent entre elles. C’est intéressant pour observer les stratégies et comparer les effets de l’élagage.

Là encore, le jeu vous demande si vous souhaitez activer l’élagage (`o` ou `n`) et quelle profondeur de recherche utiliser.

---

### 0. Quitter

Choisissez cette option pour quitter le jeu proprement. Le programme vous affichera un message de remerciement avant de se fermer.

---


## Récapitulatif

| Option | Description             | Paramètres supplémentaires       |
|--------|-------------------------|----------------------------------|
| 1      | Humain vs Humain        | Aucun                            |
| 2      | Humain vs IA            | Élagage (o/n), profondeur        |
| 3      | IA vs IA                | Élagage (o/n), profondeur        |
| 0      | Quitter                 | Aucun                            |


