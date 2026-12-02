package com.bpareja.pomodorotec.pomodoro

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.safeDrawingPadding
import com.bpareja.pomodorotec.BuildConfig
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.Alignment
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bpareja.pomodorotec.R
import com.bpareja.pomodorotec.ui.theme.PomodoroTecTheme
import androidx.compose.foundation.Canvas
import androidx.compose.ui.graphics.Path
import kotlin.math.sin

@Composable
fun PomodoroScreen(viewModel: PomodoroViewModel = viewModel()) {
    val timeLeft by viewModel.timeLeft.observeAsState("25:00")
    val isRunning by viewModel.isRunning.observeAsState(false)
    val currentPhase by viewModel.currentPhase.observeAsState(Phase.FOCUS)
    val progress by viewModel.progress.observeAsState(0f)
    val demoMode by viewModel.demoMode.observeAsState(false)
    var isDarkTheme by remember { mutableStateOf(false) }

    PomodoroTecTheme(darkTheme = isDarkTheme) {
        Column(
            Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)
                .safeDrawingPadding().verticalScroll(rememberScrollState()).padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically) {
                Text("Modo oscuro", color = MaterialTheme.colorScheme.onBackground)
                Switch(checked = isDarkTheme, onCheckedChange = { isDarkTheme = it })
            }
            if (BuildConfig.DEBUG) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Prueba rápida · 20 s / 12 s", color = MaterialTheme.colorScheme.onBackground)
                    Switch(checked = demoMode, enabled = !isRunning,
                        onCheckedChange = viewModel::setDemoMode)
                }
            }
            Image(painterResource(R.drawable.pomodoro), "Pomodoro", Modifier.size(72.dp))
            Text("Método Pomodoro", fontSize = 28.sp, fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground)
            Text(
                if (demoMode) "Demostración: 20 segundos de concentración y 12 de descanso."
                else "25 minutos de concentración y 5 minutos de descanso.",
                textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onBackground,
            )
            Text(if (currentPhase == Phase.FOCUS) "Tiempo de concentración" else "Tiempo de descanso",
                fontSize = 21.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
            Text(timeLeft, fontSize = 48.sp, fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground)
            CustomProgressBar(progress)
            Text("${(progress * 100).toInt()}%", color = MaterialTheme.colorScheme.onBackground)
            AnimatedWave(if (currentPhase == Phase.FOCUS) Color(0xFFB22222) else Color(0xFF2E8B57),
                Modifier.fillMaxWidth().height(32.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = {
                    if (isRunning) viewModel.pauseTimer()
                    else if (progress > 0f) viewModel.startTimer()
                    else viewModel.startFocusSession()
                }) { Text(if (isRunning) "Pausar" else if (progress > 0f) "Reanudar" else "Iniciar") }
                Button(onClick = viewModel::resetTimer) { Text("Reiniciar") }
            }
            if (currentPhase == Phase.BREAK) {
                Button(onClick = { PomodoroViewModel.skipBreak() }) { Text("Saltar descanso") }
            }
        }
    }
}

// Barra de progreso personalizada
                    CustomProgressBar(
                        progress = progress,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(4.dp)
                    )
                }

                // Porcentaje debajo de la barra
                Text(
                    // Porcentaje de progreso
                    text = "${(progress * 100).toInt()}%",
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 4.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))
                AnimatedWave(
                    color = if (currentPhase == Phase.FOCUS) Color(0xFFB22222) else Color(0xFF2E8B57),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp) // altura ajustable
                )
                // Botones con colores del tema
                Row(
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Button(
                        onClick = { viewModel.startFocusSession() },
                        enabled = !isRunning,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary,
                            disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                            disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
                        )
                    ) {
                        Text("Iniciar", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Button(
                        onClick = { viewModel.resetTimer() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        )
                    ) {
                        Text("Reiniciar", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            // Botón para saltar el descanso (visible solo en fase BREAK)
            if (isSkipBreakButtonVisible) {
                Button(
                    onClick = { PomodoroViewModel.skipBreak() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 70.dp)
                ) {
                    Text("Saltar Descanso", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }

            Button(
                onClick = {
                    val sessionDuration = 25 // Puedes reemplazarlo con la duración configurada por el usuario
                    val breakDuration = 5    // Puedes reemplazarlo con la duración configurada por el usuario
                    viewModel.updateDurations(sessionDuration, breakDuration)
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.White)
            ) {
                Text("Actualizar", color = Color(0xFFB22222), fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

// Barra de progreso personalizada con efecto de brillo
@Composable
fun CustomProgressBar(
    progress: Float,
    modifier: Modifier = Modifier
) {
    // Contenedor exterior con fondo
    Box(
        modifier = modifier
            .height(24.dp) // Altura aumentada
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp)) // Bordes redondeados
            .background(MaterialTheme.colorScheme.surfaceVariant)
    ) {
        // Barra de progreso interior con efecto shimmer
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(progress)
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.primary)
                .shimmerEffect() // Efecto de brillo
        )
    }
}
// Efecto de brillo animado para la barra de progreso
@Composable
fun Modifier.shimmerEffect(): Modifier = composed {
    // Animación infinita para el efecto de brillo
    val transition = rememberInfiniteTransition()
    val translateAnim = transition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1200,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Restart
        ), label = ""
    )
    // Aplica el gradiente animado
    background(
        brush = Brush.linearGradient(
            colors = listOf(
                MaterialTheme.colorScheme.primary.copy(alpha = 0.9f),
                MaterialTheme.colorScheme.primary,
                MaterialTheme.colorScheme.primary.copy(alpha = 0.9f)
            ),
            start = Offset(x = translateAnim.value - 1000, y = 0f),
            end = Offset(x = translateAnim.value, y = 0f)
        )
    )
}

@Composable
fun AnimatedWave(
    color: Color,
    modifier: Modifier = Modifier,
    amplitude: Float = 20f,
    waveLength: Float = 200f,
    animationDurationMillis: Int = 2000
) {
    // Animación que mueve la onda
    val infiniteTransition = rememberInfiniteTransition()
    val animatedOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 2 * Math.PI.toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = animationDurationMillis,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        )
    )

    Canvas(
        modifier = modifier
    ) {
        val width = size.width
        val height = size.height
        val path = Path().apply {
            moveTo(0f, height / 2)
            for (x in 0..width.toInt()) {
                val y = height / 2 + amplitude * sin(
                    2 * Math.PI * (x / waveLength) + animatedOffset
                ).toFloat()
                lineTo(x.toFloat(), y)
            }
            lineTo(width, height)
            lineTo(0f, height)
            close()
        }
        drawPath(path = path, color = color.copy(alpha = 0.6f))
    }
}

