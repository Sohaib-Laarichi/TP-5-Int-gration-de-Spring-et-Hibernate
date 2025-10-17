package org.example.tp_5_integration_de_spring_et_hibernate.test;

import org.example.tp_5_integration_de_spring_et_hibernate.config.HibernateConfig;
import org.example.tp_5_integration_de_spring_et_hibernate.dao.IDao;
import org.example.tp_5_integration_de_spring_et_hibernate.entities.Product;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.Assert.*;

public class ProductDaoTest {

    private ApplicationContext context;
    private IDao<Product> productDao;

    @Before
    public void setUp() {
        context = new AnnotationConfigApplicationContext(HibernateConfig.class);
        productDao = context.getBean("productDaoImpl", IDao.class);
    }

    @Test
    @Transactional
    public void testCreateProduct() {
        // Given
        Product product = new Product("Laptop Dell", 899.99, "Ordinateur portable performant", 10);

        // When
        Product savedProduct = productDao.create(product);

        // Then
        assertNotNull("Le produit sauvegardé ne doit pas être null", savedProduct);
        assertNotNull("L'ID du produit doit être généré", savedProduct.getId());
        assertEquals("Le nom doit être identique", "Laptop Dell", savedProduct.getName());
        assertEquals("Le prix doit être identique", Double.valueOf(899.99), savedProduct.getPrice());

        System.out.println("✓ Test CREATE réussi - Produit créé: " + savedProduct);
    }

    @Test
    @Transactional
    public void testFindById() {
        // Given - Créer un produit d'abord
        Product product = new Product("Smartphone Samsung", 599.99, "Téléphone Android", 15);
        Product savedProduct = productDao.create(product);
        Long productId = savedProduct.getId();

        // When
        Product foundProduct = productDao.findById(productId);

        // Then
        assertNotNull("Le produit trouvé ne doit pas être null", foundProduct);
        assertEquals("L'ID doit correspondre", productId, foundProduct.getId());
        assertEquals("Le nom doit correspondre", "Smartphone Samsung", foundProduct.getName());

        System.out.println("✓ Test FIND BY ID réussi - Produit trouvé: " + foundProduct);
    }

    @Test
    @Transactional
    public void testUpdateProduct() {
        // Given - Créer un produit d'abord
        Product product = new Product("Tablette iPad", 549.99, "Tablette Apple", 8);
        Product savedProduct = productDao.create(product);

        // When - Modifier le produit
        savedProduct.setPrice(499.99);
        savedProduct.setQuantity(12);
        Product updatedProduct = productDao.update(savedProduct);

        // Then
        assertNotNull("Le produit mis à jour ne doit pas être null", updatedProduct);
        assertEquals("Le prix doit être mis à jour", Double.valueOf(499.99), updatedProduct.getPrice());
        assertEquals("La quantité doit être mise à jour", Integer.valueOf(12), updatedProduct.getQuantity());

        System.out.println("✓ Test UPDATE réussi - Produit mis à jour: " + updatedProduct);
    }

    @Test
    @Transactional
    public void testDeleteProduct() {
        // Given - Créer un produit d'abord
        Product product = new Product("Casque Audio", 149.99, "Casque sans fil", 20);
        Product savedProduct = productDao.create(product);
        Long productId = savedProduct.getId();

        // When - Supprimer le produit
        productDao.delete(savedProduct);

        // Then - Vérifier que le produit n'existe plus
        Product deletedProduct = productDao.findById(productId);
        assertNull("Le produit supprimé doit être null", deletedProduct);

        System.out.println("✓ Test DELETE réussi - Produit supprimé avec l'ID: " + productId);
    }

    @Test
    @Transactional
    public void testFindAllProducts() {
        // Given - Créer plusieurs produits
        Product product1 = new Product("Clavier", 79.99, "Clavier mécanique", 25);
        Product product2 = new Product("Souris", 39.99, "Souris gaming", 30);
        Product product3 = new Product("Écran", 299.99, "Écran 24 pouces", 5);

        productDao.create(product1);
        productDao.create(product2);
        productDao.create(product3);

        // When
        List<Product> allProducts = productDao.findAll();

        // Then
        assertNotNull("La liste ne doit pas être null", allProducts);
        assertTrue("La liste doit contenir au moins 3 produits", allProducts.size() >= 3);

        System.out.println("✓ Test FIND ALL réussi - Nombre de produits trouvés: " + allProducts.size());
        allProducts.forEach(p -> System.out.println("  - " + p.getName() + " (ID: " + p.getId() + ")"));
    }

    @Test
    public void testFindByIdNotFound() {
        // When - Rechercher un ID qui n'existe pas
        Product notFoundProduct = productDao.findById(99999L);

        // Then
        assertNull("Le produit non trouvé doit être null", notFoundProduct);

        System.out.println("✓ Test FIND BY ID NOT FOUND réussi - Produit non trouvé comme attendu");
    }
}
