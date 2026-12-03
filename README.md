# Donjon

Mini-RPG en console, fil rouge des TD du cours **Outils pour le cycle de vie du logiciel** (ING1, UPEC).

Ce repo est votre point de départ. Vous allez le faire grandir séance après séance : Git, puis Maven, puis l'intégration continue.

## Démarrer

1. En haut de cette page : **Use this template → Create a new repository**, sur votre compte GitHub.
2. Dans votre nouveau repo : **Code → Codespaces → Create codespace on main**.
3. Attendez la fin de l'installation, puis vérifiez dans le terminal :

```bash
java -version   # 25
mvn -v          # 3.9.x
git --version
```

Pensez à arrêter votre Codespace en fin de séance (menu Codespaces → Stop) : le quota gratuit est compté en heures.

En local, sans Codespaces : VS Code + Docker + extension Dev Containers, puis « Reopen in Container ».

## Les règles du jeu

Un héros traverse trois salles et combat un monstre par salle, au tour par tour. Il gagne s'il bat le dragon.

| | PV | Force | Butin |
|---|---|---|---|
| Héros | 100 (maximum 100) | 20 | commence avec un Bâton (+0), 0 or, 0 potion |
| Gobelin | pvBase × 1 | 5 | 10 or + 1 potion |
| Orc | pvBase × 2 | 10 | 25 or + l'Épée (+5) |
| Dragon | pvBase × 5 | 15 | 100 or |

`pvBase` dépend de la difficulté : 20 en facile, 80 en difficile.

- **Tour du héros** : attaquer ou boire une potion.
- **Attaque** : on lance un dé à 20 faces. Sur 20, coup critique : dégâts = force × 2 + bonus d'arme. Sinon : force + bonus d'arme.
- **Riposte** : si le monstre survit, il inflige sa force au héros.
- **PV** : jamais sous 0 ; à 0, on est mort. Attaquer un monstre mort lève une `MonstreMortException` ; des dégâts négatifs lèvent une `IllegalArgumentException`.
- **Potion** : +50 PV sans dépasser 100, prend le tour, sans effet sur un héros mort. 3 potions maximum : la suivante est perdue. Un soin de 0 ou moins lève une `IllegalArgumentException`.
- **Score** : or + PV restants, +100 en cas de victoire.

## Ce que vous allez construire

| Séance | Ce que votre Donjon gagne |
|---|---|
| 1A · Git en local | Vos premiers commits : compléter `Hero` et `Monstre`, un commit par étape |
| 2A · Git à plusieurs | En binôme, une branche par fonctionnalité : armes, potions, combat avec le dé ; fusion par pull request |
| 3A · Maven | Un `pom.xml` en Java 25, une dépendance, un jar jouable avec `java -jar` |
| 4A · Maven avancé | Trois modules (console, moteur, sauvegarde), des profils facile et difficile |
| 6A · Intégration continue | Un workflow GitHub Actions qui lance `mvn verify` à chaque push |

Au 5A, vous écrirez des tests sur votre projet Sirius.

## Ce qu'il y a déjà

```
src/main/java/fr/upec/donjon/
├── Hero.java      100 PV, force 20, de l'or ; prendreDegats, estVivant
└── Monstre.java   gobelin, orc, dragon
```

Pas encore de build : on compile à la main jusqu'au 3A.

```bash
javac -d out $(find src -name '*.java')
```
