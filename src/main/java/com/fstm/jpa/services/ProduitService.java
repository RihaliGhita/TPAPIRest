package com.fstm.jpa.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fstm.jpa.entities.Produit;
import com.fstm.jpa.repositories.ProduitsRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ProduitService {

    @Autowired
    private ProduitsRepository produitRepository;

    // retourner tous les produits
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    // chercher un produit par id
    public Produit getProduitById(int id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produit not found with id: " + id));
    }

    // créer un produit
    public Produit createProduit(Produit produit) {
        return produitRepository.save(produit);
    }

    // modifier un produit
    public Produit updateProduit(int id, Produit newProduit) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produit not found with id: " + id));

        produit.setNom(newProduit.getNom());
        produit.setPrix(newProduit.getPrix());

        return produitRepository.save(produit);
    }

    // supprimer un produit
    public void deleteProduit(int id) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produit not found with id: " + id));

        produitRepository.delete(produit);
    }
}
