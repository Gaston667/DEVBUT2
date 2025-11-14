JAVAC = javac
JAVADOC = javadoc
JAVA  = java
JAR   = jar
SRC   = src
DOC   = docjava
BIN   = build


PKG_PATH = fr/iutfbleau/example
MAIN_CLASS = fr.iutfbleau.example.App
FATJAR = Papillon-FAT.jar
TMPDIR = tmpjar


# corection du bug de classpath
ifeq ($(OS),Windows_NT)
    SEP = ;
else
    SEP = :
endif


all: $(BIN)/$(PKG_PATH)/App.class


$(BIN):
	@mkdir -p $(BIN)

$(DOC):
	@mkdir -p $(DOC)

$(BIN)/$(PKG_PATH)/modelCouleur.class: $(SRC)/$(PKG_PATH)/ListenerFermeture.java | $(BIN)
	@$(JAVAC) -d $(BIN) -cp "$(LIB)$(SEP)$(BIN)" $<

$(BIN)/$(PKG_PATH)/ErrorManager.class: $(SRC)/$(PKG_PATH)/ErrorManager.java | $(BIN)
	@$(JAVAC) -d $(BIN) -cp "$(LIB)" $<

$(BIN)/$(PKG_PATH)/DBManager.class: $(SRC)/$(PKG_PATH)/DBManager.java $(BIN)/$(PKG_PATH)/ErrorManager.class | $(BIN)
	@$(JAVAC) -d $(BIN) -cp "$(LIB)$(SEP)$(BIN)" $<

$(BIN)/$(PKG_PATH)/ModelRappel.class: $(SRC)/$(PKG_PATH)/ModelRappel.java | $(BIN)
	@$(JAVAC) -d $(BIN) -cp "$(LIB)$(SEP)$(BIN)" $<

$(BIN)/$(PKG_PATH)/ModelRappelDAO.class: $(SRC)/$(PKG_PATH)/ModelRappelDAO.java $(BIN)/$(PKG_PATH)/ModelRappel.class $(BIN)/$(PKG_PATH)/DBManager.class | $(BIN)
	@$(JAVAC) -d $(BIN) -cp "$(LIB)$(SEP)$(BIN)" $<
