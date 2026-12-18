package dev.wortzeit.demo

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DeckTest {
    @Test fun eachTopicOffersSixNounsAndSixVerbs() {
        val topics = deck.groupBy { it.topic }
        assertEquals(listOf("At the café", "Around town"), topics.keys.toList())
        topics.forEach { (name, cards) ->
            assertEquals(name, 6, cards.count { it.verb })
            assertEquals(name, 6, cards.count { !it.verb })
        }
    }

    @Test fun everyCardHasADistinctIdAndTranslatedExample() {
        assertEquals(deck.size, deck.map { it.id }.toSet().size)
        assertEquals(deck.size, deck.map { it.german }.toSet().size)
        deck.forEach { card ->
            val fields = listOf(card.id, card.german, card.english, card.forms, card.example, card.translation)
            assertTrue(card.id, fields.all { it.isNotBlank() && it == it.trim() })
            assertTrue(card.id, card.example != card.translation)
        }
    }

    @Test fun nounsHaveArticlesAndVerbsHaveThreePrincipalParts() {
        deck.forEach { card ->
            if (card.verb) {
                val parts = card.forms.split(" · ")
                assertEquals(card.id, 3, parts.size)
                assertTrue(card.id, parts.all { it.isNotBlank() })
                assertTrue(card.id, parts.last().startsWith("hat ") || parts.last().startsWith("ist "))
            } else {
                assertTrue(card.id, card.german.substringBefore(' ') in setOf("der", "die", "das"))
                assertTrue(card.id, card.forms.startsWith("die "))
            }
        }
    }
}
