package com.zonearena.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ZoneArenaApp()
                }
            }
        }
    }
}

enum class ZoneTab(val label: String) {
    FOCUS("Focus"),
    STUDY("Study"),
    RANKING("Ranking"),
    GROUPS("Groups")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ZoneArenaApp() {
    var selectedTab by remember { mutableStateOf(ZoneTab.FOCUS) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Zone Arena") })
        },
        bottomBar = {
            NavigationBar {
                ZoneTab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        label = { Text(tab.label) },
                        icon = { Text(tab.label.first().toString()) }
                    )
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Text(
                    text = selectedTab.label,
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = tabDescription(selectedTab),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyLarge
                )
                if (selectedTab == ZoneTab.FOCUS) {
                    Surface(
                        modifier = Modifier.size(180.dp),
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "Start focus",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    }
                }
            }
        }
    }
}

fun tabDescription(tab: ZoneTab): String = when (tab) {
    ZoneTab.FOCUS -> "Choose a session and enter your focus zone."
    ZoneTab.STUDY -> "Plan a study session and track your progress."
    ZoneTab.RANKING -> "See your points, rank, and streak."
    ZoneTab.GROUPS -> "Study together and keep each other accountable."
}
