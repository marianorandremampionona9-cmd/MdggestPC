# MadaGestion pour Windows — version 1.3.0 (portage terminé)

Version bureau (Windows) de MadaGestion, portée **étape par étape** depuis l'application Android.
Le code métier (comptabilité, factures, stock, rapports) et la base de données (Room/SQLite) sont les **mêmes** que sur Android.

## Fonctions disponibles (toutes celles de la version Android 0.4.0)

- Accueil : chiffres clés et contrôles
- Ventes et achats : factures, avoirs, frais annexes, paiement au comptant, retour de marchandises
- Règlements, imputations, avances clients et fournisseurs
- Tiers : fiche, compte du tiers, frais, ristournes
- Stocks (coût moyen pondéré)
- Comptabilité : écritures, plan comptable, périodes, contrepassation, situation initiale
- Rapports : balance, grand livre, résultat, situation ; export **Excel** et **CSV** (boîte « Enregistrer sous »)
- Contrôles d'intégrité, journal d'audit, correspondance des comptes
- Sauvegarde de la base

## Comment obtenir l'installateur

1. Dans votre dépôt GitHub (`apkgest`), envoyez **les deux éléments de ce dossier** à la racine :
   - le dossier `.github` (il contient `workflows/desktop.yml`) ;
   - le dossier `desktop`.
   Votre application Android n'est pas modifiée.
2. Onglet **Actions** > « Installateur Windows MadaGestion » : la compilation démarre toute seule (ou bouton *Run workflow*). Comptez 10 à 15 minutes la première fois.
3. Quand c'est vert, ouvrez l'exécution et téléchargez l'artefact **MadaGestion-Windows-1.3.0**. Il contient :
   - `MadaGestion-Installateur-1.3.0.exe` : l'installateur (à utiliser en priorité) ;
   - `MadaGestion-Installateur-1.3.0.msi` : même chose, format MSI (déploiement en entreprise) ;
   - `MadaGestion-Portable-1.3.0.zip` : version sans installation, à décompresser puis lancer `MadaGestion.exe`.
4. Lancez l'installateur. Il est installé pour votre session (pas de droits administrateur), avec raccourci dans le menu Démarrer. Windows peut afficher « éditeur inconnu » : c'est normal tant que l'installateur n'est pas signé avec un certificat payant.

## Où sont vos données

`%APPDATA%\MadaGestion\madagestion.db` (dossier de votre profil Windows). Désinstaller ou mettre à jour le logiciel ne l'efface pas.
Réglages > « Sauvegarder la base de données » en fait une copie où vous voulez.

## Si la compilation échoue

Ouvrez l'étape en rouge dans Actions et copiez-moi les dernières lignes du journal : je corrige.

## À savoir

- La base Windows est neuve : elle ne lit pas celle du téléphone (import possible plus tard).
- Comme sur Android : pas de restauration d'une sauvegarde depuis l'application (copier le fichier `.db` dans `%APPDATA%\MadaGestion`, logiciel fermé).
- Raccourci : **Alt + flèche gauche** revient à l'écran précédent.
- Numéro de version : `desktop/build.gradle.kts` (`appVersion`) et `AppInfo.kt` doivent rester identiques.
