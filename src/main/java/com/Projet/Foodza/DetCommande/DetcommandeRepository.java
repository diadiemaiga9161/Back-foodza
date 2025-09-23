package com.Projet.Foodza.DetCommande;

import com.Projet.Foodza.utilisateur.User.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DetcommandeRepository extends JpaRepository<Detcommande, Long> {

    List<Detcommande> findByUser(User user);
}
