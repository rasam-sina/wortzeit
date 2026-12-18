package dev.wortzeit.demo

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.core.content.edit

private val palette = lightColorScheme(
    primary = Color(0xFF3551C9),
    onPrimary = Color.White,
    onSurface = Color(0xFF161D3A),
    onBackground = Color(0xFF161D3A),
    background = Color(0xFFF4F6FC),
    surface = Color.White,
    surfaceVariant = Color(0xFFF1F3FB),
    primaryContainer = Color(0xFFE6ECFF),
    onPrimaryContainer = Color(0xFF233FBA),
    onSurfaceVariant = Color(0xFF58617B)
)

class MainActivity : ComponentActivity() {
    private var speech: TextToSpeech? = null
    private var ready = false
    private var queued: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val progress = getSharedPreferences("practice", MODE_PRIVATE)
        setContent {
            MaterialTheme(colorScheme = palette) {
                val topics = remember { deck.map { it.topic }.distinct() }
                var topic by rememberSaveable { mutableStateOf(topics.first()) }
                var id by rememberSaveable { mutableStateOf<String?>(null) }
                var learned by remember {
                    mutableStateOf(progress.getStringSet("learned", null).orEmpty().toSet())
                }
                val cards = remember(topic) { deck.filter { it.topic == topic } }
                val index = cards.indexOfFirst { it.id == id }
                fun select(next: String?) {
                    stopAudio()
                    id = next
                }
                BackHandler(index >= 0) { select(null) }
                Surface(Modifier.fillMaxSize(), color = palette.background) {
                    Box(Modifier.fillMaxSize().safeDrawingPadding()) {
                        if (index < 0) {
                            Library(topics, topic, cards, learned, { topic = it }, ::select)
                        } else {
                            val current = cards[index]
                            Study(current, index + 1, cards.size, current.id in learned,
                                onLearn = {
                                    learned = if (current.id in learned) learned - current.id else learned + current.id
                                    progress.edit { putStringSet("learned", learned) }
                                },
                                onPrevious = { select(cards[(index + cards.size - 1) % cards.size].id) },
                                onNext = { select(cards[(index + 1) % cards.size].id) },
                                onSpeak = ::speak, onClose = { select(null) })
                        }
                    }
                }
            }
        }
    }

    private fun speak(phrase: String) {
        queued = phrase
        if (speech == null) {
            speech = TextToSpeech(this) { result ->
                runOnUiThread {
                    if (isDestroyed) return@runOnUiThread
                    ready = true
                    if (result != TextToSpeech.SUCCESS) {
                        ready = false
                        speech?.shutdown()
                        speech = null
                    }
                    playQueued()
                }
            }
        } else if (ready) playQueued()
    }

    private fun playQueued() {
        val phrase = queued ?: return
        queued = null
        val engine = speech
        val voice = engine?.voices.orEmpty().filter {
            it.locale.language == "de" && !it.isNetworkConnectionRequired &&
                TextToSpeech.Engine.KEY_FEATURE_NOT_INSTALLED !in it.features.orEmpty()
        }.maxByOrNull { it.quality }
        if (engine == null || voice == null ||
            engine.setVoice(voice) != TextToSpeech.SUCCESS ||
            engine.speak(phrase, TextToSpeech.QUEUE_FLUSH, null, "practice") != TextToSpeech.SUCCESS) {
            Toast.makeText(this, "Install an offline German voice in your speech settings.", Toast.LENGTH_LONG).show()
        }
    }

    private fun stopAudio() {
        queued = null
        speech?.stop()
    }

    override fun onStop() {
        stopAudio()
        super.onStop()
    }

    override fun onDestroy() {
        speech?.shutdown()
        super.onDestroy()
    }
}
