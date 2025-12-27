package com.example.petbuddy.ui.theme.navgraph

import androidx.compose.runtime.Composable
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.petbuddy.ui.theme.splash.SplashScreen
import com.example.petbuddy.ui.theme.onboarding.OnboardingScreen1
import com.example.petbuddy.ui.theme.onboarding.OnboardingScreen2
import com.example.petbuddy.ui.theme.onboarding.OnboardingScreen3
import com.example.petbuddy.ui.theme.onboarding.OnboardingScreen4
import com.example.petbuddy.ui.theme.access.UserAccessScreen
import com.example.petbuddy.ui.theme.login.PetOwnerLoginScreen
import com.example.petbuddy.ui.theme.login.ClinicOwnerLoginScreen
import com.example.petbuddy.ui.theme.login.ForgotPasswordScreen
import com.example.petbuddy.ui.theme.login.ClinicOwnerForgotPasswordScreen
import com.example.petbuddy.ui.theme.home.HomeScreen
import com.example.petbuddy.ui.theme.home.ClinicOwnerHomeScreen
import com.example.petbuddy.ui.theme.home.ClinicOwnerAppointmentsScreen
import com.example.petbuddy.ui.theme.home.ClinicOwnerPatientsScreen
import com.example.petbuddy.ui.theme.home.ClinicOwnerNotificationsScreen
import com.example.petbuddy.ui.theme.home.ClinicOwnerProfileScreen
import com.example.petbuddy.ui.theme.home.ClinicOwnerEditProfileScreen
import com.example.petbuddy.ui.theme.home.ClinicOwnerServicesManagementScreen
import com.example.petbuddy.ui.theme.home.ClinicOwnerLogoutScreen
import com.example.petbuddy.ui.theme.home.QuickSearchScreen
import com.example.petbuddy.ui.theme.home.AIPhotoMatchingScreen
import com.example.petbuddy.ui.theme.home.AIAnalysisScreen
import com.example.petbuddy.ui.theme.home.MatchDetailsScreen
import com.example.petbuddy.ui.theme.home.ViewSideBySideScreen
import com.example.petbuddy.ui.theme.home.ConfirmMatchScreen
import com.example.petbuddy.ui.theme.home.ReportLostPetScreen
import com.example.petbuddy.ui.theme.home.UploadPhotosScreen
import com.example.petbuddy.ui.theme.home.PetDetailsScreen
import com.example.petbuddy.ui.theme.home.IdentificationScreen
import com.example.petbuddy.ui.theme.home.LastSeenLocationScreen
import com.example.petbuddy.ui.theme.home.CaseTrackingScreen
import com.example.petbuddy.ui.theme.home.StatusUpdatesScreen
import com.example.petbuddy.ui.theme.home.NotificationsScreen
import com.example.petbuddy.ui.theme.home.PetDetailsViewScreen
import com.example.petbuddy.ui.theme.home.ContactOwnerScreen
import com.example.petbuddy.ui.theme.home.ShareAlertScreen
import com.example.petbuddy.ui.theme.home.MyPetsScreen
import com.example.petbuddy.ui.theme.home.AddPetProfileScreen
import com.example.petbuddy.ui.theme.home.PetProfileScreen
import com.example.petbuddy.ui.theme.home.MedicalRecordsScreen
import com.example.petbuddy.ui.theme.home.VaccinationScheduleScreen
import com.example.petbuddy.ui.theme.home.MedicationRemindersScreen
import com.example.petbuddy.ui.theme.home.NutritionMealPlanScreen
import com.example.petbuddy.ui.theme.home.GroomingScheduleScreen
import com.example.petbuddy.ui.theme.home.BookGroomingServiceScreen
import com.example.petbuddy.ui.theme.home.ServiceDetailsScreen
import com.example.petbuddy.ui.theme.home.PaymentScreen
import com.example.petbuddy.ui.theme.home.CommunityScreen
import com.example.petbuddy.ui.theme.home.ShareYourStoryScreen
import com.example.petbuddy.ui.theme.home.ProfileScreen
import com.example.petbuddy.ui.theme.home.EditProfileScreen
import com.example.petbuddy.ui.theme.home.SettingsScreen
import com.example.petbuddy.ui.theme.home.LogoutScreen
import com.example.petbuddy.ui.theme.OnboardingScreens.VerificationScreen
import com.example.petbuddy.ui.theme.OnboardingScreens.ClinicOwnerVerificationScreen
import com.example.petbuddy.ui.theme.OnboardingScreens.CreateNewPasswordScreen
import com.example.petbuddy.ui.theme.OnboardingScreens.ClinicOwnerCreateNewPasswordScreen
import com.example.petbuddy.ui.theme.OnboardingScreens.CreateAccountScreen
import com.example.petbuddy.ui.theme.OnboardingScreens.ClinicOwnerCreateAccountScreen
import com.example.petbuddy.ui.theme.OnboardingScreens.CompleteProfileScreen
import com.example.petbuddy.ui.theme.OnboardingScreens.ClinicOwnerCompleteProfileScreen

@Composable
fun AppNavHost() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        composable("splash") {
            SplashScreen {
                navController.navigate("onboarding1") {
                    popUpTo("splash") { inclusive = true }
                }
            }
        }

        composable("onboarding1") {
            OnboardingScreen1 {
                navController.navigate("onboarding2")
            }
        }

        composable("onboarding2") {
            OnboardingScreen2 {
                navController.navigate("onboarding3")
            }
        }

        composable("onboarding3") {
            OnboardingScreen3 {
                navController.navigate("onboarding4")
            }
        }

        composable("onboarding4") {
            OnboardingScreen4 {
                navController.navigate("user_access")
            }
        }

        composable("user_access") {
            UserAccessScreen(
                onPetOwnerLogin = {
                    navController.navigate("pet_owner_login")
                },
                onClinicOwnerLogin = {
                    navController.navigate("clinic_owner_login")
                }
            )
        }

        composable("pet_owner_login") {
            PetOwnerLoginScreen(
                onSignIn = {
                    navController.navigate("home") {
                        popUpTo("splash") { inclusive = true }
                    }
                },
                onSignUp = {
                    navController.navigate("create_account")
                },
                onForgotPassword = {
                    navController.navigate("forgot_password")
                }
            )
        }

        composable("clinic_owner_login") {
            ClinicOwnerLoginScreen(
                onSignIn = {
                    navController.navigate("clinic_owner_home") {
                        popUpTo("splash") { inclusive = true }
                    }
                },
                onSignUp = {
                    // Navigate to create account for clinic owners
                    navController.navigate("clinic_owner_create_account")
                },
                onForgotPassword = {
                    navController.navigate("clinic_owner_forgot_password")
                }
            )
        }

        composable("create_account") {
            CreateAccountScreen(
                onBack = {
                    navController.popBackStack()
                },
                onCreateAccount = {
                    // After successful account creation, navigate to complete profile
                    navController.navigate("complete_profile")
                },
                onSignIn = {
                    // Navigate back to login screen
                    navController.popBackStack()
                }
            )
        }

        composable("clinic_owner_create_account") {
            ClinicOwnerCreateAccountScreen(
                onBack = {
                    navController.popBackStack()
                },
                onCreateAccount = {
                    // After successful account creation, navigate to clinic owner complete profile
                    navController.navigate("clinic_owner_complete_profile")
                },
                onSignIn = {
                    // Navigate back to clinic owner login screen
                    navController.popBackStack()
                }
            )
        }

        composable("complete_profile") {
            CompleteProfileScreen(
                onComplete = {
                    // After completing profile, navigate to home
                    navController.navigate("home") {
                        popUpTo("splash") { inclusive = true }
                    }
                },
                onSkip = {
                    // Skip profile completion and go to home
                    navController.navigate("home") {
                        popUpTo("splash") { inclusive = true }
                    }
                }
            )
        }

        composable("clinic_owner_complete_profile") {
            ClinicOwnerCompleteProfileScreen(
                onComplete = {
                    navController.navigate("clinic_owner_home") {
                        popUpTo("splash") { inclusive = true }
                    }
                },
                onSkip = {
                    navController.navigate("clinic_owner_home") {
                        popUpTo("splash") { inclusive = true }
                    }
                }
            )
        }

        composable("forgot_password") {
            ForgotPasswordScreen(
                onBack = {
                    navController.popBackStack()
                },
                onSendResetCode = {
                    navController.navigate("verification")
                }
            )
        }

        composable("clinic_owner_forgot_password") {
            ClinicOwnerForgotPasswordScreen(
                onBack = {
                    navController.popBackStack()
                },
                onSendResetCode = {
                    navController.navigate("clinic_owner_verification")
                }
            )
        }

        composable("verification") {
            VerificationScreen(
                onBack = {
                    navController.popBackStack()
                },
                onVerify = {
                    navController.navigate("create_new_password")
                },
                onResend = {
                    // Resend OTP logic
                }
            )
        }

        composable("clinic_owner_verification") {
            ClinicOwnerVerificationScreen(
                onBack = {
                    navController.popBackStack()
                },
                onVerify = {
                    navController.navigate("clinic_owner_create_new_password")
                },
                onResend = {
                    // Resend OTP logic
                }
            )
        }

        composable("create_new_password") {
            CreateNewPasswordScreen(
                onBack = {
                    navController.popBackStack()
                },
                onPasswordResetSuccess = {
                    // Navigate back to login screen after successful password reset
                    // Clear the entire password reset flow (forgot_password, verification, create_new_password)
                    navController.navigate("pet_owner_login") {
                        popUpTo("forgot_password") { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable("clinic_owner_create_new_password") {
            ClinicOwnerCreateNewPasswordScreen(
                onBack = {
                    navController.popBackStack()
                },
                onPasswordResetSuccess = {
                    // Navigate back to clinic owner login screen after successful password reset
                    // Clear the entire password reset flow (clinic_owner_forgot_password, clinic_owner_verification, clinic_owner_create_new_password)
                    navController.navigate("clinic_owner_login") {
                        popUpTo("clinic_owner_forgot_password") { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable("home") {
            HomeScreen(
                onSearchClick = {
                    navController.navigate("quick_search")
                },
                onAIScanClick = {
                    navController.navigate("ai_photo_matching") {
                        launchSingleTop = true
                    }
                },
                onReportClick = {
                    navController.navigate("report_lost_pet")
                },
                onNotificationsClick = {
                    navController.navigate("notifications")
                },
                onPetCareClick = {
                    navController.navigate("my_pets") {
                        launchSingleTop = true
                    }
                },
                onCommunityClick = {
                    navController.navigate("community") {
                        launchSingleTop = true
                    }
                },
                onProfileClick = {
                    navController.navigate("profile") {
                        launchSingleTop = true
                    }
                }
            )
        }

        composable("clinic_owner_home") {
            ClinicOwnerHomeScreen(
                onAppointmentsClick = {
                    navController.navigate("clinic_owner_appointments") {
                        launchSingleTop = true
                    }
                },
                onPatientsClick = {
                    navController.navigate("clinic_owner_patients") {
                        launchSingleTop = true
                    }
                },
                onNotificationsClick = {
                    navController.navigate("clinic_owner_notifications") {
                        launchSingleTop = true
                    }
                },
                onProfileClick = {
                    navController.navigate("clinic_owner_profile") {
                        launchSingleTop = true
                    }
                }
            )
        }
        
        composable("clinic_owner_appointments") {
            ClinicOwnerAppointmentsScreen(
                onBack = {
                    navController.popBackStack()
                },
                onAppointmentClick = { appointmentId ->
                    // TODO: Navigate to appointment details screen when created
                }
            )
        }
        
        composable("clinic_owner_patients") {
            ClinicOwnerPatientsScreen(
                onBack = {
                    navController.popBackStack()
                },
                onPatientClick = { patientId ->
                    // TODO: Navigate to patient details screen when created
                }
            )
        }
        
        composable("clinic_owner_notifications") {
            ClinicOwnerNotificationsScreen(
                onBack = {
                    navController.popBackStack()
                },
                onMarkAllRead = {
                    // TODO: Handle mark all as read
                },
                onNotificationClick = { notificationId ->
                    // TODO: Navigate to notification details screen when created
                }
            )
        }
        
        composable("clinic_owner_profile") {
            ClinicOwnerProfileScreen(
                onBack = {
                    navController.popBackStack()
                },
                onEditProfile = {
                    navController.navigate("clinic_owner_edit_profile") {
                        launchSingleTop = true
                    }
                },
                onServicesManagement = {
                    navController.navigate("clinic_owner_services_management") {
                        launchSingleTop = true
                    }
                },
                onLogout = {
                    navController.navigate("clinic_owner_logout") {
                        launchSingleTop = true
                    }
                }
            )
        }
        
        composable("clinic_owner_edit_profile") {
            ClinicOwnerEditProfileScreen(
                onBack = {
                    navController.popBackStack()
                },
                onProfilePictureClick = {
                    // TODO: Handle profile picture click - open camera or gallery
                },
                onSaveChanges = {
                    // Navigate back to profile screen after saving
                    navController.popBackStack()
                }
            )
        }
        
        composable("clinic_owner_services_management") {
            ClinicOwnerServicesManagementScreen(
                onBack = {
                    navController.popBackStack()
                },
                onAddService = {
                    // TODO: Navigate to add service screen when created
                },
                onEditService = { serviceId ->
                    // TODO: Navigate to edit service screen when created
                },
                onDeleteService = { serviceId ->
                    // TODO: Handle delete service
                }
            )
        }
        
        composable("clinic_owner_logout") {
            ClinicOwnerLogoutScreen(
                onBack = {
                    navController.popBackStack()
                },
                onYesLogout = {
                    // Navigate to login screen and clear back stack
                    navController.navigate("clinic_owner_login") {
                        popUpTo("splash") { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onCancel = {
                    navController.popBackStack()
                }
            )
        }
        
        composable("quick_search") {
            QuickSearchScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable("ai_photo_matching") {
            AIPhotoMatchingScreen(
                onBack = {
                    navController.popBackStack()
                },
                onCapture = {
                    navController.navigate("ai_analysis") {
                        launchSingleTop = true
                    }
                },
                onUpload = {
                    // Handle photo upload
                },
                onEnhance = {
                    // Handle photo enhancement
                }
            )
        }
        
        composable("ai_analysis") {
            AIAnalysisScreen(
                onBack = {
                    navController.popBackStack()
                },
                onMatchClick = { petName ->
                    navController.navigate("match_details")
                }
            )
        }
        
        composable("match_details") {
            MatchDetailsScreen(
                onBack = {
                    navController.popBackStack()
                },
                onConfirmMatch = {
                    navController.navigate("confirm_match")
                },
                onContactOwner = {
                    navController.navigate("pet_details_view")
                },
                onViewSideBySide = {
                    navController.navigate("view_side_by_side")
                }
            )
        }
        
        composable("pet_details_view") {
            PetDetailsViewScreen(
                onBack = {
                    navController.popBackStack()
                },
                onCall = {
                    // Handle call
                },
                onMessage = {
                    // Handle message
                },
                onEmail = {
                    // Handle email
                },
                onContactOwner = {
                    navController.navigate("contact_owner") {
                        launchSingleTop = true
                    }
                }
            )
        }
        
        composable("contact_owner") {
            ContactOwnerScreen(
                onBack = {
                    navController.popBackStack()
                },
                onCall = {
                    // Handle call
                },
                onTextMessage = {
                    // Handle text message
                },
                onEmail = {
                    // Handle email
                },
                onSendMessage = {
                    // Navigate to share alert screen
                    navController.navigate("share_alert") {
                        launchSingleTop = true
                    }
                }
            )
        }
        
        composable("share_alert") {
            ShareAlertScreen(
                onBack = {
                    navController.popBackStack()
                },
                onDoneSharing = {
                    // Navigate to home screen and clear back stack
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onShareOptionClick = { option ->
                    // Handle share option click
                },
                onCopyLink = {
                    // Handle copy link
                }
            )
        }
        
        composable("my_pets") {
            MyPetsScreen(
                onBack = {
                    navController.popBackStack()
                },
                onPetClick = { petName ->
                    // Navigate to pet profile with pet name as argument
                    navController.navigate("pet_profile/$petName") {
                        launchSingleTop = true
                    }
                },
                onAddNewPet = {
                    navController.navigate("add_pet_profile") {
                        launchSingleTop = true
                    }
                }
            )
        }
        
        composable("pet_profile/{petName}") { backStackEntry ->
            val petName = backStackEntry.arguments?.getString("petName") ?: "Max"
            PetProfileScreen(
                petName = petName,
                breed = if (petName == "Max") "Golden Retriever" else "Siamese Cat",
                age = if (petName == "Max") "3 years" else "2 years",
                onBack = {
                    navController.popBackStack()
                },
                onVaccinationsClick = {
                    navController.navigate("vaccination_schedule") {
                        launchSingleTop = true
                    }
                },
                onMedicationsClick = {
                    navController.navigate("medication_reminders") {
                        launchSingleTop = true
                    }
                },
                onNutritionClick = {
                    navController.navigate("nutrition_meal_plan") {
                        launchSingleTop = true
                    }
                },
                onGroomingClick = {
                    navController.navigate("grooming_schedule") {
                        launchSingleTop = true
                    }
                },
                onViewMedicalRecords = {
                    navController.navigate("medical_records") {
                        launchSingleTop = true
                    }
                }
            )
        }
        
        composable("add_pet_profile") {
            AddPetProfileScreen(
                onBack = {
                    navController.popBackStack()
                },
                onImageClick = {
                    // Handle image click - could open camera or gallery
                },
                onCreateProfile = { petName ->
                    // Navigate to pet profile screen with the pet name
                    navController.navigate("pet_profile/$petName") {
                        // Pop back to my_pets screen, removing add_pet_profile from stack
                        popUpTo("my_pets") { inclusive = false }
                        launchSingleTop = true
                    }
                }
            )
        }
        
        composable("medical_records") {
            MedicalRecordsScreen(
                onBack = {
                    navController.popBackStack()
                },
                onDocumentClick = { documentTitle ->
                    // Handle document click
                },
                onDownloadClick = { documentTitle ->
                    // Handle download click
                },
                onUploadDocument = {
                    // Handle upload document click
                }
            )
        }
        
        composable("vaccination_schedule") {
            VaccinationScheduleScreen(
                onBack = {
                    navController.popBackStack()
                },
                onVaccinationClick = { vaccinationName ->
                    // Handle vaccination click
                },
                onAddVaccination = {
                    // Handle add vaccination click
                }
            )
        }
        
        composable("medication_reminders") {
            MedicationRemindersScreen(
                onBack = {
                    navController.popBackStack()
                },
                onMedicationClick = { medicationName ->
                    // Handle medication click
                },
                onAddMedication = {
                    // Handle add medication click
                }
            )
        }
        
        composable("nutrition_meal_plan") {
            NutritionMealPlanScreen(
                onBack = {
                    navController.popBackStack()
                },
                onMealClick = { mealName ->
                    // Handle meal click
                },
                onFoodClick = {
                    // Handle food click
                }
            )
        }
        
        composable("grooming_schedule") {
            GroomingScheduleScreen(
                onBack = {
                    navController.popBackStack()
                },
                onTaskClick = { taskName ->
                    // Handle task click
                },
                onBookAppointment = {
                    navController.navigate("book_grooming_service") {
                        launchSingleTop = true
                    }
                }
            )
        }
        
        composable("book_grooming_service") {
            BookGroomingServiceScreen(
                onBack = {
                    navController.popBackStack()
                },
                onServiceClick = { serviceName ->
                    // Navigate to service details with service name
                    navController.navigate("service_details/$serviceName") {
                        launchSingleTop = true
                    }
                }
            )
        }
        
        composable("service_details/{serviceName}") { backStackEntry ->
            val serviceName = backStackEntry.arguments?.getString("serviceName") ?: "Central Vet Clinic"
            ServiceDetailsScreen(
                serviceName = serviceName,
                rating = 4.8f,
                reviews = 247,
                location = "123 Main St, New York",
                hours = "Mon-Fri: 8AM-6PM",
                contact = "(555) 123-4567",
                onBack = {
                    navController.popBackStack()
                },
                onBookAppointment = {
                    navController.navigate("payment") {
                        launchSingleTop = true
                    }
                }
            )
        }
        
        composable("payment") {
            PaymentScreen(
                serviceName = "Vet Checkup",
                date = "Jan 25, 2025",
                time = "10:00 AM",
                total = "$75.00",
                cardNumber = ".... 4242",
                expiryDate = "12/25",
                onBack = {
                    navController.popBackStack()
                },
                onConfirmAndPay = {
                    // Navigate to home screen and clear back stack
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }
        
        composable("community") {
            CommunityScreen(
                onBack = {
                    navController.popBackStack()
                },
                onShareStory = {
                    navController.navigate("share_your_story") {
                        launchSingleTop = true
                    }
                },
                onPostClick = { author ->
                    // Handle post click
                },
                onLikeClick = { author ->
                    // Handle like click
                },
                onCommentClick = { author ->
                    // Handle comment click
                }
            )
        }
        
        composable("share_your_story") {
            ShareYourStoryScreen(
                onBack = {
                    navController.popBackStack()
                },
                onAddPhoto = {
                    // Handle add photo click
                },
                onPostToCommunity = {
                    // Navigate to home screen and clear back stack
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }
        
        composable("profile") {
            ProfileScreen(
                userName = "Sarah Martinez",
                userEmail = "sarah.m@email.com",
                petsCount = 3,
                postsCount = 12,
                helpedCount = 247,
                onBack = {
                    navController.popBackStack()
                },
                onEditProfile = {
                    navController.navigate("edit_profile") {
                        launchSingleTop = true
                    }
                },
                onMyPets = {
                    navController.navigate("my_pets") {
                        launchSingleTop = true
                    }
                },
                onSettings = {
                    navController.navigate("settings") {
                        launchSingleTop = true
                    }
                },
                onLogout = {
                    navController.navigate("logout") {
                        launchSingleTop = true
                    }
                }
            )
        }
        
        composable("edit_profile") {
            EditProfileScreen(
                name = "Sarah Martinez",
                email = "sarah.m@email.com",
                phone = "(555) 123-4567",
                onBack = {
                    navController.popBackStack()
                },
                onProfilePictureClick = {
                    // Handle profile picture click - could open camera or gallery
                },
                onSaveChanges = {
                    // Navigate to profile screen and clear back stack
                    navController.navigate("profile") {
                        popUpTo("profile") { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }
        
        composable("settings") {
            SettingsScreen(
                onBack = {
                    navController.popBackStack()
                },
                onLostPetAlertsToggle = { enabled ->
                    // Handle lost pet alerts toggle
                },
                onLocationServicesToggle = { enabled ->
                    // Handle location services toggle
                },
                onMessagesToggle = { enabled ->
                    // Handle messages toggle
                }
            )
        }
        
        composable("logout") {
            LogoutScreen(
                onBack = {
                    navController.popBackStack()
                },
                onYesLogout = {
                    // Navigate to login screen and clear back stack
                    navController.navigate("pet_owner_login") {
                        popUpTo("splash") { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onCancel = {
                    navController.popBackStack()
                }
            )
        }
        
        composable("view_side_by_side") {
            ViewSideBySideScreen(
                onBack = {
                    navController.popBackStack()
                },
                onConfirmMatch = {
                    navController.navigate("confirm_match")
                },
                onZoomOut = {
                    // Handle zoom out
                },
                onZoomIn = {
                    // Handle zoom in
                }
            )
        }
        
        composable("confirm_match") {
            ConfirmMatchScreen(
                onBack = {
                    navController.popBackStack()
                },
                onConfirm = {
                    navController.navigate("home") {
                        popUpTo("splash") { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onReviewAgain = {
                    navController.navigate("match_details") {
                        popUpTo("confirm_match") { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }
        
        composable("report_lost_pet") {
            ReportLostPetScreen(
                onBack = {
                    navController.popBackStack()
                },
                onStartReport = {
                    navController.navigate("upload_photos")
                }
            )
        }
        
        composable("upload_photos") {
            UploadPhotosScreen(
                onBack = {
                    navController.popBackStack()
                },
                onContinue = {
                    navController.navigate("pet_details")
                },
                onCameraClick = {
                    // Handle camera click
                },
                onGalleryClick = {
                    // Handle gallery click
                },
                onRemovePhoto = { index ->
                    // Handle remove photo
                }
            )
        }
        
        composable("pet_details") {
            PetDetailsScreen(
                onBack = {
                    navController.popBackStack()
                },
                onContinue = {
                    navController.navigate("identification")
                }
            )
        }
        
        composable("identification") {
            IdentificationScreen(
                onBack = {
                    navController.popBackStack()
                },
                onContinue = {
                    navController.navigate("last_seen_location")
                },
                onSkip = {
                    navController.navigate("last_seen_location")
                }
            )
        }
        
        composable("last_seen_location") {
            LastSeenLocationScreen(
                onBack = {
                    navController.popBackStack()
                },
                onSubmitReport = {
                    navController.navigate("case_tracking") {
                        popUpTo("splash") { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onUseCurrentLocation = {
                    // Handle use current location
                }
            )
        }
        
        composable("case_tracking") {
            CaseTrackingScreen(
                onBack = {
                    navController.navigate("home") {
                        popUpTo("splash") { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onViewMap = {
                    // Handle view map
                },
                onShare = {
                    // Handle share
                },
                onUpdates = {
                    navController.navigate("status_updates")
                },
                onPostUpdate = {
                    navController.navigate("status_updates")
                }
            )
        }
        
        composable("status_updates") {
            StatusUpdatesScreen(
                onBack = {
                    navController.popBackStack()
                },
                onPostUpdate = {
                    navController.navigate("home") {
                        popUpTo("splash") { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onAddPhoto = {
                    // Handle add photo
                },
                onAddLocation = {
                    // Handle add location
                }
            )
        }
        
        composable("notifications") {
            NotificationsScreen(
                onBack = {
                    navController.popBackStack()
                },
                onMarkAllRead = {
                    // Handle mark all as read
                },
                onNotificationClick = { notificationId ->
                    // Handle notification click - navigate based on type
                }
            )
        }
    }
}
