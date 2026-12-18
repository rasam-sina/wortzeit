package dev.wortzeit.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.LocalCafe
import androidx.compose.material.icons.rounded.LocationCity
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Library(
    topics: List<String>, topic: String, cards: List<Card>, learned: Set<String>,
    chooseTopic: (String) -> Unit, open: (String) -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val known = cards.count { it.id in learned }
    val start = cards.firstOrNull { it.id !in learned } ?: cards.first()
    val cafe = topic == topics.first()
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(Modifier.widthIn(max = 600.dp).fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 18.dp)) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(painterResource(R.drawable.book), null, Modifier.size(36.dp), tint = Color.Unspecified)
                    Spacer(Modifier.width(10.dp))
                    Text("Wortzeit", fontSize = 25.sp, letterSpacing = (-.8).sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.weight(1f))
                    Icon(Icons.Rounded.CheckCircle, null, Modifier.size(18.dp), tint = Color(0xff19705B))
                    Spacer(Modifier.width(5.dp))
                    Text("${learned.size} learned", style = MaterialTheme.typography.labelLarge,
                        color = Color(0xff19705B))
                }
                Spacer(Modifier.height(22.dp))
                Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    topics.forEachIndexed { index, title ->
                        FilterChip(
                            selected = topic == title,
                            onClick = { chooseTopic(title) },
                            label = { Text(title, fontWeight = FontWeight.SemiBold) },
                            leadingIcon = {
                                Icon(if (index == 0) Icons.Rounded.LocalCafe else Icons.Rounded.LocationCity,
                                    null, Modifier.size(18.dp))
                            },
                            shape = CircleShape,
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = colors.primaryContainer,
                                selectedLabelColor = colors.onPrimaryContainer,
                                selectedLeadingIconColor = colors.onPrimaryContainer
                            ),
                            modifier = Modifier.heightIn(min = 42.dp).testTag("topic.$index")
                        )
                    }
                }
                Spacer(Modifier.height(14.dp))
                Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(26.dp))
                    .background(if (cafe) Color(0xFF344FCC) else Color(0xFF2654AC))) {
                    Illustration(cafe, Modifier.align(Alignment.CenterEnd).fillMaxWidth(.415f).height(165.dp))
                    Column(Modifier.fillMaxWidth(.63f).padding(start = 21.dp, top = 21.dp, bottom = 22.dp)) {
                        Text("GERMAN   /   SET 0${topics.indexOf(topic)+1}", color = Color(0xFFDFE5FF),
                            fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
                        Spacer(Modifier.height(8.dp))
                        Text(topic, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 28.sp,
                            letterSpacing = (-.7).sp, lineHeight = 32.sp)
                        Spacer(Modifier.height(6.dp))
                        Text("$known of ${cards.size} learned", color = Color.White, fontSize = 14.sp)
                        Spacer(Modifier.height(17.dp))
                        Button(onClick = { open(start.id) }, colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White, contentColor = Color(0xFF263FA5)),
                            modifier = Modifier.testTag("practice").heightIn(min = 46.dp),
                            contentPadding = PaddingValues(horizontal = 17.dp, vertical = 10.dp)) {
                            Text(when (known) {
                                0 -> "Start practice"
                                cards.size -> "Review set"
                                else -> "Continue"
                            }, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.width(8.dp))
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, null, Modifier.size(18.dp))
                        }
                    }
                }
                Row(Modifier.fillMaxWidth().padding(top = 24.dp, bottom = 14.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Text("Vocabulary", fontSize = 21.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.weight(1f))
                    Text("${cards.size} words", color = colors.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
                }
            }
            itemsIndexed(cards, key = { _, word -> word.id }) { index, word ->
                val top = if (index == 0) 20.dp else 0.dp
                val bottom = if (index == cards.lastIndex) 20.dp else 0.dp
                val tint = if (word.verb) Color(0xFF9B4818) else Color(0xFF364FBE)
                Column(Modifier.clip(RoundedCornerShape(top, top, bottom, bottom))
                    .background(colors.surface).testTag("word.${word.id}").clickable { open(word.id) }) {
                    Row(Modifier.fillMaxWidth().padding(horizontal = 17.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(word.german, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.height(3.dp))
                            Text(word.english, color = colors.onSurfaceVariant, fontSize = 14.sp)
                        }
                        if (word.id in learned) {
                            Icon(Icons.Rounded.CheckCircle, "Learned", tint = Color(0xff19705B), modifier = Modifier.size(19.dp))
                            Spacer(Modifier.width(9.dp))
                        }
                        Text(if (word.verb) "Verb" else "Noun", color = tint,
                            style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.background(tint.copy(alpha = .09f), CircleShape)
                                .padding(horizontal = 10.dp, vertical = 5.dp))
                        Spacer(Modifier.width(9.dp))
                        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, null, Modifier.size(20.dp), tint = colors.onSurfaceVariant)
                    }
                    if (index < cards.lastIndex) HorizontalDivider(Modifier.padding(horizontal = 17.dp),
                        color = Color(0xFFECEEF6))
                }
            }
        }
    }
}
