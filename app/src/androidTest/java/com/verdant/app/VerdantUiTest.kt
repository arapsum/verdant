package com.verdant.app

import android.graphics.Bitmap
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Rule
import org.junit.Test
import java.io.File

class VerdantUiTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun exploreReferenceScreensAndDemoActions() {
        compose.onNodeWithText("Your Money").assertIsDisplayed()
        capture("01-onboarding")
        compose.onNodeWithText("Get Started").performClick()
        compose.onNodeWithText("Recent Transactions").assertIsDisplayed()
        capture("02-home")

        compose.onNodeWithContentDescription("Hide balance").performClick()
        compose.onNodeWithContentDescription("Show balance").assertIsDisplayed().performClick()

        compose.onNodeWithText("Analytics").performClick()
        compose.onNodeWithText("Your Spending").assertIsDisplayed()
        capture("03-analytics")
        compose.onNodeWithText("Income").performClick()
        compose.onNodeWithText("Your Income").assertIsDisplayed()
        compose.onNodeWithText("Spending").performClick()

        compose.onNodeWithText("Cards").performClick()
        compose.onNodeWithText("Your Cards").assertIsDisplayed()
        compose.onNodeWithText("Freeze card").performClick()
        compose.onNodeWithText("Unfreeze").assertIsDisplayed()
        capture("04-cards")

        compose.onNodeWithText("Home").performClick()
        compose.onNodeWithContentDescription("Search transactions").performClick()
        compose.onNodeWithText("Search name or category").performTextInput("netflix")
        compose.onNodeWithText("Netflix").assertIsDisplayed()
        capture("05-search")
    }

    private fun capture(name: String) {
        compose.waitForIdle()
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        val directory = File(instrumentation.targetContext.getExternalFilesDir(null), "screenshots").apply { mkdirs() }
        val bitmap = instrumentation.uiAutomation.takeScreenshot()
        checkNotNull(bitmap) { "Android screenshot capture failed" }
        File(directory, "$name.png").outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
        bitmap.recycle()
    }
}
