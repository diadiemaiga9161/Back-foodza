package com.Projet.Foodza.DetCommande;

import com.Projet.Foodza.Commande.Commande;
import com.Projet.Foodza.Message.MessageResponse;
import com.Projet.Foodza.Plat.Plat;

import java.util.List;
import java.util.Map;

public interface DetcommandeService {


    MessageResponse Supprimer(Long id_Detcommande);  // LA METHODE PERMETTANT DE SUPPRIMER UNE Detcommande

    Detcommande Modifier(Detcommande detcommande);   // LA METHODE PERMETTANT DE MODIFIER UNE DETCommande

    List<Detcommande> Afficher();      // LA METHODE PERMETTANT D'AFFICHER LES Detcommandes

    List<Map<String, Object>> getDetcommandeByUser();


    Object Ajouter(Detcommande detcommande);

    Detcommande DetcommandeId(Long id_Detcommande);

    MessageResponse modifierDetcommande(
            Long id,
            String quantite,
            String prix,
            Commande commande,
            Plat plat);
}
