package com.Projet.Foodza.Restaurant;

import com.Projet.Foodza.Message.MessageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/restaurant")

public class RestaurantController {
    @Autowired
    private RestaurantService restaurantService;

    //AJOUTER UN Restaurant
    //@PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/ajouter")
    public Object Ajouter(@RequestParam("nom") String nom, @RequestParam("adresse") String adresse,
                          @RequestParam("horaires") String horaires) throws IOException {
        return restaurantService.Ajouter(nom, adresse,horaires);
    }

    //AFFICHER  Restaurant
//    @PreAuthorize("hasRole('ADMIN')")qui veut dire seule l'admin peut joue sur cette fonction
    @GetMapping("/afficher")
    public List<Restaurant> Afficher(){
        return restaurantService.Afficher();
    }


    //AFFICHER  Restaurant par user connecter
    @GetMapping("/voir")
    public  List<Map<String, Object>> voir(){
        return restaurantService.getRestaurantByUser();
    }


    //MODIFIER UN PROJET
//    @PreAuthorize("hasRole('ADMIN')")qui veut dire seule l'admin peut joue sur cette fonction
    @PutMapping("modifier/{id}")
    public ResponseEntity<MessageResponse> modifierProjet(
            @PathVariable Long id,
            @RequestParam("nom") String nom,
            @RequestParam("adresse") String adresse,
            @RequestParam("horaires") String horaires)
//            @RequestParam("menus") Menus menus)
    {
        MessageResponse response = restaurantService.modifierRestaurant(id, nom, adresse, horaires);
        return ResponseEntity.ok(response);
    }

    //SUPPRIMER UN PROJET
//    @PreAuthorize("hasRole('ADMIN')")qui veut dire seule l'admin peut joue sur cette fonction
    @DeleteMapping("/supprimer/{id_restaurant}")
    public MessageResponse Supprimer(@PathVariable("id_restaurant") Long id_restaurant){
        return restaurantService.Supprimer(id_restaurant);
    }

    // LA METHODE PERMETTANT D'AFFICHER UN Restaurant EN FONCTION DE SON ID
    @GetMapping("/restaurantparid/{id_restaurant}")
    public Restaurant AfficherRestaurantParId(@PathVariable Long id_restaurant){
        return restaurantService.RestaurantparId(id_restaurant);
    }

}
