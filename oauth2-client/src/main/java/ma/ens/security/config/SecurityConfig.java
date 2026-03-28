package ma.ens.security.config;

// Issam : Imports Spring Security
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Issam : Configuration de sécurité OAuth2
 * Auteur : Issam ABOUSSAKKINE
 */
@Configuration
public class SecurityConfig {

    /**
     * Issam : Configuration de la chaîne de filtres de sécurité
     * @param http Configuration HTTP
     * @return SecurityFilterChain configuré
     * @throws Exception En cas d'erreur
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Issam : Configuration des autorisations
                .authorizeHttpRequests(auth -> auth
                        // Issam : Pages publiques accessibles sans authentification
                        .requestMatchers("/", "/login**", "/css/**").permitAll()
                        // Issam : Toutes les autres pages nécessitent une authentification
                        .anyRequest().authenticated()
                )
                // Issam : Activation du login OAuth2
                .oauth2Login(oauth2 -> oauth2
                        // Issam : Page de login personnalisée
                        .loginPage("/login")
                        // Issam : Redirection après connexion réussie
                        .defaultSuccessUrl("/profile", true)
                )
                // Issam : Configuration de la déconnexion
                .logout(logout -> logout
                        // Issam : Redirection après déconnexion
                        .logoutSuccessUrl("/")
                        // Issam : Invalider la session HTTP
                        .invalidateHttpSession(true)
                        // Issam : Effacer l'authentification
                        .clearAuthentication(true)
                        // Issam : Supprimer le cookie de session
                        .deleteCookies("JSESSIONID")
                );

        return http.build();
    }
}