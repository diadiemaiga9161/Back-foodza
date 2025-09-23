package com.Projet.Foodza.DetCommande;


import com.Projet.Foodza.Commande.Commande;
import com.Projet.Foodza.Plat.Plat;
import com.Projet.Foodza.Restaurant.Menus.Menus;
import com.Projet.Foodza.utilisateur.User.User;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "detcommande")
@NoArgsConstructor
@AllArgsConstructor
public class Detcommande {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "commande_id")
    private Commande commande;

    @ManyToOne
    @JoinColumn(name = "plat_id")
    private Plat plat;

    private String quantite;

    private String prix;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "id_utilisateur")
    private User user;


}
