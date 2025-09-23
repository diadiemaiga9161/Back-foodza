package com.Projet.Foodza.Commande;

import com.Projet.Foodza.Message.MessageResponse;
import com.Projet.Foodza.Restaurant.Restaurant;
import com.Projet.Foodza.utilisateur.User.User;
import com.Projet.Foodza.utilisateur.User.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CommandeImple  implements  CommandeService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private  CommandeRepository commandeRepository;

    @Override
    public MessageResponse Supprimer(Long id_commande) {
        commandeRepository.deleteById(id_commande);
        return new MessageResponse("commnde Supprime avec succes", true);
    }
    @Override
    public Commande Modifier(Commande commande) {
        return commandeRepository.findById(commande.getId())
                .map(p->{
                    p.setRestaurant(commande.getRestaurant());
                    return commandeRepository.save(p);
                }).orElseThrow(() -> new RuntimeException("commande non trouvé !"));
    }
    @Override
    public List<Commande> Afficher() {
        return commandeRepository.findAll();
    }


    @Override
    public List<java.util.Map<String, Object>> getCommandeByUser() {
        // Obtenir l'utilisateur connecté à partir de l'objet Authentication
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        // Obtenir l'utilisateur à partir de la base de données en fonction de l'username
        Optional<User> userOptional = userRepository.findByEmail(currentUsername);
        List<Commande> commandes = commandeRepository.findByUser(userOptional.get());
        List<java.util.Map<String, Object>> result = new ArrayList<>();

        for (Commande commande : commandes) {
            Map<String, Object> commandeMap = new HashMap<>();
            commandeMap.put("id", commande.getId());
            commandeMap.put("restaurant", commande.getRestaurant());
            // Ajoutez d'autres champs si nécessaire

            result.add(commandeMap);
        }

        return result;
    }


    @Override
    public Object Ajouter(Commande commande) {
        // Obtenir l'utilisateur connecté à partir de l'objet Authentication
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        // Obtenir l'utilisateur à partir de la base de données en fonction de l'username
        Optional<User> userOptional = userRepository.findByEmail(currentUsername);
        if (userOptional.isPresent()) {
            commandeRepository.save(commande);
            return new MessageResponse("Ajouter avec succes", true);
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new MessageResponse("Connaissance non trouvé", false));
        }
    }

    @Override
    public Commande CommandeId(Long id_Commande) {
        return commandeRepository.findById(id_Commande).get();
    }

    @Override
    public MessageResponse modifierCommande(Long id, Restaurant restaurant) {
        Commande commande = new Commande();
        commande.setId(id);
        commande.setRestaurant(restaurant);

        Modifier(commande);

        return new MessageResponse("Commande  Modifie avec succes", true);
    }
}
