package com.Projet.Foodza.Restaurant;

import com.Projet.Foodza.Message.MessageResponse;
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
public class RestaurantImple implements RestaurantService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Override
    public MessageResponse Supprimer(Long id_Restaurant) {
        return null;
    }

    @Override
    public Restaurant Modifier(Restaurant restaurant) {
        return restaurantRepository.findById(restaurant.getId())
                .map(p->{
                    p.setNom(restaurant.getNom());
                    p.setAdresse(restaurant.getAdresse());
                    p.setHoraires(restaurant.getHoraires());
//                    p.setMenus(restaurant.getMenus());
                    return restaurantRepository.save(p);
                }).orElseThrow(() -> new RuntimeException("Restaurant non trouvé !"));
    }

    @Override
    public List<Restaurant> Afficher() {
        return restaurantRepository.findAll();
    }

    @Override
    public List<Restaurant> getRestaurantByUser(User user) {
        return List.of();
    }

    @Override
    public List<Map<String, Object>> getRestaurantlByUser() {
        return List.of();
    }

    @Override
    public List<java.util.Map<String, Object>> getRestaurantByUser() {
        // Obtenir l'utilisateur connecté à partir de l'objet Authentication
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        // Obtenir l'utilisateur à partir de la base de données en fonction de l'username
        Optional<User> userOptional = userRepository.findByEmail(currentUsername);
        List<Restaurant> restaurants = restaurantRepository.findByUser(userOptional.get());
        List<java.util.Map<String, Object>> result = new ArrayList<>();

        for (Restaurant restaurant : restaurants) {
            java.util.Map<String, Object> restaurantMap = new HashMap<>();
//          restaurantMap.put("id", restaurant.getId());
            restaurantMap.put("nom", restaurant.getNom());
            restaurantMap.put("adresse", restaurant.getAdresse());
            restaurantMap.put("horaires", restaurant.getHoraires());
//            restaurantMap.put("menu", restaurant.getMenus());
            // Ajoutez d'autres champs si nécessaire

            result.add(restaurantMap);
        }

        return result;
    }

    @Override
    public Object Ajouter(String nom, String adresse, String horaires) {
        // Obtenir l'utilisateur connecté à partir de l'objet Authentication
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        // Obtenir l'utilisateur à partir de la base de données en fonction de l'username
        Optional<User> userOptional = userRepository.findByEmail(currentUsername);

        if (userOptional.isPresent()) {
            Restaurant restaurant = new Restaurant();
            restaurant.setNom(nom);
            restaurant.setAdresse(adresse);
            restaurant.setHoraires(horaires);
//            restaurant.setMenus(menus);
            restaurant.setUser(userOptional.get());

            restaurantRepository.save(restaurant);
            return new MessageResponse("Restaurant ajouter avec succes", true);
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new MessageResponse("Utilisateur non trouvé", false));
        }

    }

    @Override
    public Restaurant RestaurantparId(Long id_Restaurant) {
        return restaurantRepository.findById(id_Restaurant).get();
    }

    @Override
    public MessageResponse modifierRestaurant(Long id, String nom, String adresse, String horaires) {
        Restaurant restaurant = new Restaurant();
        restaurant.setId(id);
        restaurant.setNom(nom);
        restaurant.setAdresse(adresse);
        restaurant.setHoraires(horaires);
//        restaurant.setMenus(menus);
        Modifier(restaurant);
        return new MessageResponse("Restaurant modifie avec succes", true);
    }


}
