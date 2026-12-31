package com.trandinhquang.latthetrinho

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.util.Locale

private val BluePrimary = Color(0xFF1565C0)
private val BlueCardBack = Color(0xFF1976D2)
private val BlueSoftContainer = Color(0xFFDCEBFC)
private val BlueBorder = Color(0xFFBBD6F6)
private val LightBackground = Color(0xFFF4F8FD)
private val SurfaceWhite = Color(0xFFFFFFFF)
private val MatchedCardBg = Color(0xFFE6F0FA)
private val MatchedCardBorder = Color(0xFFC5D8EC)
private val TextPrimary = Color(0xFF0F2540)
private val TextSecondary = Color(0xFF4B6482)

private val FRUIT_EMOJIS = listOf(
    "🍎", "🍌", "🍇", "🍓", "🍊", "🍍", "🥝", "🍑"
)

private val LatTheTriNhoColorScheme = lightColorScheme(
    primary = BluePrimary,
    onPrimary = Color.White,
    primaryContainer = BlueSoftContainer,
    onPrimaryContainer = TextPrimary,
    background = LightBackground,
    onBackground = TextPrimary,
    surface = SurfaceWhite,
    onSurface = TextPrimary,
    outline = BlueBorder
)

private enum class Difficulty(
    val label: String,
    val columns: Int,
    val rows: Int
) {
    EASY(label = "Dễ", columns = 3, rows = 4),
    HARD(label = "Khó", columns = 4, rows = 4);

    val totalCards: Int
        get() = columns * rows

    val totalPairs: Int
        get() = totalCards / 2
}

private data class MemoryCard(
    val id: Int,
    val emoji: String,
    val isFaceUp: Boolean = false,
    val isMatched: Boolean = false
)

private fun createDeck(difficulty: Difficulty): List<MemoryCard> {
    val selectedEmojis = FRUIT_EMOJIS.shuffled().take(difficulty.totalPairs)
    return (selectedEmojis + selectedEmojis)
        .shuffled()
        .mapIndexed { index, emoji ->
            MemoryCard(
                id = index,
                emoji = emoji,
                isFaceUp = false,
                isMatched = false
            )
        }
}

private fun formatTime(totalSeconds: Int): String {
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return String.format(Locale.US, "%02d:%02d", minutes, seconds)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = LatTheTriNhoColorScheme) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = LightBackground
                ) {
                    MemoryMatchScreen()
                }
            }
        }
    }
}

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
private fun MemoryMatchScreen() {
    var difficulty by remember { mutableStateOf(Difficulty.EASY) }
    var cards by remember { mutableStateOf(createDeck(Difficulty.EASY)) }
    var firstSelectedIndex by remember { mutableStateOf<Int?>(null) }
    var secondSelectedIndex by remember { mutableStateOf<Int?>(null) }
    var isBoardLocked by remember { mutableStateOf(false) }
    var moves by remember { mutableStateOf(0) }
    var matchedPairs by remember { mutableStateOf(0) }
    var elapsedSeconds by remember { mutableStateOf(0) }
    var isTimerRunning by remember { mutableStateOf(false) }
    var isWon by remember { mutableStateOf(false) }
    var gameId by remember { mutableStateOf(0) }

    fun startNewGame(newDifficulty: Difficulty = difficulty) {
        difficulty = newDifficulty
        cards = createDeck(newDifficulty)
        firstSelectedIndex = null
        secondSelectedIndex = null
        isBoardLocked = false
        moves = 0
        matchedPairs = 0
        elapsedSeconds = 0
        isTimerRunning = false
        isWon = false
        gameId += 1
    }

    // Đồng hồ đếm giây bắt đầu từ lần lật thẻ đầu tiên, dừng khi thắng.
    LaunchedEffect(gameId, isTimerRunning, isWon) {
        while (isTimerRunning && !isWon) {
            delay(1000L)
            elapsedSeconds += 1
        }
    }

    // Khi lật sai 2 thẻ, khóa bảng 0,7 giây rồi tự động úp lại.
    LaunchedEffect(gameId, isBoardLocked, firstSelectedIndex, secondSelectedIndex) {
        val first = firstSelectedIndex
        val second = secondSelectedIndex
        if (isBoardLocked && first != null && second != null) {
            delay(700L)
            cards = cards.mapIndexed { index, card ->
                if (index == first || index == second) {
                    card.copy(isFaceUp = false)
                } else {
                    card
                }
            }
            firstSelectedIndex = null
            secondSelectedIndex = null
            isBoardLocked = false
        }
    }

    fun onCardClick(index: Int) {
        if (isBoardLocked || isWon) return
        val tapped = cards[index]
        if (tapped.isFaceUp || tapped.isMatched) return

        // Bắt đầu tính giờ ở lần lật đầu tiên.
        if (!isTimerRunning) {
            isTimerRunning = true
        }

        val updatedCards = cards.toMutableList()
        updatedCards[index] = tapped.copy(isFaceUp = true)
        cards = updatedCards

        val first = firstSelectedIndex
        if (first == null) {
            firstSelectedIndex = index
            return
        }

        // Lật đủ 2 thẻ thì tính là 1 lượt.
        moves += 1
        val firstCard = updatedCards[first]
        val secondCard = updatedCards[index]

        if (firstCard.emoji == secondCard.emoji) {
            updatedCards[first] = firstCard.copy(isFaceUp = true, isMatched = true)
            updatedCards[index] = secondCard.copy(isFaceUp = true, isMatched = true)
            cards = updatedCards
            firstSelectedIndex = null
            secondSelectedIndex = null

            val newMatchedPairs = matchedPairs + 1
            matchedPairs = newMatchedPairs

            if (newMatchedPairs == difficulty.totalPairs) {
                isWon = true
                isTimerRunning = false
            }
        } else {
            secondSelectedIndex = index
            isBoardLocked = true
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LightBackground)
            .safeDrawingPadding()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Tiêu đề trò chơi
        Text(
            text = "Lật Thẻ Trí Nhớ",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = BluePrimary,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Thanh thông tin: số lượt, thời gian 00:00, số cặp đã tìm
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(horizontal = 12.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            StatBlock(
                label = "Lượt",
                value = moves.toString(),
                modifier = Modifier.weight(1f)
            )
            Box(
                modifier = Modifier
                    .width(1.dp)
                    .height(28.dp)
                    .background(BlueBorder)
            )
            StatBlock(
                label = "Thời gian",
                value = formatTime(elapsedSeconds),
                modifier = Modifier.weight(1.2f)
            )
            Box(
                modifier = Modifier
                    .width(1.dp)
                    .height(28.dp)
                    .background(BlueBorder)
            )
            StatBlock(
                label = "Tiến độ",
                value = "Cặp: $matchedPairs/${difficulty.totalPairs}",
                modifier = Modifier.weight(1.3f)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Chọn độ khó bằng nút bấm
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Difficulty.values().forEach { mode ->
                val isSelected = difficulty == mode
                if (isSelected) {
                    Button(
                        onClick = { startNewGame(mode) },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BluePrimary,
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp)
                    ) {
                        Text(
                            text = "${mode.label} (${mode.columns}×${mode.rows})",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                    }
                } else {
                    OutlinedButton(
                        onClick = { startNewGame(mode) },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.5.dp, BlueBorder),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = SurfaceWhite,
                            contentColor = BluePrimary
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp)
                    ) {
                        Text(
                            text = "${mode.label} (${mode.columns}×${mode.rows})",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Lưới thẻ ở giữa, tự co giãn để vừa một màn hình không cần cuộn
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            val spacing = if (difficulty == Difficulty.EASY) 12.dp else 10.dp
            val maxCardWidth = (maxWidth - spacing * (difficulty.columns - 1)) / difficulty.columns
            val maxCardHeight = (maxHeight - spacing * (difficulty.rows - 1)) / difficulty.rows
            val cardHeight = minOf(maxCardHeight, maxCardWidth * 1.05f)
            val cardWidth = minOf(maxCardWidth, cardHeight * 1.1f)
            val cardCorner = if (difficulty == Difficulty.EASY) 18.dp else 14.dp

            Column(
                verticalArrangement = Arrangement.spacedBy(spacing),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                for (row in 0 until difficulty.rows) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(spacing),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        for (col in 0 until difficulty.columns) {
                            val index = row * difficulty.columns + col
                            val card = cards[index]
                            MemoryCardView(
                                card = card,
                                width = cardWidth,
                                height = cardHeight,
                                cornerRadius = cardCorner,
                                enabled = !isBoardLocked && !card.isFaceUp && !card.isMatched && !isWon,
                                onClick = { onCardClick(index) }
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Nút chơi lại bất cứ lúc nào
        Button(
            onClick = { startNewGame(difficulty) },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = BluePrimary,
                contentColor = Color.White
            )
        ) {
            Text(
                text = "Ván mới",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }

    if (isWon) {
        AlertDialog(
            onDismissRequest = { },
            containerColor = SurfaceWhite,
            shape = RoundedCornerShape(24.dp),
            title = {
                Text(
                    text = "Chúc mừng bạn đã thắng!",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    color = BluePrimary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Bạn đã tìm đủ ${difficulty.totalPairs}/${difficulty.totalPairs} cặp thẻ.",
                        fontSize = 15.sp,
                        color = TextSecondary,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(LightBackground, RoundedCornerShape(14.dp))
                            .padding(vertical = 12.dp, horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Số lượt",
                                fontSize = 12.sp,
                                color = TextSecondary
                            )
                            Text(
                                text = moves.toString(),
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary,
                                style = TextStyle(fontFeatureSettings = "tnum")
                            )
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Thời gian",
                                fontSize = 12.sp,
                                color = TextSecondary
                            )
                            Text(
                                text = formatTime(elapsedSeconds),
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary,
                                style = TextStyle(fontFeatureSettings = "tnum")
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { startNewGame(difficulty) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BluePrimary,
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = "Chơi lại",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        )
    }
}

@Composable
private fun StatBlock(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            color = TextSecondary,
            fontWeight = FontWeight.Medium,
            maxLines = 1
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = value,
            fontSize = 16.sp,
            color = TextPrimary,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            style = TextStyle(fontFeatureSettings = "tnum")
        )
    }
}

@Composable
private fun MemoryCardView(
    card: MemoryCard,
    width: Dp,
    height: Dp,
    cornerRadius: Dp,
    enabled: Boolean,
    onClick: () -> Unit
) {
    val density = LocalDensity.current
    val rotation by animateFloatAsState(
        targetValue = if (card.isFaceUp || card.isMatched) 180f else 0f,
        animationSpec = tween(durationMillis = 280),
        label = "cardFlip"
    )
    val showFront = rotation >= 90f

    val backgroundColor = when {
        card.isMatched -> MatchedCardBg
        showFront -> SurfaceWhite
        else -> BlueCardBack
    }
    val borderStroke = when {
        card.isMatched -> BorderStroke(1.5.dp, MatchedCardBorder)
        showFront -> BorderStroke(1.5.dp, BlueBorder)
        else -> BorderStroke(1.dp, BluePrimary)
    }
    val emojiSize = with(density) {
        (minOf(width, height) * 0.5f).toSp().value.coerceIn(26f, 50f).sp
    }
    val questionSize = with(density) {
        (minOf(width, height) * 0.44f).toSp().value.coerceIn(24f, 44f).sp
    }

    Card(
        modifier = Modifier
            .size(width = width, height = height)
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 12f * density.density
            }
            .clickable(
                enabled = enabled,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            ),
        shape = RoundedCornerShape(cornerRadius),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        border = borderStroke,
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (card.isMatched) 0.dp else 3.dp
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    // Lật ngược chữ khi quay mặt trước để emoji không bị gương.
                    if (showFront) {
                        rotationY = 180f
                    }
                }
                .alpha(if (card.isMatched) 0.72f else 1f),
            contentAlignment = Alignment.Center
        ) {
            if (showFront) {
                Text(
                    text = card.emoji,
                    fontSize = emojiSize,
                    textAlign = TextAlign.Center
                )
            } else {
                Text(
                    text = "?",
                    fontSize = questionSize,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
