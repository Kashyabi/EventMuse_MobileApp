package com.example.eventmuseindividual.view

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.eventmuseindividual.R
import com.example.eventmuseindividual.ui.theme.*

@Composable
fun LoginScreen(
    onLogin: (email: String, password: String, onResult: (Boolean, String) -> Unit) -> Unit,
    onForgotPassword: (email: String, onResult: (Boolean, String) -> Unit) -> Unit,
    onLoginSuccess: () -> Unit,
    onCreateAccount: () -> Unit,
    onBack: () -> Unit = {}
) {
    val context = LocalContext.current
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    var loading by remember { mutableStateOf(false) }

    Box(
        Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFB49CF0),
                        Color(0xFFC7B1F4),
                        Color(0xFFE8D3F7),
                        Color(0xFFF9E2EE)
                    )
                )
            )
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            // Top Bar
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.White, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = Ink
                    )
                }

                Surface(
                    shape = RoundedCornerShape(50.dp),
                    color = Color.White,
                    shadowElevation = 2.dp
                ) {
                    Row(
                        Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            Modifier
                                .size(16.dp)
                                .background(PurpleDark, RoundedCornerShape(3.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_event),
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(10.dp)
                            )
                        }
                        Spacer(Modifier.width(6.dp))
                        Text(
                            "EventMuse",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Ink
                        )
                    }
                }
            }

            Spacer(Modifier.height(32.dp))

            // Header Title & Subtitle
            Text(
                "Welcome back",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )
            Spacer(Modifier.height(6.dp))
            Text(
                "Log in to continue planning your events.",
                fontSize = 13.sp,
                color = InkSoft
            )

            Spacer(Modifier.height(24.dp))

            // Form Card (White Rounded Container)
            Card(
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(
                    Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Email Field
                    Column(Modifier.fillMaxWidth()) {
                        Text("Email", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = InkSoft)
                        Spacer(Modifier.height(6.dp))
                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            leadingIcon = {
                                Icon(imageVector = Icons.Default.Email, contentDescription = null, tint = InkSoft, modifier = Modifier.size(20.dp))
                            },
                            placeholder = { Text("maya.lin@eventmuse.app", color = InkSoft.copy(alpha = 0.5f)) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PurpleDark,
                                unfocusedBorderColor = FieldBorder,
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White
                            )
                        )
                    }

                    // Password Field
                    Column(Modifier.fillMaxWidth()) {
                        Text("Password", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = InkSoft)
                        Spacer(Modifier.height(6.dp))
                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            leadingIcon = {
                                Icon(imageVector = Icons.Default.Lock, contentDescription = null, tint = InkSoft, modifier = Modifier.size(20.dp))
                            },
                            trailingIcon = {
                                TextButton(onClick = { passwordVisible = !passwordVisible }) {
                                    Text(
                                        if (passwordVisible) "Hide" else "Show",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = PurpleDark
                                    )
                                }
                            },
                            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            placeholder = { Text("••••••••", color = InkSoft.copy(alpha = 0.5f)) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PurpleDark,
                                unfocusedBorderColor = FieldBorder,
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White
                            )
                        )
                    }

                    // Forgot Password
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
                        Text(
                            "Forgot password?",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = PurpleDark,
                            modifier = Modifier.clickable {
                                if (!email.contains("@")) {
                                    error = "Enter your email first to reset your password."
                                } else {
                                    error = null
                                    onForgotPassword(email.trim()) { _, msg ->
                                        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                                    }
                                }
                            }
                        )
                    }

                    error?.let {
                        Text(it, color = ErrorRed, fontSize = 12.sp)
                    }

                    Spacer(Modifier.height(4.dp))

                    // Log in Button
                    Button(
                        onClick = {
                            error = when {
                                !email.contains("@") -> "Enter a valid email."
                                password.length < 6 -> "Password must be at least 6 characters."
                                else -> null
                            }
                            if (error == null) {
                                loading = true
                                onLogin(email.trim(), password) { success, msg ->
                                    loading = false
                                    Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                                    if (success) onLoginSuccess()
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PurpleDark)
                    ) {
                        Text(
                            if (loading) "Please wait..." else "Log in",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            // Footer Link
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("New here? ", fontSize = 13.sp, color = InkSoft)
                Text(
                    "Create an account",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = PurpleDark,
                    modifier = Modifier.clickable { onCreateAccount() }
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "Login Screen")
@Composable
fun LoginScreenPreview() {
    EventMuseIndividualTheme {
        LoginScreen(
            onLogin = { _, _, _ -> },
            onForgotPassword = { _, _ -> },
            onLoginSuccess = {},
            onCreateAccount = {},
            onBack = {}
        )
    }
}
