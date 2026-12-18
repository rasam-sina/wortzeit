package dev.wortzeit.demo

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.progressSemantics
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Study(
    card: Card,
    position: Int,
    total: Int,
    learned: Boolean,
    onLearn: () -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onSpeak: (String) -> Unit,
    onClose: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    // Keep the selected mode across the deck but hide the answer on every new card.
    var recall by rememberSaveable { mutableStateOf(false) }
    var revealed by rememberSaveable(card.id, recall) { mutableStateOf(false) }
    val scroll = rememberScrollState()
    LaunchedEffect(card.id, recall) { scroll.scrollTo(0) }
    val progress = (position.toFloat() / total.coerceAtLeast(1)).coerceIn(0f, 1f)
    val fraction by animateFloatAsState(progress, label = "Deck progress")

    Box(Modifier.fillMaxSize().background(colors.background), contentAlignment = Alignment.TopCenter) {
        Column(Modifier.widthIn(max = 600.dp).fillMaxSize().padding(horizontal = 20.dp)) {
            Row(
                Modifier.fillMaxWidth().padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onClose, modifier = Modifier.testTag("study.close")) {
                    Icon(Icons.Rounded.Close, contentDescription = "Close study session")
                }
                Text(
                    card.topic, Modifier.weight(1f).padding(horizontal = 6.dp),
                    fontSize = 19.sp, fontWeight = FontWeight.SemiBold, color = colors.onSurface
                )
                Text(
                    "$position / $total", color = colors.primary,
                    style = MaterialTheme.typography.titleSmall
                )
            }
            Box(
                Modifier.fillMaxWidth().height(5.dp).progressSemantics(progress)
                    .clip(CircleShape).background(colors.primaryContainer)
            ) {
                Box(Modifier.fillMaxHeight().fillMaxWidth(fraction).background(colors.primary, CircleShape))
            }

            Column(
                Modifier.weight(1f).verticalScroll(scroll).padding(top = 20.dp, bottom = 8.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                ModeSelector(recall, onSelect = { recall = it })
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(26.dp),
                    color = colors.surface,
                    border = BorderStroke(1.dp, colors.onSurface.copy(alpha = .07f))
                ) {
                    Column {
                        Column(Modifier.padding(horizontal = 22.dp, vertical = 20.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Label(if (card.verb) "VERB" else "NOUN")
                                Spacer(Modifier.weight(1f))
                                Listen("Hear the word", filled = true) { onSpeak(card.german) }
                            }
                            Spacer(Modifier.height(8.dp))
                            val article = card.german.substringBefore(' ')
                            val title = buildAnnotatedString {
                                if (!card.verb && article in listOf("der", "die", "das")) {
                                    withStyle(SpanStyle(color = colors.primary)) { append("$article ") }
                                    append(card.german.substringAfter(' '))
                                } else append(card.german)
                            }
                            val size = when {
                                title.length <= 11 -> 44
                                title.length <= 15 -> 36
                                else -> 30
                            }
                            Text(
                                title, fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold,
                                fontSize = size.sp, lineHeight = (size + 8).sp, letterSpacing = (-.6).sp
                            )
                            if (!recall || revealed) {
                                Spacer(Modifier.height(5.dp))
                                Text(card.english, fontSize = 20.sp, lineHeight = 28.sp, color = colors.onSurfaceVariant)
                                Spacer(Modifier.height(22.dp))
                                HorizontalDivider(color = colors.onSurface.copy(alpha = .1f))
                                Spacer(Modifier.height(18.dp))
                                Label(if (card.verb) "PRESENT  ·  PAST  ·  PERFECT" else "PLURAL")
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    card.forms, fontSize = if (card.verb) 17.sp else 20.sp,
                                    lineHeight = 26.sp, fontWeight = FontWeight.Medium
                                )
                            }
                        }
                        Column(
                            Modifier.fillMaxWidth().background(colors.primary.copy(alpha = .055f))
                                .padding(horizontal = 22.dp).padding(top = 14.dp, bottom = 22.dp)
                        ) {
                            if (recall && !revealed) {
                                Text(
                                    if (card.verb) "Can you recall the meaning and the three verb forms?"
                                    else "Can you recall the meaning and the plural?",
                                    modifier = Modifier.padding(vertical = 16.dp),
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Button(
                                    onClick = { revealed = true },
                                    modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp).testTag("study.reveal"),
                                    shape = RoundedCornerShape(16.dp)
                                ) { Text("Reveal answer") }
                            } else {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Label("IN CONTEXT")
                                    Spacer(Modifier.weight(1f))
                                    Listen("Hear the sentence", filled = false) { onSpeak(card.example) }
                                }
                                Spacer(Modifier.height(4.dp))
                                Text(card.example, fontSize = 20.sp, lineHeight = 28.sp, fontWeight = FontWeight.Medium)
                                Spacer(Modifier.height(5.dp))
                                Text(card.translation, color = colors.onSurfaceVariant, style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                    }
                }
                if (!recall || revealed) {
                    Row(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp))
                            .background(if (learned) colors.primaryContainer else colors.surface)
                            .testTag("study.learned")
                            .toggleable(learned, role = Role.Checkbox, onValueChange = { onLearn() })
                            .heightIn(min = 54.dp).padding(10.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            if (learned) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                            contentDescription = null, tint = colors.primary
                        )
                        Text(
                            if (learned) "Learned" else "Mark as learned",
                            color = colors.primary, fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
            Row(
                Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onPrevious, shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.weight(1f).heightIn(min = 54.dp).testTag("study.previous"),
                    border = BorderStroke(1.dp, colors.primary.copy(alpha = .35f)),
                    contentPadding = PaddingValues(8.dp)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(20.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Previous")
                }
                Button(
                    onClick = onNext, shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.weight(1f).heightIn(min = 54.dp).testTag("study.next"),
                    contentPadding = PaddingValues(8.dp)
                ) {
                    Text("Next")
                    Spacer(Modifier.width(8.dp))
                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}

@Composable
private fun ModeSelector(recall: Boolean, onSelect: (Boolean) -> Unit) {
    val colors = MaterialTheme.colorScheme
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(colors.primaryContainer)
            .padding(4.dp).selectableGroup()
    ) {
        listOf("Study", "Recall").forEachIndexed { index, name ->
            val selected = recall == (index == 1)
            Box(
                Modifier.weight(1f).clip(RoundedCornerShape(14.dp))
                    .background(if (selected) colors.surface else colors.primaryContainer)
                    .testTag(if (index == 1) "study.mode.recall" else "study.mode.study")
                    .selectable(selected, role = Role.Tab, onClick = { onSelect(index == 1) })
                    .heightIn(min = 48.dp).padding(8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(name, color = if (selected) colors.primary else colors.onSurfaceVariant, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun Label(text: String) {
    Text(
        text, color = MaterialTheme.colorScheme.primary,
        fontWeight = FontWeight.Bold, fontSize = 12.sp, lineHeight = 17.sp, letterSpacing = 1.25.sp
    )
}

@Composable
private fun Listen(description: String, filled: Boolean, speak: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    IconButton(
        onClick = speak,
        colors = IconButtonDefaults.iconButtonColors(
            containerColor = if (filled) colors.primary else colors.surface,
            contentColor = if (filled) colors.onPrimary else colors.primary
        )
    ) {
        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = description)
    }
}
