package com.leafvibe.leafconference

import androidx.compose.ui.graphics.Color

object AppConfig {
    const val name = "LeafConference"
    const val version = "0.3.0"
    const val tagline = "Conférences, présentations et programme personnel"
    const val glyph = "🎤"
    const val prefsName = "leafconference_local"
    const val legacyKey = "entries"
    const val legacyKind = "simple"
    const val thirdTheme = "Scène"
    const val searchHint = "Rechercher une conférence, un orateur, un lieu…"
    const val addLabel = "Ajouter"
    const val addTitle = "Ajouter au programme"
    const val addHint = "Une conférence à suivre, une présentation à donner, un orateur, un lieu ou une tâche de préparation : tout ton événement au même endroit, hors ligne."
    const val activeLabel = "au programme"
    const val hasToggle = true
    const val toggleLabel = "Dans mon programme personnel"
    const val hasValue = true
    const val valueLabel = "Durée"
    const val valueUnit = "min"
    const val valueMin = 0.0
    const val valueMax = 480.0
    const val extraLabel = "Lien, inscription ou salle"
    const val subLabel = "Orateur, date ou lieu"
    const val extraTitle = "⏱ Minuteur de présentation"
    val darkBg = Color(0xFF14202B)
    val darkPanel = Color(0xFF1E2E3D)
    val accents = listOf(Color(0xFFF4A261), Color(0xFF2A9D8F), Color(0xFFE76F51),
        Color(0xFF38BDF8), Color(0xFFA78BFA), Color(0xFF4ADE80))
    val categories = listOf("Programme", "Présentations", "Professionnel", "Éducation",
        "Culture", "Technologie", "Association", "Orateurs", "Lieux & logistique",
        "Préparation", "Questions & débats", "Personnel", "Ateliers", "Réseau & contacts", "Budget & voyage", "Après l'événement")
    val statuses = listOf("Confirmé", "À préparer", "Idée", "Terminé")
    const val territory = "Territoire : tout l'événement parlé — conférences à suivre, programme personnel, présentations à donner (minuteur, prompteur), orateurs, lieux, logistique, préparation et questions. Distinct d'un agenda général : ici, c'est la scène et le public."
    const val limits = "Limite honnête : pas d'inscription ni de billetterie intégrées, et pas de rappels système pour l'instant ; le lien d'inscription se met dans la fiche et s'ouvre depuis le détail. Le minuteur et le prompteur fonctionnent hors ligne, écran allumé pendant la présentation."

    val quickAdds = listOf(
        Triple("Nouvelle conférence", "Programme", "Lieu et date"),
        Triple("Ma présentation", "Présentations", "Durée visée"),
        Triple("Question à poser", "Questions & débats", "À quel orateur"),
        Triple("Contact rencontré", "Réseau & contacts", "Où et quand"),
        Triple("Atelier à suivre", "Ateliers", "Niveau"))

    fun categoryGlyph(category: String): String = when (category) {
        "Programme" -> "🗓"; "Présentations" -> "🎤"; "Professionnel" -> "💼"
        "Éducation" -> "🎓"; "Culture" -> "🎭"; "Technologie" -> "💻"
        "Association" -> "🤝"; "Orateurs" -> "🗣"; "Lieux & logistique" -> "📍"
        "Préparation" -> "✅"; "Questions & débats" -> "❓"; "Ateliers" -> "🛠"; "Réseau & contacts" -> "🤝"; "Budget & voyage" -> "🧳"; "Après l'événement" -> "📬"; else -> "🎤"
    }

    private fun s(id: Long, title: String, cat: String, sub: String, desc: String,
                  tags: String, status: String, on: Boolean, value: Double) = LeafItem(
        id = 2000 + id, title = title, category = cat, sub = sub, desc = desc,
        tags = tags.split(",").map { it.trim() }, status = status, on = on,
        value = value, updated = 2000 + id, seed = true)

    fun seeds(): List<LeafItem> = listOf(
        s(1, "Conférence d'ouverture", "Programme", "Grand amphithéâtre", "Le mot de bienvenue et les grandes idées de la journée. Arrive 15 minutes en avance pour une bonne place.", "ouverture,keynote", "Confirmé", true, 45.0),
        s(2, "Table ronde : l'avenir du métier", "Programme", "Salle B", "Plusieurs intervenants débattent, questions du public à la fin. Prépare une question courte.", "débat,questions", "À préparer", true, 60.0),
        s(3, "Atelier pratique en petit groupe", "Programme", "Salle atelier", "On manipule, on essaie, on repart avec quelque chose de concret. Apporte de quoi noter.", "atelier,pratique", "Idée", false, 90.0),
        s(4, "Session questions-réponses", "Programme", "Grand amphithéâtre", "Le moment pour poser la question que tu n'as pas osé poser pendant les talks.", "questions", "Idée", false, 30.0),
        s(5, "Mon pitch de 5 minutes", "Présentations", "À répéter à voix haute", "Une accroche, un problème, une solution, une preuve, un appel à l'action. Chronomètre-toi avec le minuteur ci-dessus.", "pitch,scène", "À préparer", true, 5.0),
        s(6, "Présentation de projet (20 min)", "Présentations", "Slides + démo", "Structure : contexte 3 min, démo 10 min, résultats 4 min, questions 3 min. Prépare un plan B sans internet.", "projet,démo", "À préparer", true, 20.0),
        s(7, "Exposé scolaire ou universitaire", "Présentations", "Devant la classe", "Introduction qui annonce le plan, une idée par slide, conclusion qui répond à la problématique.", "exposé,école", "Idée", false, 10.0),
        s(8, "Discours de remerciement", "Présentations", "Événement associatif", "Court, sincère, des noms cités, une anecdote, et on termine sur l'avenir.", "discours", "Idée", false, 3.0),
        s(9, "Réunion d'équipe : point d'avancement", "Professionnel", "Au bureau", "Ce qui est fait, ce qui bloque, ce qu'on décide. Un ordre du jour envoyé avant.", "réunion,travail", "Confirmé", true, 30.0),
        s(10, "Salon professionnel", "Professionnel", "Parc des expositions", "Badge, carte de visite ou QR code, liste des stands à voir en priorité.", "salon,réseau", "Idée", false, 240.0),
        s(11, "Webinaire en ligne", "Professionnel", "En visio", "Teste micro et caméra avant, garde le lien dans la fiche, prends des notes pendant.", "visio,en ligne", "À préparer", false, 60.0),
        s(12, "Cours magistral", "Éducation", "Amphithéâtre", "Écoute active : note les exemples, pas tout le texte des slides.", "cours,notes", "Confirmé", true, 120.0),
        s(13, "Conférence TEDx locale", "Culture", "Théâtre municipal", "Des idées courtes et marquantes, 18 minutes maximum par intervenant.", "tedx,idées", "Idée", false, 180.0),
        s(14, "Rencontre d'auteur", "Culture", "Librairie ou médiathèque", "Présentation du livre, lecture d'un extrait, dédicaces à la fin.", "livre,auteur", "Idée", false, 60.0),
        s(15, "Visite guidée commentée", "Culture", "Musée", "Le guide raconte ce que les cartels ne disent pas. Questions bienvenues.", "musée,visite", "Idée", false, 75.0),
        s(16, "Meetup développeurs", "Technologie", "Espace de coworking", "Talks courts, démos, et les discussions informelles qui valent de l'or.", "dev,meetup", "À préparer", true, 120.0),
        s(17, "Conférence intelligence artificielle", "Technologie", "Centre de congrès", "État de l'art, démos en direct, limites et questions éthiques.", "ia,tech", "Idée", false, 90.0),
        s(18, "Assemblée générale", "Association", "Salle des fêtes", "Rapport moral, budget, votes. Prépare tes questions à l'avance.", "ag,vote", "Confirmé", true, 120.0),
        s(19, "Réunion de bénévoles", "Association", "Local associatif", "Qui fait quoi pour le prochain événement, délais et contacts.", "bénévoles,organisation", "À préparer", false, 60.0),
        s(20, "Orateur à suivre", "Orateurs", "Note son nom ici", "Pourquoi tu veux l'entendre, ses sujets, et ce que tu retiens après coup dans tes notes personnelles.", "orateur,suivi", "Idée", false, 0.0),
        s(21, "Modérateur de table ronde", "Orateurs", "Rôle clé", "Il distribue la parole, relance, et protège le temps. À remercier après.", "animation,débat", "Idée", false, 0.0),
        s(22, "Repérer les salles", "Lieux & logistique", "Plan du lieu", "Où sont l'accueil, les salles, les toilettes, les prises pour charger le téléphone ?", "plan,pratique", "À préparer", true, 0.0),
        s(23, "Trajet et stationnement", "Lieux & logistique", "Transport", "Itinéraire, heure de départ avec marge, plan B si le train est annulé.", "transport", "À préparer", false, 0.0),
        s(24, "Badge et inscription", "Lieux & logistique", "Accueil", "Confirmation d'inscription dans le téléphone, pièce d'identité si demandée.", "badge,inscription", "À préparer", false, 0.0),
        s(25, "Préparer mes slides", "Préparation", "La veille au plus tard", "Une idée par slide, gros caractères, images plutôt que paragraphes. Exporte une copie PDF de secours.", "slides,préparation", "À préparer", true, 0.0),
        s(26, "Répéter à voix haute", "Préparation", "Avec le minuteur", "Trois répétitions chronométrées valent mieux qu'une relecture silencieuse. Filme-toi une fois.", "répétition,scène", "À préparer", true, 0.0),
        s(27, "Vérifier le matériel", "Préparation", "Câbles et adaptateurs", "HDMI, adaptateur USB-C, clicker, piles, clé USB avec les slides, chargeur.", "matériel,câbles", "À préparer", false, 0.0),
        s(28, "Préparer les questions du public", "Préparation", "Anticiper", "Liste les 5 questions probables et une réponse courte pour chacune.", "questions,anticipation", "Idée", false, 0.0),
        s(29, "Tenue et arrivée en avance", "Préparation", "Le jour J", "Arriver 30 minutes avant, tester le micro et l'écran, respirer.", "jour j,scène", "Idée", false, 0.0),
        s(30, "Question à poser en conférence", "Questions & débats", "Courte et précise", "Une seule question, pas un discours. Note-la ici pour ne pas l'oublier au micro.", "question,micro", "Idée", false, 0.0),
        s(31, "Sujet de débat à proposer", "Questions & débats", "Pour une prochaine fois", "Une question qui divise gentiment et fait réfléchir tout le monde.", "débat,idée", "Idée", false, 0.0),
        s(32, "Retours après ma présentation", "Questions & débats", "À chaud", "Ce qui a marché, ce qui a coincé, une chose à changer la prochaine fois.", "retour,progression", "Idée", false, 0.0),
        s(33, "Conférence à revoir en vidéo", "Programme", "Replay", "Le lien du replay dans la fiche, et tes notes avec les minutages importants.", "replay,vidéo", "Idée", false, 60.0),
        s(34, "Idée de conférence à donner", "Présentations", "Un jour, sur scène", "Le sujet que tu connais mieux que personne. Note l'accroche dès qu'elle te vient.", "idée,scène", "Idée", false, 15.0)
    ,
        s(101, "Plan de présentation en 4 temps", "Présentations", "Structure", "Accroche (10 %), problème (30 %), solution (40 %), conclusion et appel (20 %) : le minuteur découpe ton temps ainsi.", "structure,plan", "À préparer", false, 20.0),
        s(102, "Pitch d'une minute", "Présentations", "Format éclair", "Qui tu es, le problème, ta solution, ce que tu demandes : quatre phrases, répétées jusqu'à tenir en 60 secondes.", "pitch,rapide", "À préparer", false, 1.0),
        s(103, "Questions flash du public", "Questions & débats", "Préparation", "Les 5 questions les plus probables et une réponse courte pour chacune, avant de monter sur scène.", "questions,public", "Idée", false, 10.0),
        s(104, "Atelier : repartir avec un livrable", "Ateliers", "Pratique", "En atelier, vise une chose concrète produite sur place plutôt que des notes sur tout.", "atelier,pratique", "Idée", false, 90.0),
        s(105, "Contacts à relancer sous 48 h", "Réseau & contacts", "Suivi", "Un message court dans les deux jours : merci, un point précis de la conversation, une suite possible.", "contacts,relance", "À préparer", false, 5.0),
        s(106, "Carte de visite et QR code", "Réseau & contacts", "Échange", "Un QR code vers tes coordonnées vaut mieux qu'une pile de cartes perdues.", "contacts,qr", "Confirmé", true, 0.0),
        s(107, "Budget de l'événement", "Budget & voyage", "Dépenses", "Transport, repas, hébergement, inscription : note le réel à côté du prévu pour la prochaine fois.", "budget,dépenses", "À préparer", false, 0.0),
        s(108, "Plan B transport", "Budget & voyage", "Logistique", "Un train de secours, un covoiturage possible, arriver la veille si tu présentes le matin.", "transport,secours", "Idée", false, 0.0),
        s(109, "Sauvegarde des slides en 3 endroits", "Préparation", "Sécurité", "Ordinateur, clé USB et envoi à toi-même par e-mail : la panne classique ne doit rien coûter.", "slides,sauvegarde", "À préparer", false, 5.0),
        s(110, "Tester le micro et le pointeur", "Préparation", "Matériel", "Arriver 30 minutes avant, tester micro, pointeur, adaptateur HDMI et le son des vidéos.", "matériel,test", "À préparer", false, 15.0),
        s(111, "Prise de notes Cornell", "Programme", "Méthode", "Notes à droite, mots-clés à gauche, résumé en bas : relisible en deux minutes le soir même.", "notes,méthode", "Idée", false, 0.0),
        s(112, "Choisir ses sessions sans tout vouloir", "Programme", "Arbitrage", "Trois sessions prioritaires par jour maximum, le reste en bonus : la fatigue ruine les fins de journée.", "programme,choix", "Idée", false, 0.0),
        s(113, "Bilan à chaud le soir même", "Après l'événement", "Retour", "Trois idées retenues, deux contacts, une chose à appliquer dès cette semaine.", "bilan,retour", "Idée", false, 15.0),
        s(114, "Partager un compte rendu", "Après l'événement", "Transmission", "Un résumé d'une page pour l'équipe ou les absents, avec les liens des replays.", "compte rendu,partage", "Idée", false, 30.0),
        s(115, "Accessibilité de la salle", "Lieux & logistique", "Accès", "Entrées, ascenseurs, boucle magnétique, places assises : vérifier avant, pas sur place.", "accessibilité,salle", "À préparer", false, 0.0),
        s(116, "Orateur : préparer son introduction", "Orateurs", "Présentation", "Trois phrases pour présenter l'orateur sans lire son CV entier.", "orateur,introduction", "Idée", false, 3.0),
        s(117, "Débat : reformuler avant de répondre", "Questions & débats", "Écoute", "Reformuler la question montre qu'on a compris et donne trois secondes pour réfléchir.", "débat,écoute", "Idée", false, 0.0),
        s(118, "Webinaire : cadre et lumière", "Technologie", "Visio", "Caméra à hauteur des yeux, lumière de face, fond simple, micro casque plutôt que micro de la pièce.", "visio,image", "Confirmé", true, 0.0)
    )
}
