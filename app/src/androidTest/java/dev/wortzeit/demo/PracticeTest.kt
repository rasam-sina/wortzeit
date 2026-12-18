package dev.wortzeit.demo

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class PracticeTest {
    @get:Rule val ui = createAndroidComposeRule<MainActivity>()

    private fun tap(tag: String) = ui.onNodeWithTag(tag).performScrollTo().performClick()

    @Test fun recallHidesTheNextAnswerAndSupportsRecreation() {
        tap("word.kaffee")
        tap("study.mode.recall")
        ui.onNodeWithText("coffee").assertDoesNotExist()
        tap("study.reveal")
        ui.onNodeWithText("coffee").assertExists()
        ui.onNodeWithTag("study.next").performClick()
        ui.onNodeWithText("bestellen").assertExists()
        ui.onNodeWithText("to order").assertDoesNotExist()
        ui.activityRule.scenario.recreate()
        ui.onNodeWithText("bestellen").assertExists()
        ui.onNodeWithText("to order").assertDoesNotExist()
        tap("study.reveal")
        ui.onNodeWithText("to order").assertExists()
    }

    @Test fun learnedStatePersistsAndTheSessionWrapsWithinATopic() {
        tap("topic.1")
        tap("word.bahnhof")
        ui.onNodeWithTag("study.previous").performClick()
        ui.onNodeWithText("besuchen").assertExists()
        ui.onNodeWithTag("study.next").performClick()
        val toggle = ui.onNodeWithTag("study.learned")
        val wasOn = toggle.isOn()
        toggle.performScrollTo().performClick()
        try {
            ui.activityRule.scenario.recreate()
            if (wasOn) toggle.assertIsOff() else toggle.assertIsOn()
        } finally {
            if (toggle.isOn() != wasOn) toggle.performScrollTo().performClick()
        }
        ui.onNodeWithTag("study.close").performClick()
        ui.onNodeWithTag("word.bahnhof").assertExists()
    }

    private fun SemanticsNodeInteraction.isOn() =
        androidx.compose.ui.test.isOn().matches(fetchSemanticsNode())
}
