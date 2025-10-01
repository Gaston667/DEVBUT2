# Variables
JAVAC = javac
JAVA  = java

SRC   = src
BIN   = build
MAIN  = QuizStarter

# -- Compilation des classes du modèle --
$(BIN)/QuestionModel.class: $(SRC)/QuestionModel.java
	@mkdir -p $(BIN)
	$(JAVAC) -d $(BIN) $<

$(BIN)/ChoixUtilisateurModel.class: $(SRC)/ChoixUtilisateurModel.java
	@mkdir -p $(BIN)
	$(JAVAC) -d $(BIN) $<

$(BIN)/SourceQuestionsModel.class: $(SRC)/SourceQuestionsModel.java \
                                   $(BIN)/QuestionModel.class
	@mkdir -p $(BIN)
	$(JAVAC) -d $(BIN) -cp $(BIN) $<

# -- Compilation des classes de la vue --
$(BIN)/QuestionView.class: $(SRC)/QuestionView.java \
                           $(BIN)/QuestionModel.class \
                           $(BIN)/ChoixUtilisateurModel.class
	@mkdir -p $(BIN)
	$(JAVAC) -d $(BIN) -cp $(BIN) $<

$(BIN)/ValidationView.class: $(SRC)/ValidationView.java \
                             $(BIN)/QuestionModel.class \
                             $(BIN)/ChoixUtilisateurModel.class
	@mkdir -p $(BIN)
	$(JAVAC) -d $(BIN) -cp $(BIN) $<

$(BIN)/QuizWindow.class: $(SRC)/QuizWindow.java \
                        $(BIN)/QuestionView.class \
                        $(BIN)/ValidationView.class
	@mkdir -p $(BIN)
	$(JAVAC) -d $(BIN) -cp $(BIN) $<

# -- Compilation des classes du contrôleur --
$(BIN)/NavigationController.class: $(SRC)/NavigationController.java \
                                   $(BIN)/QuizWindow.class \
                                   $(BIN)/ChoixUtilisateurModel.class
	@mkdir -p $(BIN)
	$(JAVAC) -d $(BIN) -cp $(BIN) $<

$(BIN)/ValidationController.class: $(SRC)/ValidationController.java \
                                   $(BIN)/ChoixUtilisateurModel.class \
                                   $(BIN)/QuestionModel.class \
                                   $(BIN)/ValidationView.class
	@mkdir -p $(BIN)
	$(JAVAC) -d $(BIN) -cp $(BIN) $<

# -- Compilation du main --
$(BIN)/QuizStarter.class: $(SRC)/QuizStarter.java \
                          $(BIN)/NavigationController.class \
                          $(BIN)/ValidationController.class \
                          $(BIN)/QuizWindow.class \
                          $(BIN)/SourceQuestionsModel.class
	@mkdir -p $(BIN)
	$(JAVAC) -d $(BIN) -cp $(BIN) $<

# -- Lancer l’application --
run: $(BIN)/QuizStarter.class
	$(JAVA) -cp $(BIN) $(MAIN)

# -- Nettoyage --
clean:
	rm -rf $(BIN)/*
