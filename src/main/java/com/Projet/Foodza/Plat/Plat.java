package com.Projet.Foodza.Plat;


import com.Projet.Foodza.Restaurant.Menus.Menus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "plat")
@NoArgsConstructor
@AllArgsConstructor
public class Plat {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prix;
    private String description;

    @ManyToOne
    @JoinColumn(name = "menu_id")
    private Menus menus;




}
