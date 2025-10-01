# Variables
JAVAC = javac
JAVA  = java

SRC   = src
BIN   = build
MAIN  = GalerieApp

# -- Compilation de chaque classe avec cascade NB j'ai eu du mal avec la vison de javac sur les class pense souvant au cp

# GalerieModel n’a pas de dépendances
$(BIN)/GalerieModel.class: $(SRC)/GalerieModel.java
	@mkdir -p $(BIN)
	$(JAVAC) -d $(BIN) $<

# GalerieVue n’a pas de dépendances
$(BIN)/GalerieVue.class: $(SRC)/GalerieVue.java
	@mkdir -p $(BIN)
	$(JAVAC) -d $(BIN) $<

# GalerieControleur dépend de GalerieModel et GalerieVue
$(BIN)/GalerieControleur.class: $(SRC)/GalerieControleur.java \
                                $(BIN)/GalerieModel.class \
                                $(BIN)/GalerieVue.class
	@mkdir -p $(BIN)
	$(JAVAC) -d $(BIN) -cp $(BIN) $<

# GalerieApp dépend de tout le reste
$(BIN)/GalerieApp.class: $(SRC)/GalerieApp.java \
                         $(BIN)/GalerieModel.class \
                         $(BIN)/GalerieVue.class \
                         $(BIN)/GalerieControleur.class
	@mkdir -p $(BIN)
	$(JAVAC) -d $(BIN) -cp $(BIN) $<

# -- Lancer l’application --
run: $(BIN)/GalerieApp.class
	$(JAVA) -cp $(BIN) $(MAIN)

# -- Nettoyage --
clean:
	rm -rf $(BIN)/*
