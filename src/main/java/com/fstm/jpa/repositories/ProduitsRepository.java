package com.fstm.jpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fstm.jpa.entities.Produit;

public interface ProduitsRepository extends JpaRepository<Produit, Integer> {

}