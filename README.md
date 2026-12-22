# TP 23 — Faire passer la découverte de services d’Eureka à Consul

## Établir le point de comparaison

Ouvrir `ms_rest_template`, le projet du professeur, dans IntelliJ. Démarrer la version initiale avec **Run**. Dans le registre Eureka, vérifier que le client, la voiture et la passerelle sont inscrits avant de basculer vers Consul.

![Version initiale lancée dans IntelliJ](captures/00-intellij-eureka.png)

![Les trois applications dans le registre Eureka](captures/01-avant-eureka.png)

## Démarrer Consul et les modules migrés

Exécuter `consul agent -dev`. L’interface écoute sur 8500 et montre d’abord l’agent seul.

![Catalogue de l’agent Consul avant le démarrage des applications](captures/02-consul-demarre.png)

Dans le projet Maven migré, utiliser Java 17 et les bases MariaDB `Micro_ClientDB` et `carservicedb`. Renseigner `DB_USER` et `DB_PASSWORD` dans les configurations locales. Lancer le client sur 8088, puis le service Voiture et la passerelle sur 8888.

![Client démarré avec la configuration Consul](captures/03-intellij-client.png)

![Service Voiture connecté à MariaDB](captures/04-intellij-voiture.png)

![Passerelle démarrée sur le port 8888](captures/05-intellij-passerelle.png)

## Vérifier la découverte et la route

Le catalogue Consul répertorie le client, la voiture et la passerelle. La fiche du service Client affiche le port de son instance et son contrôle de santé réussi.

![Catalogue Consul après enregistrement des services](captures/03-services-consul.png)

![Instance Client disponible dans Consul](captures/04-sante-service-client.png)

L’appel via la passerelle atteint Voiture en utilisant le catalogue Consul. La réponse de référence montre aussi le client associé à la voiture.

![Réponse Voiture obtenue par la passerelle](captures/05-passerelle-voiture.png)
