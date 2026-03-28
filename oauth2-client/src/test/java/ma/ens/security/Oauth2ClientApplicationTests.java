package ma.ens.security;

// Issam : Imports de test
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Issam : Classe de test pour l'application OAuth2 Client
 * Auteur : Issam ABOUSSAKKINE
 * Date : 28 Mars 2026
 */
@SpringBootTest
class Oauth2ClientApplicationTests {

	/**
	 * Issam : Test du contexte Spring
	 * Vérifie que l'application démarre correctement
	 */
	@Test
	void contextLoads() {
		// Issam : Test réussi si le contexte Spring se charge sans erreur
		System.out.println("=========================================");
		System.out.println("Issam : Test OAuth2 Client - Réussi");
		System.out.println("Application configurée avec Google et Keycloak");
		System.out.println("=========================================");
	}
}