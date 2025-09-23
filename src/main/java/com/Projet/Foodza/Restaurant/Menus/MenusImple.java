package com.Projet.Foodza.Restaurant.Menus;

import com.Projet.Foodza.Message.MessageResponse;
import com.Projet.Foodza.Restaurant.Restaurant;
import com.Projet.Foodza.utilisateur.User.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class MenusImple implements MenusService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MenusRepository menusRepository;

    @Override
    public MessageResponse Supprimer(Long id_menus) {
        return null;
    }

    @Override
    public Menus Modifier(Menus menus) {
        return null;
    }

    @Override
    public MessageResponse modifierMenu(Long id, String titre, String description, Restaurant restaurant) {
        return null;
    }

    @Override
    public List<Menus> Afficher() {
        return List.of();
    }

    @Override
    public Menus AfficherParId(Long id) {
        return null;
    }

    @Override
    public Object Ajouter(Menus menus) {
        return null;
    }

    @Override
    public MessageResponse modifierMenus(Long id, String titre, String description, Restaurant restaurant) {
        return null;
    }

}
