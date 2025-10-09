
JAVAC = javac
JAVA  = java

SRC   = src
BIN   = build
MAIN  = factoriel
PKG_PATH = Récursivité/Appels/src# chemin dossier (avec /)
MAIN_PKG = Récursivité.Appels.src# nom du package Java (avec .)

arg = $1


# --- Cible principale : exécuter le programme ---
run: $(BIN)/$(PKG_PATH)/$(MAIN).class
	@$(JAVA) -cp $(BIN) $(MAIN_PKG).$(MAIN) $(arg)



# --- Compilation d’une classe ---
$(BIN)/$(PKG_PATH)/$(MAIN).class: $(SRC)/$(MAIN).java
	@mkdir -p $(BIN)
	@$(JAVAC) -d $(BIN) -cp $(SRC) $<


# --- Nettoyage ---
clean:
	rm -rf $(BIN)/*

