package com.Projet.Foodza.Commande;

import com.Projet.Foodza.Message.MessageResponse;
import com.Projet.Foodza.Restaurant.Restaurant;

import java.util.List;
import java.util.Map;

public interface CommandeService {

    MessageResponse Supprimer(Long id_Commande);  // LA METHODE PERMETTANT DE SUPPRIMER UNE Commande

    Commande Modifier(Commande commande);   // LA METHODE PERMETTANT DE MODIFIER UNE Commande

    List<Commande> Afficher();      // LA METHODE PERMETTANT D'AFFICHER LES Commandes

    List<Map<String, Object>> getCommandeByUser();


    Object Ajouter(Commande commande); // LA METHODE PERMETTANT D'AJOUTER UNE commande

    Commande CommandeId(Long id_Commande); // LA METHODE PERMETTANT D'AFFICHER UNE commande EN FONCTION DE SON ID

    MessageResponse modifierCommande(
            Long id,
            Restaurant restaurant);
}
