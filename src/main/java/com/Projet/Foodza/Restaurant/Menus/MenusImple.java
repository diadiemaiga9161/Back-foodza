package com.Projet.Foodza.Restaurant.Menus;

import com.Projet.Foodza.Message.MessageResponse;
import com.Projet.Foodza.Restaurant.Restaurant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MenusImple implements MenusService {

    @Autowired
    private MenusRepository menusRepository;

    @Override
    public MessageResponse Supprimer(Long id_menus) {
        if(!menusRepository.existsById(id_menus)) {
            return new MessageResponse("Menu non trouvé !", true);
        }
        menusRepository.deleteById(id_menus);
        return new MessageResponse("Menu supprimé avec succès", true);
    }

    @Override
    public Menus Modifier(Menus menus) {
        return menusRepository.save(menus);
    }

    @Override
    public MessageResponse modifierMenu(Long id, String titre, String description, Restaurant restaurant) {
        Optional<Menus> optionalMenu = menusRepository.findById(id);
        if(!optionalMenu.isPresent()) {
            return new MessageResponse("Menu non trouvé !", false); // succès = false
        }
        Menus menu = optionalMenu.get();
        menu.setTitre(titre);
        menu.setDescription(description);
        menu.setRestaurant(restaurant);
        menusRepository.save(menu);
        return new MessageResponse("Menu modifié avec succès", true); // succès = true
    }

    @Override
    public List<Menus> Afficher() {
        return menusRepository.findAll();
    }

    @Override
    public Menus AfficherParId(Long id) {
        return menusRepository.findById(id).orElse(null);
    }

    @Override
    public Object Ajouter(Menus menus) {
        return menusRepository.save(menus);
    }

    @Override
    public MessageResponse modifierMenus(Long id, String titre, String description, Restaurant restaurant) {
        // Même logique que modifierMenu pour éviter doublon, mais peut différer selon besoin
        return modifierMenu(id, titre, description, restaurant);
    }
}
