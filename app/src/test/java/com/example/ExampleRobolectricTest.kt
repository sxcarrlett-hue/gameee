package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.ui.QuizBattleViewModel
import com.example.ui.Screen
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun testAppName() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Quiz Battle 1vs1", appName)
  }

  @Test
  fun testLoginFlow() = runTest {
    val viewModel = QuizBattleViewModel(ApplicationProvider.getApplicationContext())

    // Initial Screen should be LOGIN
    assertEquals(Screen.LOGIN, viewModel.currentScreen.value)

    // Perform Login
    viewModel.login("Test Player", 3, false)

    // Check that profile is saved and screen transitioned to HOME
    val profile = viewModel.userProfile.value
    assertNotNull(profile)
    assertEquals("Test Player", profile!!.name)
    assertEquals(3, profile.avatarId)
    assertEquals(Screen.HOME, viewModel.currentScreen.value)
  }

  @Test
  fun testRoomCreationFlow() = runTest {
    val viewModel = QuizBattleViewModel(ApplicationProvider.getApplicationContext())

    // Login first
    viewModel.login("Room Creator", 1, false)

    // Create room
    viewModel.createRoom()

    // Assert screen switched to ROOM
    assertEquals(Screen.ROOM, viewModel.currentScreen.value)

    val room = viewModel.roomState.value
    assertNotNull(room)
    assertEquals("Room Creator", room!!.player1?.name)
    assertEquals(viewModel.userProfile.value?.id, room.creatorId)
    // Creator shouldn't be ready by default
    assertEquals(false, room.player1Ready)
  }

  @Test
  fun testToggleReadyFlow() = runTest {
    val viewModel = QuizBattleViewModel(ApplicationProvider.getApplicationContext())
    viewModel.login("Ready Gamer", 5, false)
    viewModel.createRoom()

    // Initially player 1 is NOT ready
    assertEquals(false, viewModel.roomState.value?.player1Ready)

    // Toggle ready
    viewModel.toggleReady()

    // Should now be READY
    assertEquals(true, viewModel.roomState.value?.player1Ready)
  }
}
