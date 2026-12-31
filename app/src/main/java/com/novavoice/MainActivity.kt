package com.novavoice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SentimentSatisfiedAlt
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

private val Night = Color(0xFF090711)
private val Panel = Color(0xFF171321)
private val Purple = Color(0xFF9B5CFF)
private val Pink = Color(0xFFFF4FA3)
private val Muted = Color(0xFFAAA4B8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NovaVoiceApp() }
    }
}

@Composable
private fun NovaVoiceApp() {
    var showSplash by remember { mutableStateOf(true) }
    var signedIn by remember { mutableStateOf(false) }
    var showRoom by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf("Home") }

    LaunchedEffect(Unit) {
        delay(2_000)
        showSplash = false
    }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Purple,
        secondary = Pink,
        background = Night,
        surface = Panel,
        onPrimary = Color.White,
        onBackground = Color.White,
        onSurface = Color.White
    )) {
        Surface(modifier = Modifier.fillMaxSize(), color = Night) {
            when {
                showSplash -> SplashScreen()
                !signedIn -> LoginScreen(onContinue = { signedIn = true })
                showRoom -> RoomScreen(onBack = { showRoom = false })
                else -> Column(Modifier.fillMaxSize()) {
                    Box(Modifier.weight(1f)) {
                        when (selectedTab) {
                            "Home" -> HomeScreen(onOpenRoom = { showRoom = true })
                            "Moment" -> SimpleTabScreen("Moments", "Share a moment with the NOVA community.", Icons.Default.Favorite)
                            "Message" -> SimpleTabScreen("Messages", "Your conversations will appear here.", Icons.Default.Chat)
                            else -> MineScreen()
                        }
                    }
                    BottomNavigation(
                        selected = selectedTab,
                        onSelect = { selectedTab = it },
                        onCreateRoom = { showRoom = true }
                    )
                }
            }
        }
    }
}

@Composable
private fun SplashScreen() {
    Column(
        modifier = Modifier.fillMaxSize().background(
            Brush.verticalGradient(listOf(Color(0xFF160D26), Night, Color(0xFF120B1B)))
        ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        NovaLogo()
        Spacer(Modifier.height(18.dp))
        Text("NOVA VOICE", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Black, letterSpacing = 4.sp)
        Text("Find your voice. Find your people.", color = Muted, fontSize = 13.sp)
    }
}

@Composable
private fun NovaLogo() {
    Box(
        modifier = Modifier
            .size(94.dp)
            .background(Brush.linearGradient(listOf(Purple, Pink)), CircleShape)
            .padding(3.dp)
            .background(Night, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(Icons.Default.Mic, contentDescription = "NOVA Voice microphone logo", tint = Color.White, modifier = Modifier.size(44.dp))
    }
}

@Composable
private fun LoginScreen(onContinue: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        NovaLogo()
        Spacer(Modifier.height(16.dp))
        Text("NOVA Voice", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Text("Talk, connect, and make every room yours", color = Muted, textAlign = TextAlign.Center, fontSize = 14.sp)
        Spacer(Modifier.height(40.dp))
        TextField(
            value = "",
            onValueChange = {},
            readOnly = true,
            placeholder = { Text("Mobile number", color = Muted) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Panel,
                unfocusedContainerColor = Panel,
                disabledContainerColor = Panel,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )
        Spacer(Modifier.height(14.dp))
        GradientButton("Continue with mobile", onClick = onContinue)
        Spacer(Modifier.height(12.dp))
        OutlinedButton(onClick = onContinue, modifier = Modifier.fillMaxWidth().height(54.dp), shape = RoundedCornerShape(16.dp)) {
            Text("G   Continue with Google", color = Color.White)
        }
        Spacer(Modifier.height(8.dp))
        androidx.compose.material3.TextButton(onClick = onContinue) {
            Text("Continue as Guest", color = Pink, fontWeight = FontWeight.SemiBold)
        }
        Text("Step 1 demo · Sign-in is not connected yet", color = Muted, fontSize = 11.sp)
    }
}

@Composable
private fun GradientButton(label: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().height(54.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Purple)
    ) {
        Text(label, color = Color.White, fontWeight = FontWeight.Bold)
    }
}

private data class VoiceRoom(val name: String, val id: String, val listeners: String, val color: Color)

private val sampleRooms = listOf(
    VoiceRoom("Late Night Lounge", "NOVA-2048", "128 inside", Color(0xFF7347B8)),
    VoiceRoom("Music & Chill", "NOVA-7310", "86 inside", Color(0xFFB34383)),
    VoiceRoom("Friends Forever", "NOVA-1192", "54 inside", Color(0xFF405E9B))
)

@Composable
private fun HomeScreen(onOpenRoom: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(22.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Good evening", color = Muted, fontSize = 13.sp)
                Text("Welcome to NOVA", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
            }
            Box(Modifier.size(44.dp).clip(CircleShape).background(Panel), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Person, contentDescription = "Profile", tint = Pink)
            }
        }
        Spacer(Modifier.height(18.dp))
        Row(
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(15.dp)).background(Panel).padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Search, contentDescription = null, tint = Muted)
            Spacer(Modifier.width(10.dp))
            Text("Search rooms, people, or ID", color = Muted, fontSize = 14.sp)
        }
        Spacer(Modifier.height(20.dp))
        Box(
            Modifier.fillMaxWidth().height(142.dp).clip(RoundedCornerShape(22.dp))
                .background(Brush.linearGradient(listOf(Color(0xFF622CA2), Color(0xFFB12D78), Color(0xFF281443))))
                .clickable(onClick = onOpenRoom).padding(20.dp)
        ) {
            Column(Modifier.align(Alignment.CenterStart)) {
                Text("YOUR NEXT VOICE", color = Color.White.copy(alpha = .8f), fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Spacer(Modifier.height(7.dp))
                Text("A room full of\nnew energy awaits", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold, lineHeight = 24.sp)
            }
            Icon(Icons.Default.Mic, contentDescription = null, tint = Color.White.copy(alpha = .24f), modifier = Modifier.size(72.dp).align(Alignment.CenterEnd))
        }
        Spacer(Modifier.height(24.dp))
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text("Popular Rooms", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            Text("See all", color = Pink, fontSize = 13.sp)
        }
        Spacer(Modifier.height(12.dp))
        sampleRooms.forEach { room -> RoomCard(room = room, onClick = onOpenRoom) }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
private fun RoomCard(room: VoiceRoom, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(bottom = 11.dp).clip(RoundedCornerShape(18.dp))
            .background(Panel).clickable(onClick = onClick).padding(13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(62.dp).clip(RoundedCornerShape(15.dp)).background(Brush.linearGradient(listOf(room.color, Purple))), contentAlignment = Alignment.Center) {
            Icon(Icons.Default.Group, contentDescription = null, tint = Color.White, modifier = Modifier.size(30.dp))
        }
        Spacer(Modifier.width(13.dp))
        Column(Modifier.weight(1f)) {
            Text(room.name, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
            Spacer(Modifier.height(4.dp))
            Text("ID ${room.id}", color = Muted, fontSize = 12.sp)
            Text(room.listeners, color = Pink, fontSize = 11.sp)
        }
        Text("JOIN", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold,
            modifier = Modifier.clip(RoundedCornerShape(20.dp)).background(Purple.copy(alpha = .75f)).padding(horizontal = 13.dp, vertical = 8.dp))
    }
}

@Composable
private fun BottomNavigation(selected: String, onSelect: (String) -> Unit, onCreateRoom: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().background(Color(0xFF100D18)).padding(horizontal = 8.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        NavItem("Home", Icons.Default.Home, selected, onSelect)
        NavItem("Moment", Icons.Default.Favorite, selected, onSelect)
        Column(Modifier.width(62.dp).clickable(onClick = onCreateRoom), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(48.dp).background(Brush.linearGradient(listOf(Purple, Pink)), CircleShape), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Add, contentDescription = "Create room", tint = Color.White, modifier = Modifier.size(28.dp))
            }
            Text("Create", color = Muted, fontSize = 10.sp)
        }
        NavItem("Message", Icons.Default.Chat, selected, onSelect)
        NavItem("Mine", Icons.Default.Person, selected, onSelect)
    }
}

@Composable
private fun NavItem(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, selected: String, onSelect: (String) -> Unit) {
    Column(Modifier.width(58.dp).clickable { onSelect(label) }.padding(vertical = 3.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, contentDescription = label, tint = if (selected == label) Pink else Muted, modifier = Modifier.size(22.dp))
        Spacer(Modifier.height(3.dp))
        Text(label, color = if (selected == label) Pink else Muted, fontSize = 10.sp)
    }
}

@Composable
private fun MineScreen() {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Text("Mine", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(22.dp))
        Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).background(Panel).padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(64.dp).background(Brush.linearGradient(listOf(Purple, Pink)), CircleShape), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Person, contentDescription = "Profile photo", tint = Color.White, modifier = Modifier.size(36.dp))
            }
            Spacer(Modifier.width(14.dp))
            Column {
                Text("NOVA Guest", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("ID: 10000001", color = Muted, fontSize = 12.sp)
                Text("LEVEL 1", color = Pink, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(Modifier.height(14.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            BalanceCard("Wallet", "120", Icons.Default.AccountBalanceWallet, Modifier.weight(1f))
            BalanceCard("Diamonds", "50", Icons.Default.Star, Modifier.weight(1f))
        }
        Spacer(Modifier.height(18.dp))
        listOf(
            "VIP Membership" to Icons.Default.Star,
            "Store" to Icons.Default.ShoppingCart,
            "My Family" to Icons.Default.Group,
            "Settings" to Icons.Default.Settings
        ).forEach { (label, icon) ->
            Row(Modifier.fillMaxWidth().padding(bottom = 9.dp).clip(RoundedCornerShape(15.dp)).background(Panel).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = Pink)
                Spacer(Modifier.width(13.dp))
                Text(label, color = Color.White, fontSize = 14.sp, modifier = Modifier.weight(1f))
                Text("›", color = Muted, fontSize = 22.sp)
            }
        }
    }
}

@Composable
private fun BalanceCard(label: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier) {
    Column(modifier.clip(RoundedCornerShape(16.dp)).background(Panel).padding(14.dp)) {
        Icon(icon, contentDescription = null, tint = Pink)
        Spacer(Modifier.height(8.dp))
        Text(value, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(label, color = Muted, fontSize = 12.sp)
    }
}

@Composable
private fun SimpleTabScreen(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Icon(icon, contentDescription = null, tint = Pink, modifier = Modifier.size(48.dp))
        Spacer(Modifier.height(14.dp))
        Text(title, color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Muted, textAlign = TextAlign.Center)
        Spacer(Modifier.height(12.dp))
        Text("Coming in a future step", color = Purple, fontSize = 12.sp)
    }
}

@Composable
private fun RoomScreen(onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White, modifier = Modifier.clickable(onClick = onBack).padding(8.dp))
            Column(Modifier.weight(1f).padding(start = 8.dp)) {
                Text("Late Night Lounge", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text("Room ID: NOVA-2048  ·  128 inside", color = Muted, fontSize = 11.sp)
            }
            Text("⋮", color = Color.White, fontSize = 25.sp, modifier = Modifier.padding(horizontal = 8.dp))
        }
        Spacer(Modifier.height(12.dp))
        Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp)).background(Brush.verticalGradient(listOf(Color(0xFF211431), Color(0xFF120F1A)))).padding(vertical = 20.dp)) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Text("VOICE ROOM", color = Pink, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Spacer(Modifier.height(17.dp))
                repeat(3) { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(22.dp), modifier = Modifier.padding(bottom = 18.dp)) {
                        repeat(3) { col ->
                            val seat = row * 3 + col + 1
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(Modifier.size(58.dp).border(1.dp, if (seat == 5) Pink else Purple.copy(alpha = .6f), CircleShape)
                                    .background(if (seat == 5) Purple.copy(alpha = .28f) else Panel, CircleShape), contentAlignment = Alignment.Center) {
                                    Icon(if (seat == 5) Icons.Default.Mic else Icons.Default.Add, contentDescription = "Mic seat $seat", tint = if (seat == 5) Pink else Muted, modifier = Modifier.size(23.dp))
                                }
                                Spacer(Modifier.height(4.dp))
                                Text(if (seat == 5) "Host" else "Seat $seat", color = Muted, fontSize = 9.sp)
                            }
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Text("Room chat", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
        Column(Modifier.weight(1f).fillMaxWidth().padding(top = 8.dp).clip(RoundedCornerShape(16.dp)).background(Panel).padding(12.dp), verticalArrangement = Arrangement.Bottom) {
            Text("NOVA Host: Welcome to the room!", color = Color.White, fontSize = 12.sp)
            Spacer(Modifier.height(8.dp))
            Text("Mia: Hey everyone ✨", color = Muted, fontSize = 12.sp)
            Spacer(Modifier.height(10.dp))
            Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(25.dp)).background(Color(0xFF24202D)).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("Say something...", color = Muted, modifier = Modifier.weight(1f), fontSize = 12.sp)
                Icon(Icons.Default.SentimentSatisfiedAlt, contentDescription = "Emoji", tint = Muted)
            }
        }
        Spacer(Modifier.height(12.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
            RoomAction(Icons.Default.CardGiftcard, "Gift", Pink)
            RoomAction(Icons.Default.Mic, "Mic", Purple)
            RoomAction(Icons.Default.SentimentSatisfiedAlt, "Emoji", Color(0xFFFFC857))
            Box(Modifier.size(48.dp).background(Brush.linearGradient(listOf(Purple, Pink)), CircleShape), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Add, contentDescription = "More room actions", tint = Color.White)
            }
        }
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun RoomAction(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, tint: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.size(45.dp).background(Panel, CircleShape), contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = label, tint = tint)
        }
        Spacer(Modifier.height(3.dp))
        Text(label, color = Muted, fontSize = 10.sp)
    }
}
