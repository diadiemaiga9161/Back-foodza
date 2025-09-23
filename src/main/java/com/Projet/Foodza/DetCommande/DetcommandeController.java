package com.Projet.Foodza.DetCommande;

import com.Projet.Foodza.Message.MessageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:63592"}, maxAge = 3600, allowCredentials="true")
@RestController
@RequestMapping("api/detcommande")
public class DetcommandeController {

    @Autowired
    private DetcommandeService detcommandeService;

    @GetMapping("/afficher")
    public List<Map<String, Object>> Afficher(){
        return detcommandeService.getDetcommandeByUser();
    }


    @GetMapping("/voirs")
    public  List<Map<String, Object>> voir(){
        return detcommandeService.getDetcommandeByUser();
    }


    @PostMapping("/ajouter")
    public Object Ajouter (@RequestBody Detcommande detcommande) throws IOException {
        return detcommandeService.Ajouter(detcommande);
    }


    @PutMapping("/modifier")
    public MessageResponse modifier(@RequestBody Detcommande detcommande) {
        detcommandeService.Modifier(detcommande);
        return new MessageResponse("Detcommande  Modifie avec succes", true);
    }

    @DeleteMapping("/supprimer/{id}")
    public MessageResponse Supprimer(@PathVariable("id_detcommande") Long id_detcommande){
        return detcommandeService.Supprimer(id_detcommande);
    }
}
