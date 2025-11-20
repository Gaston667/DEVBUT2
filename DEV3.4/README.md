# README – Synchronisation du dossier DEV3.4 avec Git Subtree

Ce dépôt correspond au contenu du dossier DEV3.4 du projet principal DEVBUT2.
La synchronisation entre DEVBUT2 et ce dépôt est réalisée grâce à l’outil Git subtree, qui permet d’exporter un sous-dossier comme un dépôt indépendant sans créer de sous-modules.

Ce fichier documente précisément les commandes nécessaires pour gérer et mettre à jour ce dépôt.

---

## 1. Présentation

L’objectif est le suivant :

- Travailler normalement dans le dépôt principal DEVBUT2.
- Conserver DEV3.4 comme un dossier normal du projet.
- Exporter uniquement ce dossier dans un dépôt séparé (dépôt professeur).
- Ne rien supprimer et ne pas transformer DEV3.4 en sous-module.

La commande git subtree permet d’extraire uniquement le contenu d’un dossier et de le pousser vers un autre dépôt Git.

---

## 2. Configuration initiale

À exécuter dans le dépôt DEVBUT2.

### Ajouter le dépôt du professeur comme remote

    git remote add cpoo <URL_DU_DEPOT_PROFESSEUR>

### Vérifier les remotes

    git remote -v

---

## 3. Exporter le dossier DEV3.4 vers le dépôt professeur

Pour envoyer uniquement le contenu du dossier DEV3.4 vers la branche main du dépôt du professeur :

    git subtree push --prefix=DEV3.4 prof main

---

## 4. Méthode alternative : génération d’un commit subtree

### Générer un commit contenant uniquement DEV3.4

    git subtree split --prefix=DEV3.4 -b tmp-dev34

### Pousser ce commit vers le dépôt professeur

    git push cpoo tmp-dev34:main

### Supprimer la branche temporaire

    git branch -D tmp-dev34

---

## 5. Vérification avant export

Pour vérifier ce que git subtree va exporter depuis DEV3.4 :

    git subtree split --prefix=DEV3.4

---

## 6. Bonnes pratiques

- Ne pas mélanger dans un même commit des modifications dans DEV3.4 et dans d’autres dossiers.
- Toujours vérifier les remotes avant un push :
  
      git remote -v

- Ne jamais initialiser un dépôt Git distinct à l’intérieur de DEV3.4.
- Continuer à travailler normalement dans DEVBUT2.

---

## 7. Résumé rapide des commandes

### Ajouter le remote professeur :

    git remote add prof <URL>

### Vérifier les remotes :

    git remote -v

### Pousser uniquement DEV3.4 vers le dépôt professeur :

    git subtree push --prefix=DEV3.4 prof main

### Vérifier le contenu extrait par subtree :

    git subtree split --prefix=DEV3.4

---
