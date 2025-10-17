package org.example.tp_5_integration_de_spring_et_hibernate.test;

import org.example.tp_5_integration_de_spring_et_hibernate.config.HibernateH2Config;
import org.hibernate.SessionFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.orm.hibernate5.HibernateTransactionManager;

public class TestHibernateWithH2 {

    public static void main(String[] args) {
        System.out.println("=== Test de configuration Spring/Hibernate avec H2 ===\n");

        try {
            // Initialisation du contexte Spring avec configuration de test
            ApplicationContext context = new AnnotationConfigApplicationContext(HibernateH2Config.class);

            // Récupération de la SessionFactory
            SessionFactory sessionFactory = context.getBean(SessionFactory.class);
            System.out.println("✓ SessionFactory initialisée avec succès: " + sessionFactory);

            // Récupération du TransactionManager
            HibernateTransactionManager transactionManager = context.getBean(HibernateTransactionManager.class);
            System.out.println("✓ TransactionManager initialisé avec succès: " + transactionManager);

            System.out.println("\n=== Configuration Spring/Hibernate réussie avec H2 ===");
            System.out.println("Le projet est correctement configuré avec:");
            System.out.println("- Spring Framework");
            System.out.println("- Hibernate ORM");
            System.out.println("- Base de données H2 (en mémoire pour tests)");
            System.out.println("- Gestion des transactions");
            System.out.println("\nNote: Pour utiliser MySQL en production, configurez les paramètres");
            System.out.println("de connexion dans application.properties et assurez-vous que MySQL est installé et démarré.");

        } catch (Exception e) {
            System.err.println("❌ Erreur lors de l'initialisation de la configuration:");
            e.printStackTrace();
        }
    }
}
