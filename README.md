# Système de Gestion de Projets et Tâches

## Description du Projet

Application web full-stack de **gestion de projets et de tâches** permettant de :

- Créer, modifier, supprimer et lister des projets
- Créer, modifier, supprimer et lister des tâches
- Associer des tâches à des projets spécifiques
- Suivre les dates de début et de fin des tâches

L'application suit une architecture **client-serveur** avec une séparation claire entre le frontend et le backend.

---

## Architecture Technique

### **Stack Technologique**

#### **Backend (ProjectManagementBack)**

- **Langage** : Java
- **Framework** : Jakarta EE (anciennement Java EE)
- **API REST** : JAX-RS (Jakarta RESTful Web Services)
- **ORM** : JPA/Hibernate
- **Serveur d'application** : WildFly / JBoss EAP
- **Base de données** : Compatible JPA (MySQL, PostgreSQL, etc.)
- **Architecture** : 3 couches
  - **Entity** : Modèles de données (Project, Task)
  - **Business (DAO)** : Logique métier et accès aux données
  - **WebService** : Endpoints REST

#### **Frontend (ProjectManagementFront)**

- **Framework** : React 18.2.0
- **Routing** : React Router DOM 6.21.0
- **UI Framework** : React Bootstrap 2.9.1 + Bootstrap 5.2.0
- **HTTP Client** : Axios 0.27.2
- **Build Tool** : Create React App

---

## Structure du Projet

### **Backend Structure**

```
ProjectManagementBack/
├── src/main/java/com/backoffice/GestionProjets/
│   ├── entity/
│   │   ├── Project.java          # Entité JPA Project
│   │   └── Task.java              # Entité JPA Task
│   ├── business/
│   │   ├── ProjectDAO.java        # Interface DAO Project
│   │   ├── TaskDAO.java           # Interface DAO Task
│   │   └── impl/
│   │       ├── ProjectDAOImpl.java
│   │       └── TaskDAOImpl.java
│   └── webservice/
│       ├── ProjectManagementRestApp.java  # Configuration JAX-RS
│       ├── ProjectRestServices.java       # REST API Projects
│       └── TaskRestServices.java          # REST API Tasks
└── src/main/webapp/
    ├── META-INF/
    │   └── persistence.xml         # Configuration JPA
    └── WEB-INF/
        ├── web.xml
        └── projectmanagement-ds.xml  # DataSource
```

### **Frontend Structure**

```
ProjectManagementFront/
├── public/
│   ├── index.html
│   └── images/
├── src/
│   ├── App.js                    # Composant racine + Routing
│   ├── components/
│   │   ├── Navbar.js             # Barre de navigation
│   │   ├── Project.js            # Routeur projets
│   │   ├── Task.js               # Routeur tâches
│   │   ├── ListProjects.js       # Liste des projets
│   │   ├── CreateProject.js      # Création projet
│   │   ├── UpdateProject.js      # Modification projet
│   │   ├── ListTasks.js          # Liste des tâches
│   │   ├── CreateTask.js         # Création tâche
│   │   └── UpdateTask.js         # Modification tâche
│   └── services/
│       ├── projectService.js     # Appels API projets
│       └── taskService.js        # Appels API tâches
└── package.json
```

---

## API REST Endpoints

### **Projects API** (`/ProjectManagement/project`)

| Méthode | Endpoint         | Description                  |
| ------- | ---------------- | ---------------------------- |
| GET     | `/projects`      | Récupérer tous les projets   |
| POST    | `/create`        | Créer un nouveau projet      |
| PUT     | `/update`        | Modifier un projet existant  |
| DELETE  | `/remove/{code}` | Supprimer un projet par code |

### **Tasks API** (`/ProjectManagement/task`)

| Méthode | Endpoint         | Description                  |
| ------- | ---------------- | ---------------------------- |
| GET     | `/tasks`         | Récupérer toutes les tâches  |
| POST    | `/create`        | Créer une nouvelle tâche     |
| PUT     | `/update`        | Modifier une tâche existante |
| DELETE  | `/remove/{code}` | Supprimer une tâche par code |

---

## Modèle de Données

### **Entité Project**

```java
- code: String (PK)
- description: String
- startDate: LocalDate
- tasks: List<Task> (One-to-Many)
```

### **Entité Task**

```java
- code: String (PK)
- description: String
- startDate: LocalDate
- endDate: LocalDate
- project: Project (Many-to-One, FK: ProjFk)
```

**Relation** : Un projet peut avoir plusieurs tâches (relation 1-N)

---

## Installation et Configuration

### **Prérequis**

- Java JDK 11+ (ou Java 17)
- WildFly ou JBoss EAP
- Node.js 16+ et npm
- MySQL ou PostgreSQL (ou toute base compatible JPA)

### **Configuration Backend**

1. **Configurer la base de données**

   - Créer une base de données (ex: `project_management_db`)
   - Configurer le DataSource dans `projectmanagement-ds.xml`

2. **Configurer persistence.xml**

   ```xml
   <jta-data-source>java:/projectManagementDS</jta-data-source>
   ```

3. **Déployer sur WildFly**

   ```bash
   # Compiler le projet
   mvn clean package

   # Déployer le WAR
   cp target/ProjectManagement.war $WILDFLY_HOME/standalone/deployments/
   ```

4. **Vérifier le déploiement**
   - URL de base : `http://localhost:8080/ProjectManagement/`

### **Configuration Frontend**

1. **Installer les dépendances**

   ```bash
   cd ProjectManagementFront
   npm install
   ```

2. **Démarrer l'application**
   ```bash
   npm start
   ```
   - L'application s'ouvre sur `http://localhost:3000`

---

## Utilisation

1. **Démarrer le backend** (WildFly doit être en cours d'exécution)
2. **Démarrer le frontend** avec `npm start`
3. **Accéder à l'application** : `http://localhost:3000`

### Fonctionnalités disponibles :

- Navigation entre **Projets** et **Tâches** via la barre de navigation
- **CRUD complet** pour les projets et les tâches
- Association automatique des tâches à leurs projets

---
