package com.Projet.Foodza.Restaurant.Menus;

import com.Projet.Foodza.utilisateur.User.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenusRepository extends JpaRepository<Menus, Long> {
    List<Menus> findByUser(User user);

}