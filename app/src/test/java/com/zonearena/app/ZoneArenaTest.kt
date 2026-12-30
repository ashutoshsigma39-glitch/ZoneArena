package com.zonearena.app

import org.junit.Assert.assertEquals
import org.junit.Test

class ZoneArenaTest {
    @Test
    fun tabLabelsMatchNavigation() {
        assertEquals(
            listOf("Focus", "Study", "Ranking", "Groups"),
            ZoneTab.entries.map { it.label }
        )
    }

    @Test
    fun focusDescriptionIsProvided() {
        assertEquals(
            "Choose a session and enter your focus zone.",
            tabDescription(ZoneTab.FOCUS)
        )
    }
}
