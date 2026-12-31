package me.magnum.melonds.ui.romlist.ui

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import me.magnum.melonds.domain.model.ConsoleType
import me.magnum.melonds.domain.model.SortingMode
import me.magnum.melonds.domain.model.rom.Rom
import me.magnum.melonds.ui.romlist.RomIcon

private val RequiemBackground = Color(0xFF090711)
private val RequiemPanel = Color(0xFF171222)
private val RequiemViolet = Color(0xFF9B5CFF)
private val RequiemPink = Color(0xFFFF4FCB)

/**
 * Original Drastic Requiem launcher shell. The existing emulator-facing callbacks
 * are deliberately passed through unchanged while the library UI is being replaced.
 */
@Composable
fun RequiemHomeScreen(
    roms: List<Rom>?,
    isRefreshing: Boolean,
    hasSearchDirectories: Boolean,
    onSearchQueryChange: (String?) -> Unit,
    onSortChange: (SortingMode) -> Unit,
    onFirmwareBoot: (ConsoleType) -> Unit,
    onRomSelected: (Rom) -> Unit,
    onRomConfigClick: (Rom) -> Unit,
    onRefresh: () -> Unit,
    onDirectorySelected: (Uri) -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToDsiWareManager: () -> Unit,
    retrieveRomIcon: suspend (Rom) -> RomIcon,
) {
    Column(
        modifier = Modifier.fillMaxSize().background(RequiemBackground)
    ) {
        Surface(
            color = RequiemPanel,
            elevation = 0.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(start = 20.dp, end = 16.dp, top = 18.dp, bottom = 14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("⌂", color = RequiemPink, fontSize = 27.sp)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(
                            "DRASTIC",
                            color = Color(0xFFBFA4FF),
                            fontSize = 11.sp,
                            letterSpacing = 3.sp
                        )
                        Text(
                            "REQUIEM",
                            color = Color.White,
                            fontSize = 25.sp,
                            letterSpacing = 2.sp
                        )
                    }
                    Spacer(Modifier.weight(1f))
                    Text(
                        "NEON",
                        color = RequiemPink,
                        fontSize = 11.sp,
                        letterSpacing = 2.sp
                    )
                }
                Spacer(Modifier.height(14.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = onRefresh,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = RequiemViolet,
                            contentColor = Color.White
                        )
                    ) { Text("LIBRARY  •  SCAN") }
                    Button(
                        onClick = onNavigateToSettings,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color(0xFF302440),
                            contentColor = Color.White
                        )
                    ) { Text("SETTINGS") }
                }
            }
        }
        Column(Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 12.dp)) {
            Text(
                "YOUR COLLECTION",
                color = RequiemPink,
                fontSize = 11.sp,
                letterSpacing = 2.sp
            )
            Text(
                "Nintendo DS library",
                color = Color.White,
                fontSize = 20.sp
            )
        }
        // The upstream list is temporarily retained as a functional library adapter.
        // Its launcher chrome is not the final Requiem UI and will be replaced next.
        androidx.compose.foundation.layout.Box(
            modifier = Modifier.fillMaxSize().background(RequiemBackground)
        ) {
            RomListScreen(
                roms = roms,
                isRefreshing = isRefreshing,
                hasSearchDirectories = hasSearchDirectories,
                onSearchQueryChange = onSearchQueryChange,
                onSortChange = onSortChange,
                onFirmwareBoot = onFirmwareBoot,
                onRomSelected = onRomSelected,
                onRomConfigClick = onRomConfigClick,
                onRefresh = onRefresh,
                onDirectorySelected = onDirectorySelected,
                onNavigateToSettings = onNavigateToSettings,
                onNavigateToDsiWareManager = onNavigateToDsiWareManager,
                retrieveRomIcon = retrieveRomIcon,
            )
        }
    }
}
