package com.example.kachau.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import com.example.kachau.data.AppDatabase
import com.example.kachau.data.UserEntity
import com.example.kachau.model.SessionManager
import com.example.kachau.ui.theme.BrandCyan
import com.example.kachau.ui.theme.BrandOrange
// Imports do Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.userProfileChangeRequest

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit) {
    var nome by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isRegistering by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) } // Loading para a rede

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val db = remember { AppDatabase.getDatabase(context) }

    // Inicializa o Firebase Auth
    val auth = remember { FirebaseAuth.getInstance() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BrandCyan)
    ) {
        // Barra Superior
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .background(BrandOrange)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = if (isRegistering) "CRIE SUA CONTA" else "ACESSE SUA CONTA",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            if (isRegistering) {
                OutlinedTextField(
                    value = nome,
                    onValueChange = { nome = it },
                    placeholder = { Text("Seu Nome Completo", color = Color.Gray) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White, RoundedCornerShape(8.dp)),
                    shape = RoundedCornerShape(8.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                placeholder = { Text("Email", color = Color.Gray) },
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, RoundedCornerShape(8.dp)),
                shape = RoundedCornerShape(8.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                placeholder = { Text("Senha", color = Color.Gray) },
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, RoundedCornerShape(8.dp)),
                shape = RoundedCornerShape(8.dp),
                visualTransformation = PasswordVisualTransformation(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
            )

            Spacer(modifier = Modifier.height(24.dp))

            if (isLoading) {
                CircularProgressIndicator(color = Color.White)
            } else {
                Button(
                    onClick = {
                        if (email.isNotEmpty() && password.isNotEmpty()) {
                            isLoading = true

                            if (isRegistering) {
                                // --- CADASTRO COM FIREBASE ---
                                if (nome.isEmpty()) {
                                    Toast.makeText(context, "Preencha o nome", Toast.LENGTH_SHORT).show()
                                    isLoading = false
                                } else {
                                    // 1. Cria no Firebase
                                    auth.createUserWithEmailAndPassword(email, password)
                                        .addOnCompleteListener { task ->
                                            if (task.isSuccessful) {
                                                // Sucesso no Firebase! Agora salva o Nome.
                                                val userFirebase = auth.currentUser
                                                val profileUpdates = userProfileChangeRequest { displayName = nome }

                                                userFirebase?.updateProfile(profileUpdates)?.addOnCompleteListener {
                                                    // Depois de atualizar o perfil na nuvem, salvamos no SQLite e Sessão
                                                    scope.launch {
                                                        // Salva backup no Room (Requisito SQLite)
                                                        val novoUsuario = UserEntity(nome = nome, email = email, senha = password)
                                                        db.userDao().insertUser(novoUsuario)

                                                        // Salva Sessão
                                                        SessionManager.login(context, nome, email)

                                                        Toast.makeText(context, "Conta criada na Nuvem!", Toast.LENGTH_SHORT).show()
                                                        isLoading = false
                                                        onLoginSuccess()
                                                    }
                                                }
                                            } else {
                                                // Erro no Firebase (ex: senha fraca, email repetido)
                                                Toast.makeText(context, "Erro: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                                                isLoading = false
                                            }
                                        }
                                }
                            } else {
                                // --- LOGIN COM FIREBASE ---
                                auth.signInWithEmailAndPassword(email, password)
                                    .addOnCompleteListener { task ->
                                        if (task.isSuccessful) {
                                            val user = auth.currentUser
                                            val nomeUsuario = user?.displayName ?: "Usuário"

                                            // Atualiza sessão
                                            SessionManager.login(context, nomeUsuario, email)

                                            Toast.makeText(context, "Login realizado via Firebase!", Toast.LENGTH_SHORT).show()
                                            isLoading = false
                                            onLoginSuccess()
                                        } else {
                                            Toast.makeText(context, "Falha no Login: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                                            isLoading = false
                                        }
                                    }
                            }
                        } else {
                            Toast.makeText(context, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.width(200.dp).height(50.dp)
                ) {
                    Text(
                        text = if (isRegistering) "Cadastrar" else "Entrar",
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (!isRegistering) {
                Text(
                    text = "Esqueceu a senha?",
                    color = Color.Black,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable {
                        // Dica extra: Firebase tem recuperação de senha fácil
                        if (email.isNotEmpty()) {
                            auth.sendPasswordResetEmail(email)
                                .addOnSuccessListener { Toast.makeText(context, "Email de recuperação enviado!", Toast.LENGTH_SHORT).show() }
                                .addOnFailureListener { Toast.makeText(context, "Digite seu email no campo primeiro.", Toast.LENGTH_SHORT).show() }
                        } else {
                            Toast.makeText(context, "Digite seu email para recuperar.", Toast.LENGTH_SHORT).show()
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = if (isRegistering) "Já tem conta? Faça Login" else "Não tem conta? Cadastre-se",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { isRegistering = !isRegistering }
            )

            Spacer(modifier = Modifier.weight(1f))

            Text(text = "A sua loja de tecnologia", color = Color.White, fontSize = 14.sp)
        }
    }
}