package com.Projet.Foodza.Plat;

import com.Projet.Foodza.Message.MessageResponse;
import com.Projet.Foodza.Restaurant.Menus.Menus;

import java.util.List;

public interface PlatService {

    MessageResponse Supprimer(Long id_plat);

    Plat Modifier(Plat plat);   // LA METHODE PERMETTANT DE MODIFIER UN plat

    List<Plat> Afficher();       // LA METHODE PERMETTANT D'AFFICHER LES plats

    Plat AfficherParId(Long id);

    Object Ajouter(Plat plat); // LA METHODE PERMETTANT D'AJOUTER UN Plat

    MessageResponse modifierMenus(Long id, String titre, String description,Menus menus);
}
