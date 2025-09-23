package com.Projet.Foodza.Commande;

import com.Projet.Foodza.Message.MessageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:63592"}, maxAge = 3600, allowCredentials="true")
@RestController
@RequestMapping("api/commnande")
public class CommandeController {

    @Autowired
    private CommandeService commandeService;

    @GetMapping("/afficher")
    public List<Map<String, Object>> Afficher(){
        return commandeService.getCommandeByUser();
    }


    @GetMapping("/voirs")
    public  List<Map<String, Object>> voir(){
        return commandeService.getCommandeByUser();
    }


    //AJOUTER Une commande
    @PostMapping("/ajouter")
    public Object Ajouter (@RequestBody Commande commande) throws IOException {
        return commandeService.Ajouter(commande);
    }

    //MODIFIER UNE EXPERIENCE
//    @PreAuthorize("hasRole('ADMIN')") qui veut dire seule l'admin peut joue sur cette fonction
    @PutMapping("/modifier")
    public MessageResponse modifier(@RequestBody Commande commande) {
        commandeService.Modifier(commande);
        return new MessageResponse("Commande  Modifie avec succes", true);
    }

    //SUPPRIMER UNE Commande
    //@PreAuthorize("hasRole('ADMIN')") qui veut dire seule l'admin peut joue sur cette fonction
    @DeleteMapping("/supprimer/{id}")
    public MessageResponse Supprimer(@PathVariable("id_commande") Long id_commande){
        return commandeService.Supprimer(id_commande);
    }
}
