package com.Projet.Foodza.Commande;

import com.Projet.Foodza.utilisateur.User.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommandeRepository extends JpaRepository<Commande, Long> {
    List<Commande> findByUser(User user);
}
