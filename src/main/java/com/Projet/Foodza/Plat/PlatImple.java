package com.Projet.Foodza.Plat;

import com.Projet.Foodza.Message.MessageResponse;
import com.Projet.Foodza.Restaurant.Menus.Menus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlatImple implements PlatService {

    @Autowired
    private PlatRepository platRepository;

    @Override
    public MessageResponse Supprimer(Long id_plat) {
        Optional<Plat> platOpt = platRepository.findById(id_plat);
        if (platOpt.isPresent()) {
            platRepository.deleteById(id_plat);
            return new MessageResponse("Plat supprimé avec succès !",true);
        } else {
            return new MessageResponse("Plat introuvable !",false);
        }
    }

    @Override
    public Plat Modifier(Plat plat) {
        if (plat.getId() == null || !platRepository.existsById(plat.getId())) {
            throw new RuntimeException("Plat introuvable pour modification !");
        }
        return platRepository.save(plat);
    }

    @Override
    public List<Plat> Afficher() {
        return platRepository.findAll();
    }

    @Override
    public Plat AfficherParId(Long id) {
        return platRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plat introuvable !"));
    }

    @Override
    public Object Ajouter(Plat plat) {
        return platRepository.save(plat);
    }

    @Override
    public MessageResponse modifierMenus(Long id, String titre, String description, Menus menus) {
        Optional<Plat> platOpt = platRepository.findById(id);
        if (platOpt.isPresent()) {
            Plat plat = platOpt.get();
            plat.setNom(titre);
            plat.setDescription(description);
            plat.setMenus(menus);
            platRepository.save(plat);
            return new MessageResponse("Plat modifié avec succès !", true);
        } else {
            return new MessageResponse("Plat introuvable !",false);
        }
    }
}
