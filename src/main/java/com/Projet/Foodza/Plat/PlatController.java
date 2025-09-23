package com.Projet.Foodza.Plat;

import com.Projet.Foodza.Message.MessageResponse;
import com.Projet.Foodza.Restaurant.Menus.Menus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:63592"}, maxAge = 3600, allowCredentials="true")
@RestController
@RequestMapping("api/plat")
public class PlatController {

    @Autowired
    private PlatService platService;

    @PostMapping("/ajouter")
    public Object ajouter(@RequestBody Plat plat) {
        return platService.Ajouter(plat);
    }

    @GetMapping("/afficher")
    public List<Plat> afficher() {
        return platService.Afficher();
    }

    @GetMapping("/afficher/{id}")
    public Plat afficherParId(@PathVariable Long id) {
        return platService.AfficherParId(id);
    }

    @PutMapping("/modifier")
    public Plat modifier(@RequestBody Plat plat) {
        return platService.Modifier(plat);
    }

    @DeleteMapping("/supprimer/{id}")
    public MessageResponse supprimer(@PathVariable Long id) {
        return platService.Supprimer(id);
    }

    @PutMapping("/modifierMenu/{id}")
    public MessageResponse modifierMenu(
            @PathVariable Long id,
            @RequestParam String titre,
            @RequestParam String description,
            @RequestBody Menus menus
    ) {
        return platService.modifierMenus(id, titre, description, menus);
    }
}
