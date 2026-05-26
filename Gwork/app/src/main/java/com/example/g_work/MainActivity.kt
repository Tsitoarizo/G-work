package com.example.g_work

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.biometric.BiometricPrompt
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.g_work.ui.screens.*
import com.example.g_work.ui.theme.GworkTheme
import java.util.concurrent.Executor

class MainActivity : FragmentActivity() {
    private lateinit var executor: Executor
    private lateinit var biometricPrompt: BiometricPrompt
    private lateinit var promptInfo: BiometricPrompt.PromptInfo
    private var navController: NavHostController? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        executor = ContextCompat.getMainExecutor(this)
        
        // Initialisation du prompt biométrique
        setupBiometric()

        setContent {
            GworkTheme {
                val currentNavController = rememberNavController()
                navController = currentNavController
                
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NavHost(navController = currentNavController, startDestination = "login") {
                        composable("login") { 
                            LoginScreen(
                                onLoginSuccess = { currentNavController.navigate("dashboard") },
                                onBiometricClick = { showBiometricPrompt() }
                            ) 
                        }
                        composable("dashboard") { 
                            DashboardScreen(
                                onNavigate = { route -> currentNavController.navigate(route) }
                            ) 
                        }
                        composable("presence") {
                            PresenceScreen(onBack = { currentNavController.popBackStack() })
                        }
                        composable("leaves") {
                            LeavesScreen(onBack = { currentNavController.popBackStack() })
                        }
                        composable("payslips") {
                            PayslipsScreen(onBack = { currentNavController.popBackStack() })
                        }
                        composable("expenses") {
                            ExpensesScreen(onBack = { currentNavController.popBackStack() })
                        }
                        composable("rh_dashboard") {
                            RHDashboardScreen(onBack = { currentNavController.popBackStack() })
                        }
                    }
                }
            }
        }
    }

    private fun setupBiometric() {
        biometricPrompt = BiometricPrompt(this, executor,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    super.onAuthenticationSucceeded(result)
                    // Navigation vers le dashboard après succès
                    navController?.navigate("dashboard")
                }
            })

        promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle("Authentification G-work")
            .setSubtitle("Utilisez votre empreinte pour vous connecter")
            .setNegativeButtonText("Utiliser mon mot de passe")
            .build()
    }

    private fun showBiometricPrompt() {
        biometricPrompt.authenticate(promptInfo)
    }
}
