package org.example.tp_5_integration_de_spring_et_hibernate;

import org.example.tp_5_integration_de_spring_et_hibernate.config.HibernateConfig;
import org.example.tp_5_integration_de_spring_et_hibernate.entities.Product;
import org.example.tp_5_integration_de_spring_et_hibernate.service.ProductService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class MainApplication {

    public static void main(String[] args) {
        System.out.println("=== Démarrage de l'application Spring/Hibernate ===\n");

        try {
            // Initialisation du contexte Spring
            ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);
            ProductService productService = context.getBean(ProductService.class);

            System.out.println("✓ Contexte Spring initialisé avec succès\n");

            // Démonstration des opérations CRUD
            demonstrateCRUDOperations(productService);

        } catch (Exception e) {
            System.err.println("❌ Erreur lors de l'exécution de l'application:");
            e.printStackTrace();
        }
    }

    private static void demonstrateCRUDOperations(ProductService productService) {
        System.out.println("=== Démonstration des opérations CRUD ===\n");

        // 1. CREATE - Création de produits
        System.out.println("1. CRÉATION de produits:");
        Product laptop = productService.createProduct("MacBook Pro", 2299.99, "Ordinateur portable Apple", 5);
        Product phone = productService.createProduct("iPhone 15", 999.99, "Smartphone Apple", 10);
        Product tablet = productService.createProduct("iPad Air", 649.99, "Tablette Apple", 8);

        System.out.println("   ✓ Produit créé: " + laptop.getName() + " (ID: " + laptop.getId() + ")");
        System.out.println("   ✓ Produit créé: " + phone.getName() + " (ID: " + phone.getId() + ")");
        System.out.println("   ✓ Produit créé: " + tablet.getName() + " (ID: " + tablet.getId() + ")\n");

        // 2. READ - Lecture de produits
        System.out.println("2. LECTURE de produits:");
        Product foundProduct = productService.findProductById(laptop.getId());
        if (foundProduct != null) {
            System.out.println("   ✓ Produit trouvé: " + foundProduct);
        }

        List<Product> allProducts = productService.findAllProducts();
        System.out.println("   ✓ Nombre total de produits: " + allProducts.size());
        allProducts.forEach(p -> System.out.println("     - " + p.getName() + " : " + p.getPrice() + "€"));
        System.out.println();

        // 3. UPDATE - Mise à jour d'un produit
        System.out.println("3. MISE À JOUR d'un produit:");
        phone.setPrice(899.99);
        phone.setQuantity(15);
        Product updatedPhone = productService.updateProduct(phone);
        System.out.println("   ✓ Produit mis à jour: " + updatedPhone.getName() +
                         " - Nouveau prix: " + updatedPhone.getPrice() + "€" +
                         " - Nouvelle quantité: " + updatedPhone.getQuantity() + "\n");

        // 4. DELETE - Suppression d'un produit
        System.out.println("4. SUPPRESSION d'un produit:");
        System.out.println("   - Suppression du produit: " + tablet.getName());
        productService.deleteProduct(tablet);

        // Vérification que le produit a été supprimé
        Product deletedProduct = productService.findProductById(tablet.getId());
        if (deletedProduct == null) {
            System.out.println("   ✓ Produit supprimé avec succès\n");
        }

        // 5. Affichage final
        System.out.println("5. ÉTAT FINAL de la base de données:");
        List<Product> finalProducts = productService.findAllProducts();
        System.out.println("   ✓ Produits restants: " + finalProducts.size());
        finalProducts.forEach(p -> System.out.println("     - " + p));

        System.out.println("\n=== Démonstration terminée avec succès ===");
    }
}
