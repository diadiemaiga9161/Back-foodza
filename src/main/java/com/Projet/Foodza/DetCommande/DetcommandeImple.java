package com.Projet.Foodza.DetCommande;

import com.Projet.Foodza.Commande.Commande;
import com.Projet.Foodza.Message.MessageResponse;
import com.Projet.Foodza.Plat.Plat;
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
public class DetcommandeImple  implements  DetcommandeService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private  DetcommandeRepository detcommandeRepository;

    @Override
    public MessageResponse Supprimer(Long id_detcommande) {
        detcommandeRepository.deleteById(id_detcommande);
        return new MessageResponse("Detcommande Supprime avec succes", true);
    }
    @Override
    public Detcommande Modifier(Detcommande detcommande) {
        return detcommandeRepository.findById(detcommande.getId())
                .map(p->{
                    p.setCommande(detcommande.getCommande());
                    p.setPlat(detcommande.getPlat());
                    p.setQuantite(detcommande.getQuantite());
                    p.setPrix(detcommande.getPrix());
                    return detcommandeRepository.save(p);
                }).orElseThrow(() -> new RuntimeException("detcommande non trouvé !"));
    }
    @Override
    public List<Detcommande> Afficher() {
        return detcommandeRepository.findAll();
    }

    @Override
    public List<Map<String, Object>> getDetcommandeByUser() {
        // Obtenir l'utilisateur connecté à partir de l'objet Authentication
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        // Obtenir l'utilisateur à partir de la base de données en fonction de l'username
        Optional<User> userOptional = userRepository.findByEmail(currentUsername);
        List<Detcommande> detcommandes = detcommandeRepository.findByUser(userOptional.get());
        List<java.util.Map<String, Object>> result = new ArrayList<>();

        for (Detcommande detcommande : detcommandes) {
            Map<String, Object>detcommandesMap = new HashMap<>();
            detcommandesMap.put("id", detcommande.getId());
            detcommandesMap.put("quantite", detcommande.getQuantite());
            detcommandesMap.put("prix",detcommande.getPrix());
            detcommandesMap.put("commande",detcommande.getCommande());
            detcommandesMap.put("plat",detcommande.getPlat());
            result.add(detcommandesMap);
        }

        return result;
    }


    @Override
    public Object Ajouter(Detcommande detcommande) {
        // Obtenir l'utilisateur connecté à partir de l'objet Authentication
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        // Obtenir l'utilisateur à partir de la base de données en fonction de l'username
        Optional<User> userOptional = userRepository.findByEmail(currentUsername);
        if (userOptional.isPresent()) {
            detcommandeRepository.save(detcommande);
            return new MessageResponse("Ajouter avec succes", true);
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new MessageResponse("Detcommande non trouvé", false));
        }
    }

    @Override
    public Detcommande DetcommandeId(Long id_Detcommande) {
        return detcommandeRepository.findById(id_Detcommande).get();
    }

    @Override
    public MessageResponse modifierDetcommande(Long id, String quantite, String prix, Commande commande, Plat plat) {
        Detcommande detcommande = new Detcommande();
        detcommande.setId(id);
        detcommande.setQuantite(quantite);
        detcommande.setPrix(prix);
        detcommande.setCommande(commande);
        detcommande.setPlat(plat);

        Modifier(detcommande);

        return new MessageResponse("Detcommande  Modifie avec succes", true);
    }
}
