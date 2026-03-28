package ma.ens.security.web;

// Issam : Imports Spring Security et Thymeleaf
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Issam : Contrôleur pour la gestion des pages OAuth2
 * Auteur : Issam ABOUSSAKKINE
 */
@Controller
public class HomeController {

    /**
     * Issam : Page d'accueil
     * @return Nom de la vue index.html
     */
    @GetMapping("/")
    public String home() {
        return "index";
    }

    /**
     * Issam : Page de profil utilisateur
     * Récupère les informations du compte Google connecté
     * @param model Modèle pour la vue
     * @param user Utilisateur OAuth2 injecté automatiquement par Spring
     * @return Nom de la vue profile.html
     */
    @GetMapping("/profile")
    public String profile(Model model, @AuthenticationPrincipal OAuth2User user) {

        // Issam : Vérifie si l'utilisateur est connecté
        if (user != null) {
            // Issam : Récupération du nom Google
            model.addAttribute("name", user.getAttribute("name"));
            // Issam : Récupération de l'email Google
            model.addAttribute("email", user.getAttribute("email"));
            // Issam : Récupération de la photo de profil Google
            model.addAttribute("picture", user.getAttribute("picture"));
        }

        return "profile";
    }
}