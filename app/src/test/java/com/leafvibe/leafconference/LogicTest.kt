package com.leafvibe.leafconference

import org.junit.Assert.*
import org.junit.Test

class LogicTest {
    private fun item(id: Long, title: String, cat: String = "Cat", fav: Boolean = false,
                     on: Boolean = false, rating: Int = 0, value: Double = 0.0,
                     updated: Long = id) = LeafItem(id = id, title = title, category = cat,
        fav = fav, on = on, rating = rating, value = value, updated = updated)

    @Test fun rechercheSansAccents() {
        val items = listOf(item(1, "Énergie solaire"), item(2, "Autre chose"))
        assertEquals(1, filterItems(items, "energie", "Tout", "Tous", QuickFilter.TOUS, SortMode.AZ).size)
        assertEquals(1, filterItems(items, "SOLAIRE", "Tout", "Tous", QuickFilter.TOUS, SortMode.AZ).size)
        assertEquals(0, filterItems(items, "introuvable", "Tout", "Tous", QuickFilter.TOUS, SortMode.AZ).size)
    }

    @Test fun filtresFavorisActifsCategorie() {
        val items = listOf(item(1, "A", "X", fav = true), item(2, "B", "X", on = true), item(3, "C", "Y"))
        assertEquals(listOf("A"), filterItems(items, "", "Tout", "Tous", QuickFilter.FAVORIS, SortMode.AZ).map { it.title })
        assertEquals(listOf("B"), filterItems(items, "", "Tout", "Tous", QuickFilter.ACTIFS, SortMode.AZ).map { it.title })
        assertEquals(2, filterItems(items, "", "X", "Tous", QuickFilter.TOUS, SortMode.AZ).size)
    }

    @Test fun tris() {
        val items = listOf(item(1, "b", rating = 5, value = 1.0), item(2, "a", rating = 1, value = 9.0))
        assertEquals("a", filterItems(items, "", "Tout", "Tous", QuickFilter.TOUS, SortMode.AZ).first().title)
        assertEquals("b", filterItems(items, "", "Tout", "Tous", QuickFilter.TOUS, SortMode.NOTE).first().title)
        assertEquals("a", filterItems(items, "", "Tout", "Tous", QuickFilter.TOUS, SortMode.VALEUR).first().title)
    }

    @Test fun jsonAllerRetour() {
        val original = listOf(LeafItem(id = 42, title = "Titre \"cité\" é", category = "Cat",
            sub = "sous", desc = "ligne1\nligne2", tags = listOf("a", "b"), status = "Actif",
            fav = true, on = true, value = 12.5, rating = 4, note = "note", extra = "lien",
            updated = 123456789L))
        val json = LeafJson.exportJson("Test", "0.2.0", original)
        val back = LeafJson.parseItems(json)
        assertEquals(1, back.size)
        assertEquals(original[0].title, back[0].title)
        assertEquals(original[0].desc, back[0].desc)
        assertEquals(original[0].tags, back[0].tags)
        assertEquals(12.5, back[0].value, 0.001)
        assertEquals(4, back[0].rating)
        assertTrue(back[0].fav && back[0].on)
    }

    @Test fun importTolerantEtFusionSansDoublon() {
        val imported = LeafJson.parseItems(
            "[{\"title\":\"Nouveau\",\"category\":\"Cat\"},{\"name\":\"Autre nom\"}," +
            "{\"title\":\"\"},\"pas un objet\"]")
        assertEquals(2, imported.size)
        val existing = listOf(item(1, "Nouveau"))
        val (merged, added) = mergeImport(existing, imported)
        assertEquals(1, added)
        assertEquals(2, merged.size)
    }

    @Test fun grainesRichesEtCategories() {
        val seeds = AppConfig.seeds()
        assertTrue("contenu de départ riche", seeds.size >= 30)
        assertTrue(seeds.all { it.title.isNotBlank() && it.desc.isNotBlank() })
        assertEquals(seeds.size, seeds.map { it.id }.distinct().size)
        assertTrue(categoryCounts(seeds, AppConfig.categories).size >= 8)
        val st = stats(seeds)
        assertEquals(seeds.size, st.total)
    }

    @Test fun migrationAncienFormatConference() {
        val legacy = LeafJson.parseLegacySimple(
            "[{\"category\":\"Culture\",\"title\":\"Ma conférence\"," +
            "\"detail\":\"Salle des fêtes, samedi 14 h\"}]")
        assertEquals(1, legacy.size)
        assertEquals("Ma conférence", legacy[0].title)
        assertEquals("Culture", legacy[0].category)
        assertEquals("Salle des fêtes, samedi 14 h", legacy[0].sub)
        val json = LeafJson.legacySimpleToJson(listOf(
            LeafItem(id = 1, title = "Ma conférence", category = "Culture", desc = "Salle des fêtes")))
        assertEquals("Ma conférence", LeafJson.parseLegacySimple(json)[0].title)
    }

    @Test fun minuteur() {
        assertEquals("05:00", formatTimer(300))
        assertEquals("00:09", formatTimer(9))
        assertEquals("dépassé", timerState(-1, 300))
        assertEquals("bientôt fini", timerState(20, 300))
        assertEquals("en cours", timerState(200, 300))
    }

    @Test fun nouveautes030() {
        val seeds = AppConfig.seeds()
        assertTrue("au moins 50 fiches de départ", seeds.size >= 50)
        assertTrue("nouvelles graines présentes", seeds.count { it.id % 1000 >= 100 } >= 18)
        assertTrue(AppConfig.categories.size >= 16)
        assertTrue(AppConfig.quickAdds.isNotEmpty())
        assertTrue(AppConfig.quickAdds.all { it.second in AppConfig.categories })
        // fusion 0.3.0 : seules les nouvelles graines absentes sont ajoutées
        val existing = seeds.filter { it.id % 1000 < 100 }.drop(3) +
            item(999999, "Ma fiche à moi")
        val missing = missingNewSeeds(existing, seeds)
        assertEquals(seeds.count { it.id % 1000 >= 100 }, missing.size)
        assertTrue(missing.none { it.title == "Ma fiche à moi" })
        assertEquals(0, missingNewSeeds(existing + missing, seeds).size)
        // filtres et tris 0.3.0
        val items = listOf(item(1, "a", fav = true, rating = 2, value = 5.0),
                           item(2, "b", rating = 0, value = 1.0))
        assertEquals(listOf("a"), filterItems(items, "", "Tout", "Tous", QuickFilter.NOTED, SortMode.AZ).map { it.title })
        assertEquals("b", filterItems(items, "", "Tout", "Tous", QuickFilter.TOUS, SortMode.VALEUR_ASC).first().title)
        assertEquals("a", filterItems(items, "", "Tout", "Tous", QuickFilter.FAVORIS, SortMode.FAVORIS).first().title)
        // étiquettes, doublons, exports
        val tagged = listOf(item(1, "X").copy(tags = listOf("maison", "énergie")),
                            item(2, "x").copy(tags = listOf("maison")))
        assertEquals("maison" to 2, topTags(tagged).first())
        assertEquals(listOf("x"), duplicateTitles(tagged))
        assertTrue(csvExport(tagged).startsWith("Titre;Catégorie"))
        assertTrue(csvExport(tagged).lines().size == 3)
        assertTrue(textList("Test", tagged).contains("• X"))
        // index de recherche borné et cohérent après modification
        val it1 = item(7, "Énergie solaire", updated = 1)
        assertTrue(matches(it1, "energie"))
        assertFalse(matches(it1.copy(title = "Autre", updated = 2), "energie"))
    }

    @Test fun planQuatreTemps() {
        val plan = planSegments(20)
        assertEquals(20, plan.sumOf { it.second })
        assertEquals(listOf("Accroche", "Problème", "Solution", "Conclusion"), plan.map { it.first })
        assertEquals(5, planSegments(5).sumOf { it.second })
        assertTrue(FLASH_QUESTIONS.size >= 6)
    }
}
