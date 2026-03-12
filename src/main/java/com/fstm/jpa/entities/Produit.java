package com.fstm.jpa.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
//Annotation Lombok @NoArgsConstructor génère un constructeur sans arguments
@NoArgsConstructor
//Annotation Lombok @AllArgsConstructor génère un constructeur avec tous les arguments
@AllArgsConstructor
//Annotation Lombok @ToString génère automatiquement la méthode toString pour la classe
@ToString
//Annotation JPA @Entity indique que cette classe est une entité persistante
@Entity
//Annotation JPA @Table spécifie le nom de la table dans la base de données
@Table(name = "produits")
public class Produit {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column(name = "ID_PRODUIT")
	Integer id;
	
	@Column(name = "NOM_PRODUIT")
	String nom;
	
	Double prix;

}
