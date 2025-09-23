package com.Projet.Foodza.Restaurant.Menus;

import com.Projet.Foodza.Message.MessageResponse;
import com.Projet.Foodza.Restaurant.Restaurant;
import com.Projet.Foodza.utilisateur.User.User;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

public interface MenusService {

    MessageResponse Supprimer(Long id_menus);  // LA METHODE PERMETTANT DE SUPPRIMER UN menus

    Menus Modifier(Menus menus);   // LA METHODE PERMETTANT DE MODIFIER UN menus

    MessageResponse modifierMenu(
            Long id,
            String titre,
            String description,
            Restaurant restaurant
    );


    List<Menus> Afficher();       // LA METHODE PERMETTANT D'AFFICHER LES menus

    Menus AfficherParId(Long id);
    Object Ajouter(Menus menus); // LA METHODE PERMETTANT D'AJOUTER UN Menus
    MessageResponse modifierMenus(Long id, String titre, String description, Restaurant restaurant);
}
