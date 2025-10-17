package org.example.tp_5_integration_de_spring_et_hibernate.test;

import org.example.tp_5_integration_de_spring_et_hibernate.config.HibernateConfig;
import org.hibernate.SessionFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.orm.hibernate5.HibernateTransactionManager;

public class TestHibernate {

    public static void main(String[] args) {
        try {
            // Initialisation du contexte Spring
            ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

            // Récupération de la SessionFactory
            SessionFactory sessionFactory = context.getBean(SessionFactory.class);
            System.out.println("✓ SessionFactory initialisée avec succès: " + sessionFactory);

            // Récupération du TransactionManager
            HibernateTransactionManager transactionManager = context.getBean(HibernateTransactionManager.class);
            System.out.println("✓ TransactionManager initialisé avec succès: " + transactionManager);

            System.out.println("\n=== Configuration Spring/Hibernate réussie ===");
            System.out.println("Le projet est correctement configuré pour utiliser:");
            System.out.println("- Spring Framework");
            System.out.println("- Hibernate ORM");
            System.out.println("- MySQL Database");
            System.out.println("- Gestion des transactions");

        } catch (Exception e) {
            System.err.println("❌ Erreur lors de l'initialisation de la configuration:");
            e.printStackTrace();
        }
    }
}
