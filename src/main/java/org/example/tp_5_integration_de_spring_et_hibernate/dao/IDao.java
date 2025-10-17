package org.example.tp_5_integration_de_spring_et_hibernate.dao;

import java.util.List;

public interface IDao<T> {

    /**
     * Crée un nouvel objet en base de données
     * @param obj l'objet à créer
     * @return l'objet créé avec son ID généré
     */
    T create(T obj);

    /**
     * Met à jour un objet existant en base de données
     * @param obj l'objet à mettre à jour
     * @return l'objet mis à jour
     */
    T update(T obj);

    /**
     * Supprime un objet de la base de données
     * @param obj l'objet à supprimer
     */
    void delete(T obj);

    /**
     * Trouve un objet par son ID
     * @param id l'ID de l'objet à rechercher
     * @return l'objet trouvé ou null si non trouvé
     */
    T findById(Long id);

    /**
     * Récupère tous les objets de ce type
     * @return la liste de tous les objets
     */
    List<T> findAll();
}
