# 🚀 COSMIC BLAST — Space Invaders Spring Boot Edition

[![Cosmic Blast CI](https://github.com/souha987/cosmic-blast/actions/workflows/ci.yml/badge.svg)](https://github.com/souha987/cosmic-blast/actions/workflows/ci.yml)

Jeu d'arcade spatial **Space Invaders** complet développé avec **Spring Boot 3.2**, **Java 17**, **Thymeleaf**, **Spring Data JPA** et un moteur **HTML5 Canvas 2D + Web Audio API**.

## 🎬 Démo vidéo

https://github.com/user-attachments/assets/947552cd-3881-475a-a2d1-0073d52c915f

*(Fichier local : [`docs/demo.mp4`](docs/demo.mp4))*

---

## ✨ Fonctionnalités principales

- **3 Niveaux de difficulté configurables** (`application.properties` / `GameProperties`) :
  - **CADET (Easy)** : 3 vagues, ennemis lents, tirs rares, idéal pour débuter.
  - **VETERAN (Medium)** : 4 vagues, ennemis blindés, kamikazes et **Mini-boss (35 PV)**.
  - **ELITE (Hard)** : 5 vagues, kamikazes rapides, **Boss colossal multi-phases (70 PV)** et 8 escortes.
- **7 types d'ennemis au rendu Canvas 2D procédural** : `Grunt`, `Drone`, `Jellyfish` (avec barre de vie), `Shooter`, `Phantom` (effet glitch), `Kamikaze` (plongée guidée) et `Boss` (tentacules rotatives et 3 phases).
- **Système d'armes & Power-ups** :
  - Amélioration d'arme progressive : `SIMPLE` → `DOUBLE` → `TRIPLE` → `LASER`.
  - Bouclier énergétique temporaire (`🛡️`) avec jauge HUD.
  - Vies supplémentaires (`❤️`) et barrières de défense destructibles.
- **Scoring & Combo dynamique** : multiplicateur jusqu'à `×20`, secousses caméra (`camShake`), particules et popups flottants.
- **Audio procédural (Web Audio API)** : effets sonores synthétisés et musique adaptative dont le BPM s'accélère selon le niveau (128 / 152 / 172 BPM).
- **Persistance & Classements (JPA)** :
  - **Hall of Fame** (`/leaderboard`) : Top 10 des pilotes avec médailles 🥇🥈🥉.
  - **Historique des missions** (`/history`) : recherche par pseudo des 10 dernières parties jouées.
  - **API REST** : `GET /api/levels` et `POST /api/save-score`.

---

## 🛠️ Stack technique

- **Backend** : Java 17, Spring Boot 3.2.0 (Web MVC, Thymeleaf, Data JPA)
- **Base de données** : MySQL (`mysql-connector-j`) ou H2 en mémoire (`h2`)
- **Frontend** : Thymeleaf, CSS3 (champ d'étoiles animé sans JS), HTML5 Canvas 2D, Web Audio API

---

## 🚀 Lancer le projet

### 1. Prérequis
- **Java 17+**
- **Maven 3.8+**
- **MySQL** (optionnel — vous pouvez aussi lancer avec H2 en mémoire)

### 2. Compilation
```bash
mvn clean package -DskipTests
```

### 3. Exécution

#### Option A — Avec MySQL (configuration par défaut)
Créez la base `cosmic_blast` sur `localhost:3306` (`root`, mot de passe vide, modifiable dans `src/main/resources/application.properties`), puis lancez :
```bash
java -jar target/cosmic-blast-0.0.1-SNAPSHOT.jar
```

#### Option B — Avec H2 en mémoire (sans MySQL)
```bash
java -jar target/cosmic-blast-0.0.1-SNAPSHOT.jar \
  --spring.datasource.url="jdbc:h2:mem:cosmic_blast;DB_CLOSE_DELAY=-1" \
  --spring.datasource.driver-class-name=org.h2.Driver \
  --spring.datasource.username=sa \
  --spring.datasource.password= \
  --spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
```

L'application est ensuite accessible sur **http://localhost:8001**.

---

## 🎮 Contrôles en jeu

| Touche | Action |
| :--- | :--- |
| `←` / `→` ou `A` / `D` | Déplacer le vaisseau |
| `Espace` ou `↑` | Tirer |
| `P` | Pause / Reprendre |
| `R` | Recommencer la partie |
| `M` | Retour au menu principal |
