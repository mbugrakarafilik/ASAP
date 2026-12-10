package com.asap.app.ui.login

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.asap.app.features.auth.LoginViewModel
import com.asap.app.ui.components.CarIllustration
import com.asap.app.ui.components.HeaderWave
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    viewModel: LoginViewModel = remember { LoginViewModel() },
    onLoginSuccess: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()
    val focusManager = LocalFocusManager.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    var showSettingsDialog by remember { mutableStateOf(false) }
    var showLanguageDropdown by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFFAFBFD)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header & Car Illustration Box
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    // Header wave background
                    HeaderWave(
                        onSettingsClick = { showSettingsDialog = true }
                    )

                    // Car illustration straddling the wave curve
                    CarIllustration(
                        modifier = Modifier
                            .offset(y = 175.dp)
                    )
                }

                Spacer(modifier = Modifier.height(75.dp))

                // Login Form Area
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Kullanıcı adı TextField
                    OutlinedTextField(
                        value = uiState.username,
                        onValueChange = viewModel::onUsernameChanged,
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Outlined.Person,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                    tint = Color(0xFF2980B9)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Kullanıcı adı", color = Color(0xFF2980B9))
                            }
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF2980B9),
                            unfocusedBorderColor = Color(0xFFCFD8DC),
                            focusedContainerColor = Color(0xFFF4F6F7),
                            unfocusedContainerColor = Color(0xFFF4F6F7)
                        ),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { focusManager.moveFocus(FocusDirection.Down) }
                        )
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // Parola TextField
                    OutlinedTextField(
                        value = uiState.password,
                        onValueChange = viewModel::onPasswordChanged,
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Outlined.Lock,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                    tint = Color(0xFF2980B9)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Parola", color = Color(0xFF2980B9))
                            }
                        },
                        trailingIcon = {
                            IconButton(onClick = viewModel::togglePasswordVisibility) {
                                Icon(
                                    imageVector = if (uiState.isPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                    contentDescription = if (uiState.isPasswordVisible) "Parolayı Gizle" else "Parolayı Göster",
                                    tint = Color(0xFF78909C)
                                )
                            }
                        },
                        visualTransformation = if (uiState.isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF2980B9),
                            unfocusedBorderColor = Color(0xFFCFD8DC),
                            focusedContainerColor = Color(0xFFF4F6F7),
                            unfocusedContainerColor = Color(0xFFF4F6F7)
                        ),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = {
                                focusManager.clearFocus()
                                viewModel.login()
                            }
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Remember Me & Forgot Password Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Switch + "Beni hatırla"
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.clickable { viewModel.toggleRememberMe(!uiState.rememberMe) }
                        ) {
                            Switch(
                                checked = uiState.rememberMe,
                                onCheckedChange = viewModel::toggleRememberMe,
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = Color(0xFF78909C),
                                    uncheckedThumbColor = Color.White,
                                    uncheckedTrackColor = Color(0xFFB0BEC5)
                                )
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Beni hatırla",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF2C3E50)
                            )
                        }

                        // "Şifremi unuttum" Button
                        TextButton(
                            onClick = {
                                scope.launch {
                                    snackbarHostState.showSnackbar("Şifre sıfırlama bağlantısı gönderildi.")
                                }
                            }
                        ) {
                            Text(
                                text = "Şifremi unuttum",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFE67E22),
                                textDecoration = TextDecoration.Underline
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(38.dp))

                    // Giriş Button (Pill shaped with Orange Gradient)
                    val buttonGradient = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFFFFB300),
                            Color(0xFFFB8C00),
                            Color(0xFFF57C00)
                        )
                    )

                    Button(
                        onClick = {
                            focusManager.clearFocus()
                            viewModel.login()
                        },
                        enabled = !uiState.isLoading,
                        modifier = Modifier
                            .fillMaxWidth(0.85f)
                            .height(56.dp)
                            .background(buttonGradient, shape = RoundedCornerShape(50)),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Transparent,
                            disabledContainerColor = Color(0x66FFB300)
                        ),
                        shape = RoundedCornerShape(50),
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 6.dp,
                            pressedElevation = 2.dp
                        )
                    ) {
                        if (uiState.isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                color = Color.White,
                                strokeWidth = 2.5.dp
                            )
                        } else {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = "Giriş",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.width(16.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(44.dp))

                    // Bottom Language Selector ("Dil seçimi: 🇹🇷 TR")
                    Box(modifier = Modifier.padding(bottom = 24.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.clickable { showLanguageDropdown = true }
                        ) {
                            Text(
                                text = "Dil seçimi: ",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color(0xFF2C3E50)
                            )
                            Text(
                                text = if (uiState.selectedLanguage == "TR") "🇹🇷 TR" else "🇬🇧 EN",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF2980B9)
                            )
                        }

                        DropdownMenu(
                            expanded = showLanguageDropdown,
                            onDismissRequest = { showLanguageDropdown = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("🇹🇷 Türkçe (TR)") },
                                onClick = {
                                    viewModel.changeLanguage("TR")
                                    showLanguageDropdown = false
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("🇬🇧 English (EN)") },
                                onClick = {
                                    viewModel.changeLanguage("EN")
                                    showLanguageDropdown = false
                                }
                            )
                        }
                    }
                }
            }

            // Snackbar for messages
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier.align(Alignment.BottomCenter)
            )

            // Settings Dialog
            if (showSettingsDialog) {
                AlertDialog(
                    onDismissRequest = { showSettingsDialog = false },
                    title = { Text("ASAP Ayarları") },
                    text = {
                        Column {
                            Text("Sunucu Adresi: .NET Core Web API")
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Versiyon: 1.0.0 (ASAP Baseline)")
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = { showSettingsDialog = false }) {
                            Text("Tamam")
                        }
                    }
                )
            }

            // Error Dialog
            uiState.errorMessage?.let { errorMsg ->
                AlertDialog(
                    onDismissRequest = viewModel::clearError,
                    title = { Text("Hata") },
                    text = { Text(errorMsg) },
                    confirmButton = {
                        TextButton(onClick = viewModel::clearError) {
                            Text("Tamam")
                        }
                    }
                )
            }

            // Login Success Dialog
            if (uiState.isLoggedIn) {
                AlertDialog(
                    onDismissRequest = {},
                    title = { Text("Giriş Başarılı!") },
                    text = { Text("Hoş geldiniz, ${uiState.username}!\nASAP Otomotiv sistemine giriş yapıldı.") },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                onLoginSuccess()
                            }
                        ) {
                            Text("Devam Et")
                        }
                    }
                )
            }
        }
    }
}
