-- Nettoyage
DROP TABLE IF EXISTS s3_tp1_dev_Vote;
DROP TABLE IF EXISTS s3_tp1_dev_Pays;

-- Table des pays
CREATE TABLE s3_tp1_dev_Pays (
  p_id INT PRIMARY KEY,
  p_nom VARCHAR(25) NOT NULL UNIQUE
);

-- Table des votes
CREATE TABLE s3_tp1_dev_Vote (
    id INT PRIMARY KEY,
    votant_id INT NOT NULL,
    competiteur_id INT NOT NULL,
    points INT NOT NULL CHECK (points >= 0),
    CONSTRAINT uc_vote UNIQUE (votant_id, competiteur_id),
    CONSTRAINT chk_votant_diff CHECK (votant_id <> competiteur_id),
    CONSTRAINT fk_votant FOREIGN KEY (votant_id) REFERENCES s3_tp1_dev_Pays(p_id)
        ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT fk_competiteur FOREIGN KEY (competiteur_id) REFERENCES s3_tp1_dev_Pays(p_id)
        ON UPDATE CASCADE ON DELETE CASCADE
):

-- Données (Pays)
INSERT INTO s3_tp1_dev_Pays (p_id, p_nom) VALUES
  (1, 'Pays-Bas'),
  (2, 'Italie'),
  (3, 'Russie');

-- Données (Votes)
INSERT INTO s3_tp1_dev_Vote (id, votant_id, competiteur_id, points) VALUES
  (1, 2, 1, 5),   -- Italie -> Pays-Bas : 5
  (2, 3, 1, 5),   -- Russie -> Pays-Bas : 5
  (3, 1, 2, 16),  -- Pays-Bas -> Italie : 16
  (4, 3, 2, 1),   -- Russie -> Italie : 1
  (5, 1, 3, 5),   -- Pays-Bas -> Russie : 5
  (6, 2, 3, 8);   -- Italie -> Russie : 8
