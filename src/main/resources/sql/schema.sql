CREATE DATABASE IF NOT EXISTS kumpawatt CHARACTER SET utf8mb4;
USE kumpawatt;

CREATE TABLE IF NOT EXISTS menage (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    nom           VARCHAR(100) NOT NULL,
    adresse       VARCHAR(255) NULL,
    date_creation DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS appareil (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    menage_id   INT NOT NULL,
    nom         VARCHAR(100) NOT NULL,
    categorie   VARCHAR(50)  NULL,
    puissance_w DOUBLE NOT NULL,
    heures_jour DOUBLE NOT NULL,
    jours_mois  INT NOT NULL,
    FOREIGN KEY (menage_id) REFERENCES menage(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS budget (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    menage_id        INT NOT NULL,
    periode          VARCHAR(7) NOT NULL,
    budget_fcfa      DOUBLE NOT NULL,
    seuil_alerte_pct DOUBLE NOT NULL DEFAULT 80,
    tarif_kwh        DOUBLE NOT NULL,
    FOREIGN KEY (menage_id) REFERENCES menage(id) ON DELETE CASCADE,
    UNIQUE (menage_id, periode)
);

CREATE TABLE IF NOT EXISTS consommation (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    appareil_id      INT NOT NULL,
    periode          VARCHAR(7) NOT NULL,
    energie_kwh      DOUBLE NOT NULL,
    cout_estime_fcfa DOUBLE NOT NULL,
    date_calcul      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (appareil_id) REFERENCES appareil(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS simulation (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    appareil_id      INT NOT NULL,
    periode          VARCHAR(7) NOT NULL,
    anciennes_heures DOUBLE NOT NULL,
    nouvelles_heures DOUBLE NOT NULL,
    energie_avant    DOUBLE NOT NULL,
    energie_apres    DOUBLE NOT NULL,
    economie_kwh     DOUBLE NOT NULL,
    FOREIGN KEY (appareil_id) REFERENCES appareil(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS recommandation (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    menage_id     INT NOT NULL,
    appareil_id   INT NULL,
    message       VARCHAR(500) NOT NULL,
    priorite      VARCHAR(10) NOT NULL DEFAULT 'MOYENNE',
    date_creation DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    statut        VARCHAR(20) NOT NULL DEFAULT 'NOUVELLE',
    FOREIGN KEY (menage_id)   REFERENCES menage(id)   ON DELETE CASCADE,
    FOREIGN KEY (appareil_id) REFERENCES appareil(id) ON DELETE SET NULL
);
