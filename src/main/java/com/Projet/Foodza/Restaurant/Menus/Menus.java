package com.Projet.Foodza.Restaurant.Menus;

import com.Projet.Foodza.Restaurant.Restaurant;
import com.Projet.Foodza.utilisateur.User.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "menus")
@NoArgsConstructor
@AllArgsConstructor
public class Menus {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String description;

    @ManyToOne
    @JoinColumn(name = "id_restaurant")
    private Restaurant restaurant;

    @ManyToOne
    @JoinColumn(name = "id_utilisateur")
    private User user;

}
