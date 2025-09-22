package com.Projet.Foodza.Restaurant;

import com.Projet.Foodza.utilisateur.User.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
    List<Restaurant> findByUser(User user);

}
