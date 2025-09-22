package com.Projet.Foodza.Restaurant;

import com.Projet.Foodza.Message.MessageResponse;
import com.Projet.Foodza.utilisateur.User.User;

import java.util.List;
import java.util.Map;

public interface RestaurantService {
    MessageResponse Supprimer(Long id_Restaurant);  // LA METHODE PERMETTANT DE SUPPRIMER UN Restaurant

    Restaurant Modifier(Restaurant Restaurant);   // LA METHODE PERMETTANT DE MODIFIER UN Restaurant

    List<Restaurant> Afficher();       // LA METHODE PERMETTANT D'AFFICHER LES Restaurant

    List<Restaurant> getRestaurantByUser(User user);

    List<Map<String, Object>> getRestaurantlByUser();


    List<Map<String, Object>> getRestaurantByUser();

    Object Ajouter(String nom, String adresse, String horaires ); // requette parme LA METHODE PERMETTANT D'AJOUTER UN restaurant

    Restaurant RestaurantparId(Long id_Restaurant); // LA METHODE PERMETTANT D'AFFICHER UN Restaurant EN FONCTION DE SON ID

    MessageResponse modifierRestaurant(
            Long id,
            String nom,
            String adresse,
            String horaires
//            Menus menus
          );


//    MessageResponse modifierRestaurant(Long id, String nom, String adresse, String horaires);
}
