package com.Projet.Foodza.Restaurant.Menus;

import com.Projet.Foodza.Message.MessageResponse;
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
    public MessageResponse modifierProjetInformatique(Long id, String titre, String description) {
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
    public MessageResponse modifierMenus(Long id, String titre, String description) {
        return null;
    }

//    @Override
//    public MessageResponse Supprimer(Long id_menus) {
//        menusRepository.deleteById(id_menus);
//        return new MessageResponse("Menus Supprime avec succes", true);
//    }
//
//    @Override
//    public MessageResponse modifierMenus(Long id, String titre, String description) {
//        Menus projetInformatique = new Menus();
//        projetInformatique.setId(id);
//        projetInformatique.setTitre(titre);
//        projetInformatique.setDescription(description);
//
//        Modifier(projetInformatique);
//
//        return new MessageResponse("Projet Modifie avec succes", true);
//    }
//}


//@Override
//    public List<TypeProjet> Afficher() {
//        return typeProjetRepository.findAll();
//    }
//
//    @Override
//    public TypeProjet AfficherParId(Long id) {
//        return typeProjetRepository.findById(id).get();
//    }
//
//    @Override
//    public Object Ajouter(TypeProjet typeProjet) {
//        TypeProjet typeProjet1 = typeProjetRepository.findByTypeprojet(typeProjet.getTypeprojet());
//        if (typeProjet1==null){
//            typeProjetRepository.save(typeProjet);
//            return new MessageResponse("Type ajoute avec succes", true);
//        }else {
//            return new MessageResponse("Type existe deja", false);
//        }
//    }
}
