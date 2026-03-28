# TP OAuth2 Client avec Google et Keycloak

# Objectif du TP

Mettre en place une authentification OAuth2 avec :

    1.Google (fournisseur externe)

    2.Keycloak (fournisseur local)

# Fonctionnalités

    ✅ Authentification avec Google OAuth2

    ✅ Authentification avec Keycloak (local)

    ✅ Récupération des informations utilisateur (nom, email, photo)

    ✅ Affichage du profil

    ✅ Gestion de la déconnexion

    ✅ Interface utilisateur avec Thymeleaf


# Structure du projet

<img width="614" height="890" alt="image" src="https://github.com/user-attachments/assets/2b562efd-c8e0-4ddc-92ec-3ac9b9ae88ea" />

# Configuration OAuth2
Google : OAuth2

Client ID	: 239147632542-9vg9gupa9t9h72uod8osm415o1rrc4gs.apps.googleusercontent.com

Redirect URI :	http://localhost:9093/login/oauth2/code/google

Scopes:	openid, profile, emai

# Keycloak

Realm:	 ens-realm

Client ID:	spring-oauth-client

Client Secret:	HzNGIN9YNHTUEigMi6Iqj7feWEmGZpBl

Redirect URI:	http://localhost:9093/login/oauth2/code/keycloak

Keycloak URL: http://localhost:9094

## 1. Configuration Google Cloud Console

<img width="1919" height="908" alt="Capture d&#39;écran 2026-03-28 205232" src="https://github.com/user-attachments/assets/3f3e1020-09bb-47ba-a74a-8e0d4772ce7a" />

2. Page de connexion Google

<img width="1919" height="963" alt="Capture d&#39;écran 2026-03-28 211057" src="https://github.com/user-attachments/assets/31563f3f-b3b8-487f-a992-23fd6d1bc5c3" />

<img width="1919" height="966" alt="Capture d&#39;écran 2026-03-28 211401" src="https://github.com/user-attachments/assets/2cb87b44-eb85-4426-951d-3243e6a346ba" />

3.Page d'accueil

<img width="1919" height="964" alt="Capture d&#39;écran 2026-03-28 213524" src="https://github.com/user-attachments/assets/a2ee5e53-c0b3-4f10-8ff6-2d465690e252" />

4.Page de connexion Keycloak

<img width="1919" height="964" alt="Capture d&#39;écran 2026-03-28 213524" src="https://github.com/user-attachments/assets/ef5c8058-bbc5-4aa6-9fde-236d8753b04f" />

6.Profil Google

<img width="1916" height="963" alt="Capture d&#39;écran 2026-03-28 213542" src="https://github.com/user-attachments/assets/896c663f-605c-406c-89f5-17f61959b430" />


