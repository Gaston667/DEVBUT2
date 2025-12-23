#!/bin/bash
# ==============================================================
#  autoGit.sh : Script d'automatisation avancée des commandes Git
# ==============================================================
#  Auteur : Diallo Algassimou
#  Description :
#    Ce script fournit un ensemble d'outils pour faciliter
#    l'utilisation quotidienne de Git :
#      - Commit + Push
#      - Pull
#      - Status
#      - Gestion des remotes
#      - Synchronisation intelligente entre deux dépôts
#      - Synchronisation complète (branches + tags)
#      - Détection automatique des remotes
#      - Gestion des dépôts miroirs
#      - Gestion interactive en cas de divergence
#      - Migration complète d'un dépôt à un autre
#      - Menu interactif
# ==============================================================


###############################################################
#                      VARIABLES GLOBALES                    #
###############################################################

# Compteurs utilisés pour le résumé final de synchronisation
SYNC_OK=0
SYNC_SKIP=0
SYNC_CONFLICT=0


###############################################################
#                  FONCTIONS UTILITAIRES GIT                 #
###############################################################

# Vérifie que le dossier donné est bien un dépôt Git
function verif() {
    local dir="${1:-$PWD}"
    if [ ! -d "$dir/.git" ]; then
        echo "Erreur : '$dir' n'est pas un dépôt Git valide."
        exit 1
    fi
}

# Change le répertoire courant pour se placer dans un dépôt Git
function se_placer_dans_repertoire() {
    if [[ -z "$REPO_DIR" ]]; then
        if [ -d "$CURRENT_DIR/.git" ]; then
            echo "Déjà dans un dépôt Git : $CURRENT_DIR"
        else
            echo "Erreur : spécifiez un dossier Git."
            exit 1
        fi
    else
        verif "$REPO_DIR"
        echo "Déplacement dans : $REPO_DIR"
        cd "$REPO_DIR" || { echo "Erreur : impossible d'accéder au dossier."; exit 1; }
    fi
}

# Détection automatique des remotes "origin" et "github"
function detect_remotes() {
    if git remote | grep -q "^origin$" && git remote | grep -q "^github$"; then
        REMOTE1="origin"
        REMOTE2="github"
    else
        echo "Erreur : les remotes 'origin' et 'github' ne sont pas configurés."
        exit 1
    fi
}

# Détecte si un dépôt distant est un miroir (push impossible)
function is_mirror() {
    local REMOTE="$1"
    git push --dry-run "$REMOTE" &>/dev/null
    [[ $? -ne 0 ]]
}

# Gestion interactive lorsqu'une divergence Git est détectée
function handle_divergence() {
    local BRANCH="$1"

    echo "Divergence détectée sur la branche '$BRANCH'."
    echo "1) Merge"
    echo "2) Rebase"
    echo "3) Annuler"
    read -p "Choix : " CHOICE

    case "$CHOICE" in
        1) git merge ;;
        2) git rebase ;;
        *) echo "Opération annulée."; exit 1 ;;
    esac
}

# Synchronisation des tags vers un remote donné
function sync_tags() {
    local REMOTE="$1"
    echo "Synchronisation des tags vers '$REMOTE'..."
    git push "$REMOTE" --tags
}

# Résumé final après synchronisation complète
function sync_summary() {
    echo ""
    echo "==================== RÉSUMÉ ===================="
    echo "Branches synchronisées : $SYNC_OK"
    echo "Branches ignorées     : $SYNC_SKIP"
    echo "Conflits détectés     : $SYNC_CONFLICT"
    echo "================================================"
}


###############################################################
#                 GESTION DES DÉPÔTS DISTANTS                #
###############################################################

# Affiche la liste des remotes configurés
function list_remotes() {
    se_placer_dans_repertoire
    echo ""
    echo "Remotes configurés :"
    git remote -v
}

# Ajoute un dépôt distant (remote)
function add_remote() {
    se_placer_dans_repertoire
    local REMOTE_NAME="$2"
    local REMOTE_URL="$3"

    if [[ -z "$REMOTE_NAME" || -z "$REMOTE_URL" ]]; then
        echo "Usage : g ra <nom_remote> <url_remote>"
        exit 1
    fi

    if git remote | grep -q "^$REMOTE_NAME$"; then
        echo "Erreur : le remote '$REMOTE_NAME' existe déjà."
        exit 1
    fi

    git remote add "$REMOTE_NAME" "$REMOTE_URL"
    echo "Remote ajouté : $REMOTE_NAME"
}

# Supprime un dépôt distant (remote)
function remove_remote() {
    se_placer_dans_repertoire
    local REMOTE_NAME="$2"

    if [[ -z "$REMOTE_NAME" ]]; then
        echo "Usage : g rr <nom_remote>"
        exit 1
    fi

    if ! git remote | grep -q "^$REMOTE_NAME$"; then
        echo "Erreur : le remote '$REMOTE_NAME' n'existe pas."
        exit 1
    fi

    git remote remove "$REMOTE_NAME"
    echo "Remote supprimé : $REMOTE_NAME"
}


###############################################################
#                  SYNCHRONISATION INTELLIGENTE              #
###############################################################

# Synchronise automatiquement deux dépôts pour la branche courante
function sync_auto() {
    se_placer_dans_repertoire
    local REMOTE1="${2:-}"
    local REMOTE2="${3:-}"

    # Détection automatique si aucun remote fourni
    [[ -z "$REMOTE1" || -z "$REMOTE2" ]] && detect_remotes

    local BRANCH="$(git symbolic-ref --short HEAD)"

    git fetch "$REMOTE1"
    git fetch "$REMOTE2"

    local COUNT=$(git rev-list --left-right --count "$REMOTE1/$BRANCH...$REMOTE2/$BRANCH")
    local AHEAD=$(echo "$COUNT" | awk '{print $1}')
    local BEHIND=$(echo "$COUNT" | awk '{print $2}')

    # REMOTE1 en avance → copie vers REMOTE2
    if [[ "$AHEAD" -gt 0 && "$BEHIND" -eq 0 ]]; then
        if ! is_mirror "$REMOTE2"; then
            git push "$REMOTE2" "$BRANCH"
        else
            echo "Erreur : '$REMOTE2' est un dépôt miroir."
            exit 1
        fi

    # REMOTE2 en avance → copie vers REMOTE1
    elif [[ "$BEHIND" -gt 0 && "$AHEAD" -eq 0 ]]; then
        if ! is_mirror "$REMOTE1"; then
            git push "$REMOTE1" "$BRANCH"
        else
            echo "Erreur : '$REMOTE1' est un dépôt miroir."
            exit 1
        fi

    # Aucun changement
    elif [[ "$AHEAD" -eq 0 && "$BEHIND" -eq 0 ]]; then
        echo "Les deux dépôts sont déjà synchronisés."

    # Divergence détectée
    else
        ((SYNC_CONFLICT++))
        handle_divergence "$BRANCH"
    fi
}

# Synchronisation complète de toutes les branches + tags
function sync_all_auto() {
    se_placer_dans_repertoire
    local REMOTE1="${2:-}"
    local REMOTE2="${3:-}"

    [[ -z "$REMOTE1" || -z "$REMOTE2" ]] && detect_remotes

    git fetch "$REMOTE1"
    git fetch "$REMOTE2"

    for BRANCH in $(git for-each-ref --format='%(refname:short)' refs/heads/); do
        echo ""
        echo "Branche : $BRANCH"

        # Vérifie que la branche existe bien sur chaque remote
        if ! git show-ref --verify --quiet "refs/remotes/$REMOTE1/$BRANCH" || \
           ! git show-ref --verify --quiet "refs/remotes/$REMOTE2/$BRANCH"; then
            echo "Branche absente sur un remote. Ignorée."
            ((SYNC_SKIP++))
            continue
        fi

        # Comparaison des commits
        COUNT=$(git rev-list --left-right --count "$REMOTE1/$BRANCH...$REMOTE2/$BRANCH")
        AHEAD=$(echo "$COUNT" | awk '{print $1}')
        BEHIND=$(echo "$COUNT" | awk '{print $2}')

        if [[ "$AHEAD" -gt 0 && "$BEHIND" -eq 0 ]]; then
            if ! is_mirror "$REMOTE2"; then
                git push "$REMOTE2" "$BRANCH"
                ((SYNC_OK++))
            fi

        elif [[ "$BEHIND" -gt 0 && "$AHEAD" -eq 0 ]]; then
            if ! is_mirror "$REMOTE1"; then
                git push "$REMOTE1" "$BRANCH"
                ((SYNC_OK++))
            fi

        elif [[ "$AHEAD" -eq 0 && "$BEHIND" -eq 0 ]]; then
            echo "Déjà synchronisée."
            ((SYNC_OK++))

        else
            echo "Conflit détecté."
            ((SYNC_CONFLICT++))
            handle_divergence "$BRANCH"
        fi
    done

    # Synchronisation des tags
    sync_tags "$REMOTE1"
    sync_tags "$REMOTE2"

    # Affichage du résumé final
    sync_summary
}


###############################################################
#                        MIGRATION GIT                       #
###############################################################

function migrate_repo() {
    local SRC="$2"
    local DST="$3"

    if [[ -z "$SRC" || -z "$DST" ]]; then
        echo "Usage : g migrate <source_url> <destination_url>"
        exit 1
    fi

    TMP="/tmp/autogit_migrate_$$"

    git clone --mirror "$SRC" "$TMP" || exit 1
    cd "$TMP" || exit 1
    git push --mirror "$DST"

    cd /
    rm -rf "$TMP"

    echo "Migration effectuée avec succès."
}


###############################################################
#                       MENU INTERACTIF                       #
###############################################################

function show_menu() {
    echo ""
    echo "=========== autoGit MENU ==========="
    echo "1) Commit + Push"
    echo "2) Pull"
    echo "3) Synchronisation automatique"
    echo "4) Synchronisation complète"
    echo "5) Ajouter un remote"
    echo "6) Supprimer un remote"
    echo "7) Lister les remotes"
    echo "8) Migration forge → GitHub"
    echo "9) Quitter"
    echo "===================================="

    read -p "Choix : " CHOICE

    case "$CHOICE" in
        1) commit_push ;;
        2) pull ;;
        3) sync_auto ;;
        4) sync_all_auto ;;
        5) read -p "Nom : " R; read -p "URL : " U; add_remote "" "$R" "$U" ;;
        6) read -p "Nom : " R; remove_remote "" "$R" ;;
        7) list_remotes ;;
        8) read -p "Source : " S; read -p "Destination : " D; migrate_repo "" "$S" "$D" ;;
        9) exit 0 ;;
        *) echo "Choix invalide." ;;
    esac
}


###############################################################
#                 COMMANDES GIT SIMPLIFIÉES                  #
###############################################################

function commit_push() {
    se_placer_dans_repertoire

    if [[ -z "$COMMIT_MSG" ]]; then
        echo "Erreur : message de commit requis."
        exit 1
    fi

    git add .
    git commit -m "$COMMIT_MSG"
    local PUSH_SPEC
    if [[ -n "$REPO_DIR" ]]; then
        PUSH_SPEC="$4"
    else
        PUSH_SPEC="$3"
    fi
    if [[ -z "$PUSH_SPEC" ]]; then
        git push origin HEAD
    elif [[ "$PUSH_SPEC" == "both" ]]; then
        git push origin HEAD
        git push github HEAD
    else
        git push "$PUSH_SPEC" HEAD
    fi
}

function pull() {
    se_placer_dans_repertoire
    git pull
}

function git_status() {
    se_placer_dans_repertoire
    git status
}


###############################################################
#                        AIDE DU SCRIPT                       #
###############################################################

function show_help() {
    echo ""
    echo "Usage : $0 <option> [dossier_git] [arguments...]"
    echo ""
    echo "Options disponibles :"
    echo "  cp            Commit + Push "
    echo "  u             Pull"
    echo "  s             Status"
    echo "  ra            Ajouter un remote"
    echo "  rr            Suprimer un remote"
    echo "  rl            Lister les remotes"
    echo "  syncauto      Synchronisation automatique"
    echo "  syncallauto   Synchronisation complète"
    echo "  migrate       Migrer un dépôt complet"
    echo "  menu          Menu interactif"
    echo ""
    exit 0
}


### === Fonction : Activer le stockage permanent du mot de passe Git === ###
function enable_credentials() {

    echo "Activation du stockage permanent des identifiants Git..."

    # Active le stockage des credentials dans un fichier local
    git config --global credential.helper store

    # Récupération du fichier utilisé
    local CFILE
    CFILE=$(git config --global --get credential.helper | grep store >/dev/null && echo "$HOME/.git-credentials")

    echo "Configuration mise en place."
    echo "Fichier d'identifiants utilisé : $CFILE"

    # Création du fichier s'il n'existe pas
    if [ ! -f "$CFILE" ]; then
        touch "$CFILE"
        echo "Fichier créé : $CFILE"
        echo "Il sera automatiquement rempli lors de votre prochain push (user + token)."
    fi

    echo "Lors de votre prochain 'git push', Git enregistrera automatiquement votre identifiant et votre token."
}




###############################################################
#                        TRAITEMENT ARGS                      #
###############################################################

OPTION="$1"
CURRENT_DIR=$(pwd)

if [[ -n "$2" && -d "$2/.git" ]]; then
    REPO_DIR="$2"
    COMMIT_MSG="$3"
else
    COMMIT_MSG="$2"
fi

[[ "$OPTION" == "h" || "$OPTION" == "help" ]] && show_help


###############################################################
#                       ROUTEUR DE COMMANDES                  #
###############################################################

case "$OPTION" in
    cp) commit_push "$@" ;;
    u) pull ;;
    s) git_status ;;
    ra) add_remote "$@" ;;
    rr) remove_remote "$@" ;;
    rl) list_remotes ;;
    syncauto) sync_auto "$@" ;;
    syncallauto) sync_all_auto "$@" ;;
    migrate) migrate_repo "$@" ;;
    credential) enable_credentials ;;
    menu) show_menu ;;
    h|help) show_help ;;
    *)
        echo "Option inconnue : '$OPTION'"
        exit 1
        ;;
esac
