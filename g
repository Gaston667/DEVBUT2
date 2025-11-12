#!/bin/bash
#
# ==============================================================
#  autoGit.sh : Script d'automatisation des commandes Git
# ==============================================================
#
#  Auteur : Diallo Algassimou
#  Description :
#    Ce script facilite l’utilisation courante de Git :
#      - git add, commit et push
#      - git pull
#      - git status
#
#  Usage :
#    ./autoGit.sh <option> [<dossier_git>] "<message_commit>"
#
#  Exemple :
#    ./autoGit.sh cp "Ajout du nouveau script"
#    ./autoGit.sh cp /chemin/vers/depot "Correction de bugs"
#    ./autoGit.sh u
#    ./autoGit.sh s
#
# ==============================================================


### === Fonction : Vérifie si le répertoire est un dépôt Git === ###
function verif() {
    local dir="${1:-$PWD}"

    if [ ! -d "$dir/.git" ]; then
        echo "Erreur : '$dir' n'est pas un dépôt Git valide."
        exit 1
    fi
}


### === Fonction : Se placer dans le répertoire du dépôt === ###
function se_placer_dans_repertoire() {
    # Si aucun répertoire n'est fourni, on suppose qu'on est déjà dans un dépôt Git
    if [[ -z "$REPO_DIR" ]]; then
        if [ -d "$CURRENT_DIR/.git" ]; then
            echo "Vous êtes déjà dans la racine du dépôt Git : $CURRENT_DIR"
        else
            echo "Erreur : Vous devez spécifier un répertoire Git valide."
            exit 1
        fi
    else
        verif "$REPO_DIR"
        echo "Déplacement dans le répertoire Git : $REPO_DIR"
        cd "$REPO_DIR" || { echo "Erreur : Répertoire inexistant ou inaccessible."; exit 1; }
    fi
}


### === Fonction : Afficher l’aide === ###
function show_help() {
    echo ""
    echo "=================== AIDE DU SCRIPT autoGit.sh ==================="
    echo ""
    echo "Usage :"
    echo "  $0 <option> [<dossier_git>] \"<message_commit>\""
    echo ""
    echo "Options disponibles :"
    echo "  cp   -> git add . && git commit -m 'message' && git push"
    echo "  u    -> git pull (récupère les dernières modifications)"
    echo "  s    -> git status (affiche l'état du dépôt)"
    echo "  h    -> affiche cette aide"
    echo ""
    echo "Exemples :"
    echo "  $0 cp \"Ajout du module de connexion\""
    echo "  $0 cp /home/user/projet \"Correction d’un bug\""
    echo "  $0 u"
    echo "  $0 s"
    echo ""
    echo "Pour rendre le script utilisable globalement :"
    echo "  chmod +x $0"
    echo "  sudo mv $0 /usr/local/bin/g"
    echo "Ensuite, utilisez simplement : g cp \"Mon commit\""
    echo ""
    echo "==============================================================="
    exit 0
}


### === Fonction : Effectuer un commit et push === ###
function commit_push() {
    se_placer_dans_repertoire

    if [[ -z "$COMMIT_MSG" ]]; then
        echo "Erreur : Vous devez spécifier un message de commit."
        exit 1
    fi

    echo ""
    echo "------------------------------------------------------------"
    echo "Étape 1 : Ajout des modifications avec 'git add .'"
    git add .
    echo "------------------------------------------------------------"

    echo "Étape 2 : Création du commit avec le message : \"$COMMIT_MSG\""
    git commit -m "$COMMIT_MSG"
    echo "------------------------------------------------------------"

    echo "Étape 3 : Envoi des modifications vers le dépôt distant (git push)"
    git push
    echo "------------------------------------------------------------"
    echo "Commit et push effectués avec succès."
    echo ""
}


### === Fonction : Récupérer les dernières modifications (pull) === ###
function pull() {
    se_placer_dans_repertoire

    echo ""
    echo "Récupération des dernières modifications depuis le dépôt distant..."
    git pull
    echo "------------------------------------------------------------"
    echo "Mise à jour locale terminée."
    echo ""
}


### === Fonction : Afficher l'état du dépôt Git === ###
function git_status() {
    se_placer_dans_repertoire

    echo ""
    echo "État actuel du dépôt Git :"
    echo "------------------------------------------------------------"
    git status
    echo "------------------------------------------------------------"
    echo ""
}


### === Gestion des arguments === ###
OPTION="$1"
CURRENT_DIR=$(pwd)

# Déterminer les variables selon le nombre d’arguments
if [[ $# -gt 2 ]]; then
    REPO_DIR="$2"
    COMMIT_MSG="$3"
elif [[ $# -le 2 ]]; then
    COMMIT_MSG="$2"
fi

# Vérification de l’option d’aide
if [[ "$OPTION" == "h" || "$OPTION" == "help" ]]; then
    show_help
fi


### === Exécution selon l’option choisie === ###
case "$OPTION" in
    cp)
        commit_push
        ;;
    u)
        pull
        ;;
    s)
        git_status
        ;;
    *)
        echo "Option inconnue : '$OPTION'"
        echo "Utilisez 'h' ou 'help' pour afficher l’aide."
        exit 1
        ;;
esac
