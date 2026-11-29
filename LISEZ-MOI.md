# MadaGestion pour Windows — Étape 2 (version 1.1.0)

Version bureau (Windows) de MadaGestion, portée **étape par étape** depuis l'application Android.
Le code métier (comptabilité, factures, stock, rapports) et la base de données (Room/SQLite) sont les **mêmes** que sur Android.

## Où en est le portage

| Étape | Contenu | État |
| --- | --- | --- |
| 1 | Socle : base de données, toute la logique métier, accueil (tableau de bord), paramètres, sauvegarde, **installateur** | livrée |
| 2 | Tiers (clients/fournisseurs), stocks, factures et avoirs, règlements | **Cette livraison** |
| 3 | Comptabilité, plan comptable, écritures, situation initiale | à venir |
| 4 | Rapports, export Excel/CSV, contrôles d'intégrité, finitions | à venir |

Les modules des étapes 3 et 4 affichent pour l'instant « Ce module arrive à l'étape N ».

## Comment obtenir l'installateur

1. Dans votre dépôt GitHub (`apkgest`), envoyez **les deux éléments de ce dossier** à la racine :
   - le dossier `.github` (il contient `workflows/desktop.yml`) ;
   - le dossier `desktop`.
   Votre application Android n'est pas modifiée.
2. Onglet **Actions** > « Installateur Windows MadaGestion » : la compilation démarre toute seule (ou bouton *Run workflow*). Comptez 10 à 15 minutes la première fois.
3. Quand c'est vert, ouvrez l'exécution et téléchargez l'artefact **MadaGestion-Windows-1.1.0**. Il contient :
   - `MadaGestion-Installateur-1.1.0.exe` : l'installateur (à utiliser en priorité) ;
   - `MadaGestion-Installateur-1.1.0.msi` : même chose, format MSI (déploiement en entreprise) ;
   - `MadaGestion-Portable-1.1.0.zip` : version sans installation, à décompresser puis lancer `MadaGestion.exe`.
4. Lancez l'installateur. Il est installé pour votre session (pas de droits administrateur), avec raccourci dans le menu Démarrer. Windows peut afficher « éditeur inconnu » : c'est normal tant que l'installateur n'est pas signé avec un certificat payant.

## Où sont vos données

`%APPDATA%\MadaGestion\madagestion.db` (dossier de votre profil Windows). Désinstaller ou mettre à jour le logiciel ne l'efface pas.
Réglages > « Sauvegarder la base de données » en fait une copie où vous voulez.

## Si la compilation échoue

Ouvrez l'étape en rouge dans Actions et copiez-moi les dernières lignes du journal : je corrige.
Les étapes 1 à 4 sont indépendantes : je ne passerai à la suivante qu'une fois celle-ci validée par vous.

## À savoir

- La base Windows est neuve (elle ne lit pas encore celle du téléphone). Un import/export entre les deux pourra être ajouté en fin de portage.
- Raccourci : **Alt + flèche gauche** revient à l'écran précédent.
- Numéro de version : `desktop/build.gradle.kts` (`appVersion`) et `AppInfo.kt` doivent rester identiques.
