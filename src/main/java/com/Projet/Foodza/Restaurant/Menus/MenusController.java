package com.Projet.Foodza.Restaurant.Menus;

import com.Projet.Foodza.Message.MessageResponse;
import com.Projet.Foodza.Restaurant.Restaurant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:63592"}, maxAge = 3600, allowCredentials="true")
@RestController
@RequestMapping("api/menus")
public class MenusController {
    @Autowired
    private MenusService menusService;

    @GetMapping
    public List<Menus> getAllMenus() {
        return menusService.Afficher();
    }

    @GetMapping("/{id}")
    public Menus getMenuById(@PathVariable Long id) {
        return menusService.AfficherParId(id);
    }

    @PostMapping
    public Object createMenu(@RequestBody Menus menus) {
        return menusService.Ajouter(menus);
    }

    @PutMapping("/{id}")
    public MessageResponse updateMenu(
            @PathVariable Long id,
            @RequestParam String titre,
            @RequestParam String description,
            @RequestBody Restaurant restaurant
    ) {
        return menusService.modifierMenu(id, titre, description, restaurant);
    }

    @DeleteMapping("/{id}")
    public MessageResponse deleteMenu(@PathVariable Long id) {
        return menusService.Supprimer(id);
    }

}
