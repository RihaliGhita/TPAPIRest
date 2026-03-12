package com.fstm.jpa.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.fstm.jpa.entities.Produit;
import com.fstm.jpa.services.ProduitService;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    @Autowired
    private ProduitService produitService;

    // récupérer tous les produits
    @GetMapping
    public List<Produit> getAllProduits() {
        return produitService.getAllProduits();
    }

    // créer un produit
    @PostMapping
    public Produit createProduit(@RequestBody Produit produit) {
        return produitService.createProduit(produit);
    }

    // modifier un produit
    @PutMapping("/{id}")
    public Produit updateProduit(@PathVariable int id, @RequestBody Produit produit) {
        return produitService.updateProduit(id, produit);
    }

    // supprimer un produit
    @DeleteMapping("/{id}")
    public void deleteProduit(@PathVariable int id) {
        produitService.deleteProduit(id);
    }
}