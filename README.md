# 📱 Emotion Detection App - Complete Documentation

> **Real-time Face & Text Emotion Detection Application**  
> Built with Kotlin, Jetpack Compose, CameraX, ML Kit, and Ktor Backend

---

## 📖 Table of Contents

1. [Overview](#-overview)
2. [Features](#-features)
3. [Tech Stack](#-tech-stack)
4. [Prerequisites](#-prerequisites)
5. [Installation & Setup](#-installation--setup)
6. [Backend Setup](#-backend-setup-important)
7. [Running the App](#-running-the-app)
8. [How to Use](#-how-to-use)
9. [Architecture](#-architecture)
10. [API Documentation](#-api-documentation)
---

## 🎯 Overview

**Emotion Detection App** is a complete Android application that:
- Detects emotions from **live camera feed** using facial recognition (Happy/Sad/Neutral)
- Analyzes **text messages** to determine sentiment (Positive/Negative/Neutral)
- Integrates with a **backend API** for text emotion analysis
- Follows **MVVM architecture** with clean code principles
- Uses modern Android development tools and libraries

This is a proof-of-concept demonstration application showcasing real-time emotion detection capabilities for both visual and textual input.

---

## ✨ Features

### 1. 📸 Face Emotion Detection (Camera Screen)
- **Real-time face detection** using Google ML Kit
- **CameraX integration** for smooth camera operations
- **Emotion Classification:**
    - 😊 **Happy** - Detected when user smiles
    - 😢 **Sad** - Detected when eyes are closed
    - 😐 **Neutral** - Default/normal expression
- **Confidence Score** displayed as percentage
- **Live updates** as facial expression changes
- **Works offline** (no internet connection required)

### 2. 💬 Text Emotion Analysis (Chat Screen)
- Clean text input interface
- **Backend API integration** for sentiment analysis
- **Emotion Detection:**
    - 🟢 **Positive** - Happy, excited, great words
    - 🔴 **Negative** - Sad, terrible, angry words
    - ⚪ **Neutral** - Normal/factual text
- **Real-time API calls** with loading states
- **Error handling** for network issues
- **Color-coded results** for better UX

### 3. 🎨 Modern UI/UX
- **100% Jetpack Compose** declarative UI
- **Material Design 3** components
- **Bottom Navigation** for easy screen switching
- **Clean and minimal** design aesthetic
- **Responsive layouts**

---

## 🛠️ Tech Stack

### Frontend (Android)
| Technology | Purpose |
|------------|---------|
| **Kotlin** | Primary programming language |
| **Jetpack Compose** | Modern declarative UI toolkit |
| **CameraX** | Camera operations and lifecycle management |
| **ML Kit Face Detection** | Face recognition and feature detection |
| **Retrofit** | RESTful API client |
| **Hilt/Dagger** | Dependency injection framework |
| **Kotlin Coroutines** | Asynchronous programming |
| **StateFlow/LiveData** | Reactive state management |
| **Navigation Component** | Type-safe screen navigation |
| **Accompanist** | Compose utilities and permissions |

### Backend
| Technology | Purpose |
|------------|---------|
| **Ktor** | Lightweight web server framework |
| **Kotlin** | Server-side programming |
| **Kotlinx Serialization** | JSON serialization/deserialization |
| **Netty** | High-performance HTTP server |
| **Logback** | Logging framework |

### Architecture Patterns
- **MVVM** (Model-View-ViewModel)
- **Repository Pattern**
- **Clean Architecture Principles**
- **Dependency Injection**
- **Single Source of Truth**

---

## 📋 Prerequisites

### Required Software

1. **Android Studio** (Latest version)
    - Download: https://developer.android.com/studio
    - Version: Hedgehog (2023.1.1) or newer recommended
    - Includes Android SDK and Build Tools

2. **JDK 17 or Higher**
    - Check version: `java -version`
    - Download: https://www.oracle.com/java/technologies/downloads/
    - Required for both Android and Backend development

3. **Android SDK**
    - Minimum API Level: 24 (Android 7.0)
    - Target API Level: 34 (Android 14)
    - Automatically installed with Android Studio

4. **Device for Testing**
    - **Android Emulator**: Create in AVD Manager
    - **Physical Android Device**: Enable Developer Options & USB Debugging
    - Recommended: Physical device for better camera testing

5. **Gradle** (Included with Android Studio)
    - Version 8.2 or higher
    - Wrapper included in project

### Optional Tools
- **Git** - For version control
- **Postman** - For API testing
- **IntelliJ IDEA** - Alternative IDE for backend development

---

## 🚀 Installation & Setup

### Step 1: Clone or Download the Project

**For Frontend(Android)**
```bash
# Using Git
git clone https://github.com/bhavishyamehta/EmotionDetection-App.git
cd EmotionDetection-App

# Or download ZIP file and extract
```

**For Backend(Ktor Server)**
```bash
# Using Git
git clone https://github.com/bhavishyamehta/EmotionDetection-Server.git
cd EmotionDetection-Server

# Or download ZIP file and extract
```

### Step 2: Open in Android Studio

1. Launch **Android Studio**
2. Click **File → Open**
3. Navigate to and select the `EmotionDetectionApp` folder
4. Click **OK**
5. Wait for **Gradle Sync** to complete
    - First-time sync takes 5-10 minutes (downloads dependencies)
    - Status shown in bottom toolbar

### Step 4: Sync Project

- Click **File → Sync Project with Gradle Files**
- Or click **Sync Now** button when prompted
- Wait for sync to complete without errors


---

## 🖥️ Backend Setup (IMPORTANT!)

### ⚠️ Critical Information: Backend is NOT Deployed

**IMPORTANT:** The backend server is **NOT deployed** to any cloud service. You must run it **locally** on your computer.

### Why is Backend Required?

- **Chat Screen** (Text Emotion Analysis) requires the backend API
- **Camera Screen** (Face Detection) works independently without backend
- Text message sentiment analysis is performed by the backend server
- Without backend, chat feature will show connection errors

### Running Backend Locally

#### Using IntelliJ IDEA / Android Studio

1. **Open** the `backend` folder in IntelliJ IDEA or Android Studio
2. **Navigate to:** `src/main/kotlin/com/emotiondetection/Application.kt`
3. **Right-click** on the file
4. **Select:** "Run ApplicationKt"
5. Server will start in the Run window

### Verify Backend is Running

**Browser Method:**
- Open browser and navigate to: `http://localhost:8080`
- Expected response: `"Emotion Detection API is running!"`

### Test Backend API

```bash
curl -X POST http://localhost:8080/analyze-text \
  -H "Content-Type: application/json" \
  -d '{"text": "I am so happy today!"}'
```

**Expected Response:**
```json
{
  "emotion": "Positive",
  "score": 0.75,
  "text": "I am so happy today!"
}
```

### Backend Server Details

- **Port:** 8080 (default)
- **Protocol:** HTTP (not HTTPS)
- **CORS:** Enabled for all origins
- **Authentication:** None (demo purposes)
- **Logging:** Enabled via Logback

---

## ▶️ Running the App

### Step 1: Start Backend Server First

**IMPORTANT:** Start the backend before running the Android app.

```bash
cd backend/
./gradlew run
```

Wait for confirmation message: `Application started in X seconds`

### Step 2: Run Android Application

#### Option A: Using Android Studio (Recommended)

1. **Connect Device or Start Emulator:**
    - Physical Device: Connect via USB, ensure USB Debugging is enabled
    - Emulator: Start from AVD Manager

2. **Select Target Device:**
    - Click device dropdown in toolbar
    - Select your device or emulator

3. **Run Application:**
    - Click green **Run** button (▶️) in toolbar
    - Or press `Shift + F10` (Windows/Linux) or `Control + R` (Mac)
    - App will build, install, and launch automatically

#### Option B: Build APK Manually

```bash
# Build debug APK
./gradlew assembleDebug

# APK location:
# app/build/outputs/apk/debug/app-debug.apk

# Install on connected device
adb install app/build/outputs/apk/debug/app-debug.apk

# Or install and launch
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell am start -n com.david.emotiondetection/.MainActivity
```

#### Option C: Build Release APK

```bash
# Build release APK (requires signing configuration)
./gradlew assembleRelease

# APK location:
# app/build/outputs/apk/release/app-release.apk
```

### Step 3: Grant Permissions

When the app launches for the first time:

1. **Camera Permission Dialog** will appear
2. Click **Allow** or **While using the app**
3. If denied, app will show permission request screen
4. Can also grant manually in: Settings → Apps → Emotion Detection → Permissions

---

## 📖 How to Use

### 🎥 Camera Screen (Face Emotion Detection)

**Initial Screen:** App launches directly to Camera Screen

**Steps:**

1. **Grant Camera Permission** when prompted
2. **Position your face** in front of the camera
3. **Observe real-time emotion detection:**
    - 😊 **Smile broadly** → Displays "Happy" with confidence %
    - 😢 **Close both eyes** → Displays "Sad" with confidence %
    - 😐 **Neutral expression** → Displays "Neutral" with confidence %
4. **View confidence score** updated in real-time
5. **Try different expressions** to see detection change

**Key Features:**
- **Instant detection** - No delay, real-time updates
- **Confidence percentage** - Shows detection accuracy
- **Works offline** - No internet connection required
- **Front camera** - Uses selfie camera by default

**Tips for Best Results:**
- Ensure **good lighting** (face should be well-lit)
- Keep face **centered** in camera view
- Avoid **extreme angles** or **partially covered face**
- **One face** at a time (detects first face only)

### 💬 Chat Screen (Text Emotion Analysis)

**Navigation:** Tap **Chat icon** in bottom navigation bar

**Steps:**

1. **Type a message** in the text input field
2. **Tap Send button** (enabled when text is entered)
3. **Wait for analysis** (shows "Analyzing..." state)
4. **View emotion result** below your message:
    - 🟢 **Green text** = Positive emotion
    - 🔴 **Red text** = Negative emotion
    - ⚪ **Gray text** = Neutral emotion
5. **Confidence percentage** displayed with emotion
6. **Send multiple messages** to see emotion history

**Sample Messages to Try:**

| Input Message | Expected Emotion | Confidence |
|---------------|------------------|------------|
| "I'm so happy and excited!" | Positive | 75-85% |
| "This is absolutely wonderful!" | Positive | 80-90% |
| "I love this amazing experience!" | Positive | 85-95% |
| "This is terrible and awful" | Negative | 80-90% |
| "I hate this horrible situation" | Negative | 85-95% |
| "I'm disappointed and upset" | Negative | 75-85% |
| "The meeting is scheduled for 3pm" | Neutral | 50% |
| "Please send the document" | Neutral | 50% |

**Important Requirements:**
- ⚠️ **Backend must be running** locally on port 8080
- ⚠️ **Internet connection** required
- ⚠️ **Correct BASE_URL** configured in RetrofitClient.kt
- ⚠️ **Same WiFi network** (for physical device)

**Error Handling:**
- If backend is not running: "Failed to connect" error message
- If network is unavailable: Network error message
- If API returns error: Error message with details

---

## 🏗️ Architecture

### MVVM (Model-View-ViewModel) Pattern

The app follows clean MVVM architecture with clear separation of concerns:

```
┌──────────────────────────────────────────────────┐
│           UI Layer (Jetpack Compose)              │
│                                                   │
│  ├── CameraScreen.kt    (View)                   │
│  └── ChatScreen.kt      (View)                   │
│                                                   │
│  Composables observe state and handle UI events  │
└────────────────┬─────────────────────────────────┘
                 │
                 │ observes State / calls Actions
                 ↓
┌──────────────────────────────────────────────────┐
│         ViewModel Layer (State Management)        │
│                                                   │
│  ├── CameraViewModel.kt  (State + Logic)         │
│  └── ChatViewModel.kt    (State + Logic)         │
│                                                   │
│  Holds UI state, handles business logic          │
└────────────────┬─────────────────────────────────┘
                 │
                 │ calls Repository methods
                 ↓
┌──────────────────────────────────────────────────┐
│      Repository Layer (Data Abstraction)          │
│                                                   │
│  └── EmotionRepository.kt                        │
│                                                   │
│  Single source of truth for data operations      │
└────────────────┬─────────────────────────────────┘
                 │
                 │ uses Data Sources
                 ↓
┌──────────────────────────────────────────────────┐
│           Data Sources (External APIs)            │
│                                                   │
│  ├── ML Kit Face Detection  (Camera data)        │
│  └── Retrofit API Client    (Backend API)        │
│                                                   │
│  External services and libraries                 │
└──────────────────────────────────────────────────┘
```

### Component Responsibilities

**UI Layer (View):**
- Displays UI using Jetpack Compose
- Observes ViewModel state
- Handles user interactions
- Triggers ViewModel actions
- **No business logic**

**ViewModel Layer:**
- Manages UI state (StateFlow/LiveData)
- Processes user actions
- Calls Repository methods
- Handles UI-related logic
- **Survives configuration changes**

**Repository Layer:**
- Single source of truth
- Abstracts data sources
- Implements business logic
- Handles data transformations
- **Provides clean API to ViewModels**

**Data Layer:**
- Network calls (Retrofit)
- ML Kit integration
- Data models
- API interfaces

### Data Flow Examples

**Camera Screen Data Flow:**
```
User's Face in Camera
    ↓
CameraX captures frame
    ↓
ML Kit Face Detection processes image
    ↓
Face object with probabilities (smiling, eyes open)
    ↓
EmotionRepository.analyzeFaceEmotion()
    ↓
Rule-based emotion classification
    ↓
CameraViewModel updates state
    ↓
CameraScreen observes state change
    ↓
UI displays emotion + confidence
```

**Chat Screen Data Flow:**
```
User types message and taps Send
    ↓
ChatScreen calls ViewModel.sendMessage()
    ↓
ChatViewModel adds message to state (loading)
    ↓
EmotionRepository.analyzeTextEmotion()
    ↓
Retrofit makes POST request to backend
    ↓
Backend analyzes text and returns emotion
    ↓
Repository returns EmotionResponse
    ↓
ViewModel updates message with emotion
    ↓
ChatScreen observes state change
    ↓
UI displays message with emotion result
```

---

## 📡 API Documentation

### Base URL Configuration

```
Development (Local):     http://localhost:8080
Android Emulator:        http://10.0.2.2:8080
Physical Device:         http://YOUR_COMPUTER_IP:8080
Production (if deployed): http://your-server.com:8080
```

### Endpoint: POST /analyze-text

Analyzes the sentiment of provided text and returns emotion classification.

**HTTP Method:** POST  
**Content-Type:** application/json  
**Authentication:** None (demo purposes)

#### Request

**URL:** `/analyze-text`

**Headers:**
```
Content-Type: application/json
```

**Body:**
```json
{
  "text": "I am feeling great today!"
}
```

**Request Parameters:**

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| `text` | String | Yes | The text message to analyze |

#### Response

**Success Response (200 OK):**

```json
{
  "emotion": "Positive",
  "score": 0.8,
  "text": "I am feeling great today!"
}
```

**Response Fields:**

| Field | Type | Range | Description |
|-------|------|-------|-------------|
| `emotion` | String | - | Emotion label: "Positive", "Neutral", or "Negative" |
| `score` | Double | 0.0 - 1.0 | Confidence score (0 = no confidence, 1 = full confidence) |
| `text` | String | - | The original input text (echoed back) |

#### Sample Responses

**Positive Emotion:**
```json
{
  "emotion": "Positive",
  "score": 0.85,
  "text": "I love this wonderful and amazing experience!"
}
```

**Negative Emotion:**
```json
{
  "emotion": "Negative",
  "score": 0.82,
  "text": "This is terrible and I hate everything about it"
}
```

**Neutral Emotion:**
```json
{
  "emotion": "Neutral",
  "score": 0.5,
  "text": "The meeting is scheduled for tomorrow at 3pm"
}
```

### Backend Algorithm Explanation

The backend uses a **keyword-based sentiment analysis** algorithm:

#### Algorithm Steps:

1. **Text Preprocessing:**
    - Convert text to lowercase
    - Preserve original text for response

2. **Keyword Matching:**
    - Count positive keywords in text
    - Count negative keywords in text

3. **Emotion Classification:**
   ```
   if (no keywords found):
       emotion = "Neutral", score = 0.5
   
   else if (positive keywords > negative keywords):
       emotion = "Positive"
       score = 0.6 + (positive_count / total_keywords) * 0.4
   
   else if (negative keywords > positive keywords):
       emotion = "Negative"
       score = 0.6 + (negative_count / total_keywords) * 0.4
   
   else:  // equal count
       emotion = "Neutral", score = 0.5
   ```

4. **Return Response:**
    - Emotion label
    - Calculated confidence score (0.0 - 1.0)
    - Original text

#### Keyword Lists

**Positive Keywords (22 words):**
```
happy, joy, love, excellent, great, amazing, wonderful,
fantastic, good, best, beautiful, awesome, perfect, nice,
enjoy, excited, glad, pleased, smile, laugh, fun, delighted
```

**Negative Keywords (23 words):**
```
sad, bad, terrible, awful, hate, angry, worst, horrible,
disappointed, upset, cry, pain, hurt, depressed, miserable,
unhappy, annoyed, frustrated, tired, sick, poor, fail
```

### API Testing

#### Using cURL:

```bash
# Test positive sentiment
curl -X POST http://localhost:8080/analyze-text \
  -H "Content-Type: application/json" \
  -d '{"text": "I am so happy and excited!"}'

# Test negative sentiment
curl -X POST http://localhost:8080/analyze-text \
  -H "Content-Type: application/json" \
  -d '{"text": "This is terrible and awful"}'

# Test neutral sentiment
curl -X POST http://localhost:8080/analyze-text \
  -H "Content-Type: application/json" \
  -d '{"text": "The document is on the table"}'
```

#### Using Postman:

1. Create a new POST request
2. Set URL: `http://localhost:8080/analyze-text`
3. Set Headers:
    - Key: `Content-Type`
    - Value: `application/json`
4. Set Body (raw, JSON):
   ```json
   {
     "text": "Your test message here"
   }
   ```
5. Click Send

---

## ⚠️ Limitations

### Face Emotion Detection Limitations

1. **Limited Emotion Range:**
    - Only detects 3 emotions: Happy, Sad, Neutral
    - Cannot detect: Anger, Surprise, Disgust, Fear
    - More complex emotions not supported

2. **Rule-Based Logic:**
    - Uses simple probability thresholds
    - Not a trained machine learning model
    - May misclassify edge cases
    - Threshold values are arbitrary (0.7 for smile, 0.3 for eyes)

3. **Single Face Detection:**
    - Processes only the first detected face
    - Multiple faces not supported
    - Group emotion detection not available

4. **Environmental Constraints:**
    - Requires good lighting conditions
    - Low light reduces accuracy
    - Extreme angles affect detection
    - Partial face coverage causes issues

5. **Technical Limitations:**
    - Front camera only
    - No back camera support
    - No face tracking across frames
    - No emotion history or trends

### Text Emotion Analysis Limitations

1. **Keyword-Based Approach:**
    - Simple word matching algorithm
    - No contextual understanding
    - Cannot understand complex sentences
    - Limited to predefined keyword lists

2. **No Advanced NLP:**
    - No semantic analysis
    - Cannot detect sarcasm or irony
    - No sentiment intensity gradations
    - Limited handling of negations

3. **Language Support:**
    - English only
    - No multilingual support
    - No language detection
    - Non-English text may give incorrect results

4. **Network Dependency:**
    - Requires internet connection
    - Backend must be running
    - No offline analysis
    - API call overhead

5. **Backend Limitations:**
    - Fixed keyword dictionary
    - No learning or adaptation
    - Simple scoring algorithm
    - No context window

### Backend Server Limitations

1. **Not Production-Ready:**
    - HTTP only (no HTTPS/SSL)
    - No authentication
    - No rate limiting
    - No request validation

2. **Local Deployment:**
    - Must run on local machine
    - Not deployed to cloud
    - No scalability
    - Single instance only

3. **No Data Persistence:**
    - No database
    - Messages not saved
    - No user accounts
    - No history tracking

4. **Basic Security:**
    - CORS allows all origins
    - No input sanitization
    - No API key requirement
    - Vulnerable to attacks

### General Application Limitations

1. **No User Management:**
    - No login/registration
    - No user profiles
    - No data sync across devices

2. **No Data Export:**
    - Cannot export emotion history
    - No CSV/PDF generation
    - No data visualization

3. **No Offline Mode:**
    - Chat requires internet
    - No local text analysis
    - Cannot queue messages

4. **UI/UX:**
    - Basic design
    - No customization options
    - No themes (light mode only)
    - Limited accessibility features

---

## 🤝 Contributing

Contributions are welcome! If you'd like to contribute:

### How to Contribute

1. **Fork the repository**
2. **Create a feature branch:**
   ```bash
   git checkout -b feature/YourFeatureName
   ```
3. **Make your changes**
4. **Test thoroughly**
5. **Commit your changes:**
   ```bash
   git commit -m "Add: Your feature description"
   ```
6. **Push to your fork:**
   ```bash
   git push origin feature/YourFeatureName
   ```
7. **Open a Pull Request**

### Contribution Guidelines

- Follow Kotlin coding conventions
- Maintain existing architecture patterns
- Add comments for complex logic
- Update README if adding new features
- Test on both emulator and physical device
- Ensure no breaking changes to existing features

---

## 📄 License

This project is for educational and demonstration purposes.

**License:** MIT License 

Feel free to use, modify, and distribute this project for learning purposes.

---

## 👨‍💻 Developer Information

**Project:** Emotion Detection App  
**Developer:** Bhavishya Mehta  
**Purpose:** Android Development Internship Assignment  
**Technologies:** Kotlin, Jetpack Compose, CameraX, ML Kit, Ktor


---
