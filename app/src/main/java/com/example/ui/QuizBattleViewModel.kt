package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.database.AppDatabase
import com.example.data.model.ActivityLogItem
import com.example.data.model.MatchHistoryItem
import com.example.data.model.QuizQuestion
import com.example.data.repository.QuizRepository
import com.example.ui.components.SoundEffects
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import kotlin.random.Random

enum class Screen {
    LOGIN,
    HOME,
    ROOM,
    PLAY,
    RESULTS
}

data class UserProfile(
    val id: String = "",
    val name: String = "",
    val avatarId: Int = 1 // 1 to 6
)

data class QuizRoom(
    val id: String = "",
    val creatorId: String = "",
    val player1: UserProfile? = null,
    val player2: UserProfile? = null,
    val player1Ready: Boolean = false,
    val player2Ready: Boolean = false,
    val category: String = "",
    val isGameStarted: Boolean = false
)

data class ActiveGame(
    val questions: List<QuizQuestion> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val playerAnswers: Map<Int, String> = emptyMap(), // index to option
    val playerScore: Int = 0,
    val playerElapsedTime: Long = 0L, // in seconds
    val isPlayerFinished: Boolean = false,

    // Opponent details
    val opponentCurrentIndex: Int = 0,
    val opponentScore: Int = 0,
    val opponentElapsedTime: Long = 0L,
    val opponentFinished: Boolean = false,

    // Presence
    val opponentPresence: String = "Online", // "Online", "Background", "Offline", "Left"
    val isOpponentConnected: Boolean = true,
    val disconnectTimeoutLeft: Int = 60, // 60s timeout for WO

    // Countdown and ticker notification
    val countdownLeft: Int = -1, // -1 means finished, > 0 active
    val notificationTicker: String? = null
)

data class LeaderboardEntry(
    val name: String,
    val avatarId: Int,
    val totalMatches: Int,
    val wins: Int,
    val winRate: Double,
    val isUser: Boolean = false
)

class QuizBattleViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: QuizRepository

    // Screen navigation state
    private val _currentScreen = MutableStateFlow(Screen.LOGIN)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    // Logged in user profile
    private val _userProfile = MutableStateFlow<UserProfile?>(null)
    val userProfile: StateFlow<UserProfile?> = _userProfile.asStateFlow()

    // Room details
    private val _roomState = MutableStateFlow<QuizRoom?>(null)
    val roomState: StateFlow<QuizRoom?> = _roomState.asStateFlow()

    // Active gameplay details
    private val _gameState = MutableStateFlow<ActiveGame?>(null)
    val gameState: StateFlow<ActiveGame?> = _gameState.asStateFlow()

    // Database flows
    val allMatches: StateFlow<List<MatchHistoryItem>>
    val allLogs: StateFlow<List<ActivityLogItem>>

    // Reconnection loading indicator
    private val _isReconnecting = MutableStateFlow(false)
    val isReconnecting: StateFlow<Boolean> = _isReconnecting.asStateFlow()

    // Active coroutine jobs for simulated opponent and gameplay timer
    private var opponentSimulationJob: Job? = null
    private var timerJob: Job? = null
    private var notificationTickerJob: Job? = null

    init {
        val database = AppDatabase.getDatabase(application)
        repository = QuizRepository(database.quizDao())

        // Collect DB records and expose to UI
        allMatches = repository.allMatches.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        allLogs = repository.allLogs.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        // Run database seeding
        viewModelScope.launch {
            repository.checkAndSeedDatabase()
            repository.insertLog("Sistem Dimulai", "Aplikasi Quiz Battle siap dimainkan.")
        }
    }

    // Leaderboard calculation
    val leaderboard: StateFlow<List<LeaderboardEntry>> = allMatches.map { matches ->
        val userWins = matches.count { it.hasil == "Menang" }
        val userMatches = matches.size
        val userWinRate = if (userMatches > 0) (userWins.toDouble() / userMatches * 100) else 0.0

        val list = mutableListOf(
            LeaderboardEntry("Siti Rahma", 2, 45, 38, 84.4),
            LeaderboardEntry("Budi Santoso", 3, 32, 24, 75.0),
            LeaderboardEntry("Dewi Lestari", 4, 28, 19, 67.8),
            LeaderboardEntry("Eko Prasetyo", 5, 50, 30, 60.0),
            LeaderboardEntry("Andi Wijaya", 1, 15, 8, 53.3)
        )

        // Add user profile if logged in
        _userProfile.value?.let { profile ->
            list.add(
                LeaderboardEntry(
                    name = profile.name + " (Anda)",
                    avatarId = profile.avatarId,
                    totalMatches = userMatches,
                    wins = userWins,
                    winRate = userWinRate,
                    isUser = true
                )
            )
        }

        // Sort by Wins first, then Win Rate, then Matches
        list.sortedWith(
            compareByDescending<LeaderboardEntry> { it.wins }
                .thenByDescending { it.winRate }
                .thenByDescending { it.totalMatches }
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // User Profile Actions
    fun login(name: String, avatarId: Int, isGoogle: Boolean) {
        val uniqueId = "QB-" + Random.nextInt(10000, 99999)
        val profile = UserProfile(id = uniqueId, name = name, avatarId = avatarId)
        _userProfile.value = profile
        _currentScreen.value = Screen.HOME

        viewModelScope.launch {
            val loginType = if (isGoogle) "Google" else "Tamu"
            repository.insertLog("Login Berhasil", "Pengguna ${profile.name} masuk sebagai $loginType. ID: ${profile.id}")
        }
    }

    fun logout() {
        val name = _userProfile.value?.name ?: "Pengguna"
        viewModelScope.launch {
            repository.insertLog("Logout", "$name keluar dari aplikasi.")
        }
        _userProfile.value = null
        _roomState.value = null
        _gameState.value = null
        _currentScreen.value = Screen.LOGIN
    }

    // Room Actions
    fun createRoom() {
        val profile = _userProfile.value ?: return
        val roomId = Random.nextInt(100000, 999999).toString()
        val room = QuizRoom(
            id = roomId,
            creatorId = profile.id,
            player1 = profile,
            player1Ready = false,
            player2 = null,
            player2Ready = false
        )
        _roomState.value = room
        _currentScreen.value = Screen.ROOM

        viewModelScope.launch {
            repository.insertLog("Buat Room", "Room $roomId berhasil dibuat oleh ${profile.name}.")
        }

        // Simulate opponent joining after a delay of 2.5 seconds
        simulateOpponentJoining()
    }

    fun joinRoom(roomId: String) {
        val profile = _userProfile.value ?: return
        if (roomId.isBlank()) return

        val room = QuizRoom(
            id = roomId,
            creatorId = "remote-creator",
            player1 = UserProfile("QB-99887", "Fajri", 3), // Remote host
            player1Ready = true,
            player2 = profile,
            player2Ready = false
        )
        _roomState.value = room
        _currentScreen.value = Screen.ROOM

        viewModelScope.launch {
            repository.insertLog("Gabung Room", "${profile.name} bergabung ke Room $roomId.")
        }
    }

    fun toggleReady() {
        val room = _roomState.value ?: return
        val profile = _userProfile.value ?: return

        val updatedRoom = if (room.creatorId == profile.id) {
            room.copy(player1Ready = !room.player1Ready)
        } else {
            room.copy(player2Ready = !room.player2Ready)
        }
        _roomState.value = updatedRoom

        val isReady = if (room.creatorId == profile.id) updatedRoom.player1Ready else updatedRoom.player2Ready
        viewModelScope.launch {
            repository.insertLog("Status Ready", "${profile.name} mengubah status menjadi: " + if (isReady) "READY" else "BELUM READY")
        }
    }

    private fun simulateOpponentJoining() {
        viewModelScope.launch {
            delay(2500)
            val currentRoom = _roomState.value ?: return@launch
            if (currentRoom.player2 == null) {
                val opponent = UserProfile("QB-88771", "Andi", 5)
                val updatedRoom = currentRoom.copy(player2 = opponent)
                _roomState.value = updatedRoom

                repository.insertLog("Lawan Bergabung", "${opponent.name} telah bergabung ke room ${currentRoom.id}.")

                // Simulate opponent typing and going ready after 1.5 seconds
                delay(1500)
                _roomState.value = _roomState.value?.copy(player2Ready = true)
                repository.insertLog("Lawan Ready", "${opponent.name} siap (READY).")
            }
        }
    }

    fun selectCategoryAndStart(category: String) {
        val room = _roomState.value ?: return
        _roomState.value = room.copy(category = category, isGameStarted = true)

        viewModelScope.launch {
            repository.insertLog("Mulai Pertandingan", "Kategori '$category' dipilih. Pertandingan dimulai.")
            startQuizMatch(category)
        }
    }

    // Active Quiz Match Management
    private suspend fun startQuizMatch(category: String) {
        // Fetch 30 random questions from repository
        val questions = repository.getRandomQuestions(category)
        if (questions.isEmpty()) {
            // Seeding safeguard fallback in case DB not populated yet
            repository.checkAndSeedDatabase()
        }
        val finalQuestions = repository.getRandomQuestions(category)

        // Initialize game state
        val initialGame = ActiveGame(
            questions = finalQuestions,
            currentQuestionIndex = 0,
            playerAnswers = emptyMap(),
            playerScore = 0,
            playerElapsedTime = 0,
            isPlayerFinished = false,
            opponentCurrentIndex = 0,
            opponentScore = 0,
            opponentElapsedTime = 0,
            opponentFinished = false,
            opponentPresence = "Online",
            isOpponentConnected = true,
            countdownLeft = 3, // Start with 3-second countdown
            notificationTicker = "Pertandingan akan dimulai dalam 3 detik..."
        )
        _gameState.value = initialGame
        _currentScreen.value = Screen.PLAY

        // Cancel existing simulation jobs
        opponentSimulationJob?.cancel()
        timerJob?.cancel()

        // Countdown timer flow
        viewModelScope.launch {
            for (i in 3 downTo 1) {
                _gameState.value = _gameState.value?.copy(
                    countdownLeft = i,
                    notificationTicker = "Pertandingan akan dimulai dalam $i detik..."
                )
                delay(1000)
            }
            _gameState.value = _gameState.value?.copy(
                countdownLeft = -1,
                notificationTicker = "PERTANDINGAN DIMULAI! Jawab secepat mungkin!"
            )
            repository.insertLog("Kuis Dimulai", "Kedua pemain mulai menjawab kuis.")

            // Start actual gameplay timer & opponent simulation
            startGameplayTimers()
        }
    }

    private fun startGameplayTimers() {
        // 1. Player timer (Ticks every second)
        timerJob = viewModelScope.launch {
            while (isActive) {
                delay(1000)
                _gameState.value = _gameState.value?.let { game ->
                    val nextPlayerTime = if (!game.isPlayerFinished) game.playerElapsedTime + 1 else game.playerElapsedTime
                    val nextOpponentTime = if (!game.opponentFinished) game.opponentElapsedTime + 1 else game.opponentElapsedTime

                    var updatedGame = game.copy(
                        playerElapsedTime = nextPlayerTime,
                        opponentElapsedTime = nextOpponentTime
                    )

                    // 60 seconds disconnection WO countdown if opponent disconnected
                    if (!game.isOpponentConnected && !game.opponentFinished) {
                        val nextTimeout = game.disconnectTimeoutLeft - 1
                        if (nextTimeout <= 0) {
                            // Opponent timed out! Forfeit victory (WO)
                            updatedGame = updatedGame.copy(
                                disconnectTimeoutLeft = 0,
                                opponentFinished = true,
                                opponentScore = 0 // opponent loses score
                            )
                            triggerWalkoverVictory()
                        } else {
                            updatedGame = updatedGame.copy(disconnectTimeoutLeft = nextTimeout)
                        }
                    }
                    updatedGame
                }
            }
        }

        // 2. Opponent Gameplay Simulation (Simulated real-time answers and presence changes)
        opponentSimulationJob = viewModelScope.launch {
            val opponentName = _roomState.value?.player2?.name ?: "Lawan"
            var opIndex = 0
            var opScore = 0

            while (opIndex < 30 && isActive) {
                // Determine sleep delay for opponent's answering speed (between 1.5 to 3.5 seconds)
                val delayTime = Random.nextLong(1500, 3500)
                delay(delayTime)

                val game = _gameState.value ?: break

                // If opponent is disconnected/offline or backgrounded, they do not answer questions!
                if (!game.isOpponentConnected || game.opponentPresence == "Background") {
                    continue
                }

                // Question answer outcome simulation (75% correct probability)
                val isCorrect = Random.nextInt(100) < 75
                if (isCorrect) {
                    opScore++
                }
                opIndex++

                _gameState.value = _gameState.value?.copy(
                    opponentCurrentIndex = opIndex,
                    opponentScore = opScore
                )

                // Opponent presence changes simulation (Triggered at specific question checkpoints)
                if (opIndex == 8) {
                    // Go to background (🟡)
                    setOpponentPresence("Background", "$opponentName berpindah ke aplikasi lain.")
                    // Stop answering for 7 seconds
                    delay(7000)
                    // Return online
                    setOpponentPresence("Online", "$opponentName kembali ke aplikasi.")
                } else if (opIndex == 15) {
                    // Go offline (🔴)
                    setOpponentPresence("Offline", "$opponentName kehilangan koneksi internet.")
                    // Stop answering for 8 seconds
                    delay(8000)
                    // Reconnect
                    setOpponentPresence("Online", "$opponentName kembali online (Koneksi pulih).")
                }
            }

            // Mark opponent finished
            _gameState.value = _gameState.value?.copy(opponentFinished = true)
            repository.insertLog("Lawan Selesai", "$opponentName telah selesai menjawab kuis.")

            checkMatchCompletion()
        }
    }

    private fun setOpponentPresence(presence: String, tickerMessage: String) {
        _gameState.value = _gameState.value?.copy(
            opponentPresence = presence,
            isOpponentConnected = presence == "Online" || presence == "Background",
            notificationTicker = tickerMessage
        )
        viewModelScope.launch {
            repository.insertLog("Presence Lawan", tickerMessage)
        }

        // Auto clear notification ticker after 4 seconds
        notificationTickerJob?.cancel()
        notificationTickerJob = viewModelScope.launch {
            delay(4000)
            _gameState.value = _gameState.value?.copy(notificationTicker = null)
        }
    }

    // Trigger walkover victory when opponent remains offline for 60 seconds
    private fun triggerWalkoverVictory() {
        opponentSimulationJob?.cancel()
        timerJob?.cancel()

        viewModelScope.launch {
            val opponentName = _roomState.value?.player2?.name ?: "Lawan"
            val category = _roomState.value?.category ?: "Umum"
            val score = _gameState.value?.playerScore ?: 0
            val elapsed = _gameState.value?.playerElapsedTime ?: 0

            repository.insertLog("Walkover (WO)", "$opponentName tidak kembali selama 60 detik. Anda menang WO!")

            val match = MatchHistoryItem(
                namaLawan = opponentName,
                kategori = category,
                skorPemain = score,
                skorLawan = 0,
                waktuPemain = elapsed,
                waktuLawan = 9999, // Max penalty time
                hasil = "Menang",
                tanggal = System.currentTimeMillis()
            )
            repository.insertMatch(match)
            _currentScreen.value = Screen.RESULTS
        }
    }

    // Test helper to instantly trigger opponent disconnection timeout test
    fun forceOpponentDisconnect() {
        val opponentName = _roomState.value?.player2?.name ?: "Lawan"
        setOpponentPresence("Offline", "$opponentName kehilangan koneksi internet (Simulasi Diskonek).")
        // Overwrite timeout to 10 seconds for easy UI verification
        _gameState.value = _gameState.value?.copy(disconnectTimeoutLeft = 10)
    }

    // Player gameplay actions
    fun submitAnswer(option: String) {
        val game = _gameState.value ?: return
        if (game.isPlayerFinished) return

        val currentIndex = game.currentQuestionIndex
        val question = game.questions[currentIndex]

        // Play Sound
        val isCorrect = option.uppercase() == question.jawaban_benar.uppercase()
        if (isCorrect) {
            SoundEffects.playCorrect()
        } else {
            SoundEffects.playIncorrect()
        }

        // Save answer and update score
        val updatedAnswers = game.playerAnswers.toMutableMap().apply {
            put(currentIndex, option)
        }
        val nextScore = if (isCorrect) game.playerScore + 1 else game.playerScore
        val nextIndex = currentIndex + 1
        val finished = nextIndex >= 30

        _gameState.value = game.copy(
            playerAnswers = updatedAnswers,
            playerScore = nextScore,
            currentQuestionIndex = if (!finished) nextIndex else currentIndex,
            isPlayerFinished = finished
        )

        if (finished) {
            viewModelScope.launch {
                repository.insertLog("Selesai Kuis", "Anda selesai menjawab seluruh 30 soal.")
                checkMatchCompletion()
            }
        }
    }

    private suspend fun checkMatchCompletion() {
        val game = _gameState.value ?: return
        if (game.isPlayerFinished && game.opponentFinished) {
            // Cancel timer jobs
            opponentSimulationJob?.cancel()
            timerJob?.cancel()

            // Determine winner
            val scoreDiff = game.playerScore - game.opponentScore
            val result = if (scoreDiff > 0) {
                "Menang"
            } else if (scoreDiff < 0) {
                "Kalah"
            } else {
                // If scores are tied, compare times
                val timeDiff = game.playerElapsedTime - game.opponentElapsedTime
                if (timeDiff < 0) {
                    "Menang" // Faster is better
                } else if (timeDiff > 0) {
                    "Kalah"
                } else {
                    "Seri"
                }
            }

            val opponentName = _roomState.value?.player2?.name ?: "Lawan"
            val category = _roomState.value?.category ?: "Umum"

            val match = MatchHistoryItem(
                namaLawan = opponentName,
                kategori = category,
                skorPemain = game.playerScore,
                skorLawan = game.opponentScore,
                waktuPemain = game.playerElapsedTime,
                waktuLawan = game.opponentElapsedTime,
                hasil = result,
                tanggal = System.currentTimeMillis()
            )

            repository.insertMatch(match)
            repository.insertLog("Hasil Pertandingan", "Selesai. Skor Anda: ${game.playerScore}, Skor Lawan: ${game.opponentScore}. Hasil: $result.")

            _currentScreen.value = Screen.RESULTS
        }
    }

    // Rematch flow within the same room
    fun requestRematch() {
        val room = _roomState.value ?: return
        // Reset player ready states in the room
        val updatedRoom = room.copy(
            player1Ready = true, // User requests rematch, ready immediately
            player2Ready = false,
            isGameStarted = false
        )
        _roomState.value = updatedRoom
        _currentScreen.value = Screen.ROOM

        viewModelScope.launch {
            repository.insertLog("Rematch Diminta", "Anda meminta tanding ulang (Rematch).")

            // Simulate opponent accepting rematch after 2 seconds
            delay(2000)
            _roomState.value = _roomState.value?.copy(player2Ready = true)
            repository.insertLog("Rematch Diterima", "${room.player2?.name} menyetujui rematch.")

            // Start countdown and match
            selectCategoryAndStart(room.category)
        }
    }

    // Exit Room
    fun exitRoom() {
        val room = _roomState.value
        val profile = _userProfile.value
        viewModelScope.launch {
            if (room != null && profile != null) {
                repository.insertLog("Keluar Room", "${profile.name} keluar dari Room ${room.id}.")
            }
        }
        _roomState.value = null
        _gameState.value = null
        _currentScreen.value = Screen.HOME
    }

    // Reconnection Simulation for User when app moves background <-> foreground
    fun onUserBackground() {
        viewModelScope.launch {
            repository.insertLog("Aktivitas Pemain", "Anda keluar dari aplikasi (Background).")
        }
    }

    fun onUserResume() {
        if (_currentScreen.value == Screen.PLAY && _gameState.value != null) {
            // Simulate reconnect process for the user
            _isReconnecting.value = true
            viewModelScope.launch {
                repository.insertLog("Aktivitas Pemain", "Anda kembali membuka aplikasi. Menghubungkan kembali...")
                delay(1200) // 1.2s reconnecting loader
                _isReconnecting.value = false
                repository.insertLog("Koneksi Pulih", "Koneksi berhasil dipulihkan. Melanjutkan kuis.")
            }
        }
    }

    // Clear and reset methods for settings/testing
    fun clearMatchHistory() {
        viewModelScope.launch {
            repository.clearHistory()
        }
    }

    fun clearAllLogs() {
        viewModelScope.launch {
            repository.clearLogs()
        }
    }
}
