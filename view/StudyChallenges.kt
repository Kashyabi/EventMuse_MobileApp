package com.example.eventmuseindividual.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.eventmuseindividual.model.Challenge
import com.example.eventmuseindividual.model.ChallengeStatus
import com.example.eventmuseindividual.ui.theme.LockInColors
import com.example.eventmuseindividual.viewmodel.StudyChallengesViewModel

@Composable
fun StudyChallengesScreen(
    onBack: () -> Unit,
    viewModel: StudyChallengesViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Column(
        Modifier
            .fillMaxSize()
            .background(LockInColors.Background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        ScreenHeader(
            title = "Challenges",
            onBack = onBack,
            trailing = {
                SmallCircleButton(Icons.Filled.Add, "Create challenge", viewModel::openCreate)
            }
        )

        state.errorMessage?.let {
            Box(
                Modifier
                    .padding(horizontal = 20.dp)
                    .fillMaxWidth()
                    .background(LockInColors.RedSoft, RoundedCornerShape(12.dp))
                    .padding(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(it, color = LockInColors.RedText, fontSize = 12.sp, modifier = Modifier.weight(1f))
                    TextButton(onClick = viewModel::dismissError) { Text("OK", color = LockInColors.RedText) }
                }
            }
            Spacer(Modifier.height(8.dp))
        }

        if (state.loading) {
            Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = LockInColors.Brown)
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item { SectionLabel("Active challenges") }
                if (state.active.isEmpty()) {
                    item {
                        Text(
                            "No active challenges yet. Tap + to start one.",
                            fontSize = 13.sp,
                            color = LockInColors.Muted
                        )
                    }
                }
                itemsIndexed(state.active, key = { _, c -> c.id }) { index, c ->
                    ActiveChallengeCard(
                        challenge = c,
                        container = if (index % 2 == 0) LockInColors.Yellow else LockInColors.Blue,
                        loggedToday = c.isLoggedOn(state.todayEpochDay),
                        onLog = { viewModel.logToday(c) },
                        onDelete = { viewModel.delete(c) }
                    )
                }

                item { SectionLabel("Finished") }
                if (state.finished.isEmpty()) {
                    item { Text("Nothing finished yet.", fontSize = 13.sp, color = LockInColors.Muted) }
                }
                items(state.finished, key = { it.id }) { c ->
                    FinishedChallengeRow(c, onDelete = { viewModel.delete(c) })
                }
            }
        }

        PrimaryButton(
            text = "+ Create challenge",
            onClick = viewModel::openCreate,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp)
        )
    }

    if (state.showCreate) {
        AlertDialog(
            onDismissRequest = viewModel::closeCreate,
            containerColor = LockInColors.Background,
            title = { Text("New challenge", fontWeight = FontWeight.Bold, color = LockInColors.Brown) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = state.newTitle,
                        onValueChange = viewModel::onTitleChange,
                        label = { Text("Name (e.g. 2 hours daily)") },
                        isError = state.titleError != null,
                        supportingText = state.titleError?.let { { Text(it) } },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = lockInFieldColors()
                    )
                    OutlinedTextField(
                        value = state.newSubtitle,
                        onValueChange = viewModel::onSubtitleChange,
                        label = { Text("Description (optional)") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = lockInFieldColors()
                    )
                    OutlinedTextField(
                        value = state.newDays,
                        onValueChange = viewModel::onDaysChange,
                        label = { Text("Number of days") },
                        isError = state.daysError != null,
                        supportingText = state.daysError?.let { { Text(it) } },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = lockInFieldColors()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = viewModel::createChallenge,
                    enabled = !state.saving,
                    colors = ButtonDefaults.buttonColors(containerColor = LockInColors.Brown)
                ) { Text("Create") }
            },
            dismissButton = {
                TextButton(onClick = viewModel::closeCreate) { Text("Cancel", color = LockInColors.Brown) }
            }
        )
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(text, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = LockInColors.Muted)
}

@Composable
private fun ActiveChallengeCard(
    challenge: Challenge,
    container: Color,
    loggedToday: Boolean,
    onLog: () -> Unit,
    onDelete: () -> Unit
) {
    LockInCard(container = container) {
        Row(verticalAlignment = Alignment.Top) {
            Column(Modifier.weight(1f)) {
                Text(challenge.title, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = LockInColors.Brown)
                if (challenge.subtitle.isNotBlank()) {
                    Text(challenge.subtitle, fontSize = 12.sp, color = LockInColors.Brown.copy(alpha = 0.7f))
                } else {
                    Text("${challenge.totalDays}-day challenge", fontSize = 12.sp, color = LockInColors.Brown.copy(alpha = 0.7f))
                }
            }
            Pill(if (loggedToday) "Done today" else "On track", Color.White)
        }
        Spacer(Modifier.height(12.dp))
        LinearProgressIndicator(
            progress = { challenge.progress },
            modifier = Modifier.fillMaxWidth().height(6.dp),
            color = LockInColors.Brown,
            trackColor = Color.White.copy(alpha = 0.7f),
            strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
        )
        Spacer(Modifier.height(6.dp))
        Row {
            Text(
                "Day ${challenge.daysCompleted} of ${challenge.totalDays}",
                fontSize = 11.sp,
                color = LockInColors.Brown,
                modifier = Modifier.weight(1f)
            )
            Text("${(challenge.progress * 100).toInt()}%", fontSize = 11.sp, color = LockInColors.Brown)
        }
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onLog, enabled = !loggedToday) {
                Icon(Icons.Filled.CheckCircleOutline, null, modifier = Modifier.size(16.dp), tint = LockInColors.Brown)
                Spacer(Modifier.width(6.dp))
                Text(
                    if (loggedToday) "Logged" else "Log today",
                    color = LockInColors.Brown,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.sp
                )
            }
            Spacer(Modifier.weight(1f))
            IconButton(onClick = onDelete) {
                Icon(Icons.Filled.Delete, "Delete", tint = LockInColors.Brown.copy(alpha = 0.6f), modifier = Modifier.size(18.dp))
            }
        }
    }
}

@Composable
private fun FinishedChallengeRow(challenge: Challenge, onDelete: () -> Unit) {
    val completed = challenge.statusEnum == ChallengeStatus.COMPLETED
    LockInCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                if (completed) Icons.Filled.CheckCircleOutline else Icons.Filled.Close,
                null,
                tint = if (completed) LockInColors.GreenText else LockInColors.RedText,
                modifier = Modifier.size(20.dp)
            )
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(challenge.title, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = LockInColors.Brown)
                Text(
                    "${challenge.daysCompleted} of ${challenge.totalDays} days",
                    fontSize = 11.sp,
                    color = LockInColors.Muted
                )
            }
            Pill(
                if (completed) "Completed" else "Failed",
                if (completed) LockInColors.GreenSoft else LockInColors.RedSoft,
                if (completed) LockInColors.GreenText else LockInColors.RedText
            )
            IconButton(onClick = onDelete) {
                Icon(Icons.Filled.Delete, "Delete", tint = LockInColors.Muted, modifier = Modifier.size(18.dp))
            }
        }
    }
}
