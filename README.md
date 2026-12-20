# LeafConference

Application Android de préparation de conférences et événements.

- Programme personnel par catégorie.
- Notes de lieu et d’organisation.
- Bibliothèque locale persistante.
- Partage et suppression des événements.

GitHub Actions compile l’APK debug.

## Version 0.2.0 — conférences et présentations complètes

Territoire concentré : conférences à suivre, programme personnel, présentations
à donner, orateurs, lieux et logistique, préparation, questions et débats,
dans une bibliothèque visible dès l'entrée (recherche, catégories, favoris,
récents, aléatoire).

- Minuteur de présentation (3 à 45 min, alertes orange/rouge) et prompteur
  défilant intégrés à l'écran d'accueil.
- Programme personnel : sessions cochées, durée totale, éléments à préparer.
- 34 contenus de départ modifiables (programme, présentations, préparation…).
- Fiches complètes : statut, favori, note, étoiles, durée, lien d'inscription
  ouvrable, partage, duplication.
- Personnalisation : thèmes, couleurs, grille dense, mode sûr.
- Export/import JSON (fusion sans doublons), journal de crash intégré.
- Aucune perte de données : l'ancien format 0.1.0
  (`leafconference_local`/`entries`) est relu exactement et tenu à jour.

Limite honnête : pas de billetterie ni de rappels système ; le lien
d'inscription se met dans la fiche et s'ouvre depuis le détail.

## Version 0.3.0 — plus de fonctions, plus fluide

- Nouvelles catégories, modèles d'ajout rapide et 18 fiches de départ supplémentaires (ajoutées une seule fois à la mise à jour, sans toucher aux fiches existantes ni ressusciter les anciennes graines supprimées).
- Panneau spécial enrichi propre à ce Leaf (voir l'écran d'accueil).
- Fluidité : recherche différée et indexée (cache borné), liste paginée (60 par 60), sauvegarde et import/export en arrière-plan, curseur enregistré au lever du doigt, animations légères, mode calme et sûr.
- Enlevé : l'onglet Ajouter qui doublonnait le bouton +, le pied de territoire en bas de liste (reste dans les Réglages).
- Nouveaux filtres (À moi, Notés), tris (favoris d'abord, valeur ↑), nuage d'étiquettes cliquable, export CSV, copie de la liste, répartition par catégorie, alerte titres en double.
- Installer par-dessus l'ancienne version, sans désinstaller.
