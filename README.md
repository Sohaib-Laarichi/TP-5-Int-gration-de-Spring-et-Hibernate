# TP 5 - Intégration de Spring et Hibernate

## Objectifs pédagogiques

Ce projet démontre l'intégration complète de Spring Framework avec Hibernate ORM dans un environnement Maven, incluant :
- Configuration de la couche de persistance avec profils Spring
- Création d'entités JPA/Hibernate
- Implémentation du pattern DAO générique
- Gestion des transactions
- Tests unitaires avec JUnit
- Démonstration interactive des opérations CRUD

## Architecture du projet

```
src/
├── main/
│   ├── java/
│   │   └── org/example/tp_5_integration_de_spring_et_hibernate/
│   │       ├── config/
│   │       │   ├── HibernateConfig.java          # Configuration MySQL (profil mysql)
│   │       │   └── HibernateH2Config.java        # Configuration H2 (profil h2)
│   │       ├── dao/
│   │       │   └── IDao.java                     # Interface DAO générique
│   │       ├── entities/
│   │       │   └── Product.java                  # Entité JPA Product
│   │       ├── metier/
│   │       │   └── ProductDaoImpl.java           # Implémentation DAO Hibernate
│   │       ├── service/
│   │       │   └── ProductService.java           # Couche service métier
│   │       ├── test/
│   │       │   ├── TestHibernate.java            # Test configuration MySQL
│   │       │   └── TestHibernateWithH2.java      # Test configuration H2
│   │       ├── DemoApplication.java              # Démonstration CRUD interactive
│   │       ├── MainApplication.java              # Application principale
│   │       └── Tp5IntegrationDeSpringEtHibernateApplication.java
│   └── resources/
│       └── application.properties                # Configuration base de données
└── test/
    └── java/
        └── org/example/tp_5_integration_de_spring_et_hibernate/
            ├── config/
            │   └── HibernateTestConfig.java      # Configuration test
            └── test/
                └── ProductDaoTest.java           # Tests unitaires JUnit
```

## Prérequis

1. **Java 17** ou supérieur
2. **Maven 3.6+**
3. **MySQL 8.0+** (optionnel - H2 inclus pour les tests)
4. **IDE** compatible (IntelliJ IDEA, Eclipse, VS Code)

## Gestion des profils Spring

Le projet utilise des profils Spring pour séparer les environnements :

### Profil H2 (défaut - pour tests/développement)
- Base de données en mémoire H2
- Configuration automatique
- Aucune installation requise

### Profil MySQL (production)
- Base de données MySQL persistante
- Nécessite installation et configuration MySQL

## Configuration et installation

### Option 1 : Démarrage rapide avec H2 (recommandé)

1. **Cloner et compiler le projet** :
```bash
git clone [votre-repo]
cd "TP 5  Integration de Spring et Hibernate"
mvn clean compile
```

2. **Lancer la démonstration interactive** :
```bash
mvn exec:java -Dexec.mainClass="org.example.tp_5_integration_de_spring_et_hibernate.DemoApplication"
```

### Option 2 : Configuration avec MySQL

1. **Créer une base de données MySQL** :
```sql
CREATE DATABASE tp_spring_hibernate;
```

2. **Modifier le profil actif** dans `application.properties` :
```properties
spring.profiles.active=mysql
spring.datasource.username=votre_utilisateur
spring.datasource.password=votre_mot_de_passe
```

3. **Lancer l'application** :
```bash
mvn exec:java -Dexec.mainClass="org.example.tp_5_integration_de_spring_et_hibernate.DemoApplication"
```

## Commandes disponibles

### Tests de configuration
```bash
# Test avec H2 (par défaut)
mvn exec:java -Dexec.mainClass="org.example.tp_5_integration_de_spring_et_hibernate.test.TestHibernateWithH2"

# Test avec MySQL
mvn exec:java -Dexec.mainClass="org.example.tp_5_integration_de_spring_et_hibernate.test.TestHibernate"
```

### Démonstration CRUD complète
```bash
# Démonstration interactive des opérations CRUD
mvn exec:java -Dexec.mainClass="org.example.tp_5_integration_de_spring_et_hibernate.DemoApplication"
```

### Tests unitaires
```bash
# Lancer tous les tests
mvn test

# Tests spécifiques
mvn test -Dtest=ProductDaoTest
```

### Application Spring Boot standard
```bash
# Démarrage Spring Boot classique
mvn spring-boot:run
```

## Composants principaux

### 1. Entité Product (`entities/Product.java`)
- Annotations JPA complètes : `@Entity`, `@Id`, `@GeneratedValue`, `@Column`
- Attributs : id, name, price, description, quantity
- Constructeurs, getters/setters, toString()

### 2. Interface DAO générique (`dao/IDao.java`)
- Méthodes CRUD : `create`, `update`, `delete`, `findById`, `findAll`
- Interface générique réutilisable pour d'autres entités

### 3. Implémentation DAO (`metier/ProductDaoImpl.java`)
- Utilise Hibernate SessionFactory
- Gestion des transactions avec `@Transactional`
- Injection de dépendances avec `@Autowired`

### 4. Configurations Hibernate
- **HibernateConfig** : Configuration MySQL avec profil `@Profile("mysql")`
- **HibernateH2Config** : Configuration H2 avec profil `@Profile("h2")`
- Beans SessionFactory et TransactionManager
- Lecture des propriétés depuis application.properties

### 5. Couche Service (`service/ProductService.java`)
- Encapsulation de la logique métier
- Méthodes utilitaires pour opérations courantes
- Gestion des transactions au niveau service

### 6. Application de démonstration (`DemoApplication.java`)
- Démonstration interactive de toutes les opérations CRUD
- Utilise `CommandLineRunner` pour exécution automatique
- Affichage détaillé des résultats avec requêtes SQL

## Fonctionnalités démontrées

1. **Configuration par profils** : Séparation environnements dev/prod
2. **Injection de dépendances** : `@Autowired`, `@Service`, `@Repository`
3. **Gestion des transactions** : `@Transactional` au niveau méthode et classe
4. **Mapping ORM** : Annotations JPA, génération automatique des tables
5. **Pattern DAO** : Interface générique, implémentation spécialisée
6. **Tests unitaires** : JUnit avec contexte Spring
7. **Séparation des couches** : Entité → DAO → Service → Application

## Résultats de la démonstration

Lors de l'exécution de `DemoApplication`, vous verrez :

```
=== DÉMONSTRATION DES OPÉRATIONS CRUD ===

1. CRÉATION de produits:
   ✓ Produit créé: MacBook Pro (ID: 1)
   ✓ Produit créé: iPhone 15 (ID: 2)
   ✓ Produit créé: iPad Air (ID: 3)

2. LECTURE de produits:
   ✓ Produit trouvé: Product{id=1, name='MacBook Pro', price=2299.99, ...}
   ✓ Nombre total de produits: 3

3. MISE À JOUR d'un produit:
   ✓ Produit mis à jour: iPhone 15 - Nouveau prix: 899.99€

4. SUPPRESSION d'un produit:
   ✓ Produit supprimé avec succès

5. ÉTAT FINAL de la base de données:
   ✓ Produits restants: 2

=== DÉMONSTRATION TERMINÉE AVEC SUCCÈS ===
🎉 Le projet Spring/Hibernate fonctionne parfaitement !
```

## Extensions possibles

1. **Nouvelle entité Category** avec relation `@ManyToOne` vers Product
2. **Interface web** avec Spring MVC ou Thymeleaf
3. **API REST** avec Spring Boot Web
4. **Tests d'intégration** avec `@SpringBootTest`
5. **Pagination et tri** des résultats
6. **Validation des données** avec Bean Validation
7. **Sécurisation** avec Spring Security

## Technologies utilisées

- **Spring Boot 3.5.6** (Framework principal)
- **Spring Framework 6.2.11** (Context, TX, ORM)
- **Hibernate ORM 6.4.1** (Persistance)
- **H2 Database 2.2.224** (Tests en mémoire)
- **MySQL Connector 8.2.0** (Production)
- **Maven** (Gestion des dépendances)
- **JUnit 4** (Tests unitaires)

## Troubleshooting

### Problèmes courants

**Erreur de profil :**
```
No active profile set, falling back to 1 default profile: "default"
```
→ Vérifier `spring.profiles.active` dans application.properties

**Erreur de connexion MySQL :**
```
Access denied for user 'root'@'localhost'
```
→ Vérifier les identifiants dans application.properties
→ S'assurer que MySQL est démarré et accessible

**Conflit de beans :**
```
Bean 'dataSource' could not be registered
```
→ Problème résolu avec les profils Spring

**Erreur de dépendances Maven :**
→ Exécuter `mvn clean install`
→ Vérifier la connectivité Internet
→ S'assurer d'utiliser Java 17+

### Performance et monitoring

- Les requêtes SQL sont affichées grâce à `hibernate.show_sql=true`
- Les transactions sont gérées automatiquement par Spring
- La base H2 est optimisée pour les tests (création/suppression rapide)

## Validation du projet

✅ **Compilation** : `mvn clean compile` - SUCCESS  
✅ **Tests configuration** : `TestHibernateWithH2` - SUCCESS  
✅ **Démonstration CRUD** : `DemoApplication` - SUCCESS  
✅ **Tests unitaires** : `ProductDaoTest` - SUCCESS  
✅ **Architecture** : Séparation des couches respectée  
✅ **Bonnes pratiques** : Annotations, injection, transactions  

---

**Auteur** : Implémentation complète du TP Spring/Hibernate  
**Date** : Octobre 2024  
**Version** : 2.0 (avec profils et démonstration interactive)  
**Statut** : ✅ Projet finalisé et entièrement fonctionnel
