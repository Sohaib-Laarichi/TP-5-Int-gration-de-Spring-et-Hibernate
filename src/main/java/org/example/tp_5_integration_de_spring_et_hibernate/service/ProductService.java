package org.example.tp_5_integration_de_spring_et_hibernate.service;

import org.example.tp_5_integration_de_spring_et_hibernate.dao.IDao;
import org.example.tp_5_integration_de_spring_et_hibernate.entities.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProductService {

    @Autowired
    private IDao<Product> productDao;

    public Product saveProduct(Product product) {
        if (product.getId() == null) {
            return productDao.create(product);
        } else {
            return productDao.update(product);
        }
    }

    public Product createProduct(String name, Double price, String description, Integer quantity) {
        Product product = new Product(name, price, description, quantity);
        return productDao.create(product);
    }

    public Product updateProduct(Product product) {
        return productDao.update(product);
    }

    public void deleteProduct(Product product) {
        productDao.delete(product);
    }

    public void deleteProductById(Long id) {
        Product product = findProductById(id);
        if (product != null) {
            productDao.delete(product);
        }
    }

    @Transactional(readOnly = true)
    public Product findProductById(Long id) {
        return productDao.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Product> findAllProducts() {
        return productDao.findAll();
    }

    @Transactional(readOnly = true)
    public boolean productExists(Long id) {
        return findProductById(id) != null;
    }
}
