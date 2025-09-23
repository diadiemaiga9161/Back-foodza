package com.Projet.Foodza.Plat;

import com.Projet.Foodza.Message.MessageResponse;
import com.Projet.Foodza.Restaurant.Menus.Menus;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class PlatImple  implements PlatService{

    @Autowired
    private PlatRepository platRepository;


    @Override
    public MessageResponse Supprimer(Long id_plat) {
        return null;
    }

    @Override
    public Plat Modifier(Plat plat) {
        return null;
    }

    @Override
    public List<Plat> Afficher() {
        return List.of();
    }

    @Override
    public Plat AfficherParId(Long id) {
        return null;
    }

    @Override
    public Object Ajouter(Plat plat) {
        return null;
    }

    @Override
    public MessageResponse modifierMenus(Long id, String titre, String description, Menus menus) {
        return null;
    }
}
