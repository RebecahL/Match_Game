package com.example.matchgame.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.matchgame.data.CardDataSource
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class MyCard(
    val id: Int,
    val word: String,
    val isFlipped: Boolean = false,
    val isMatched: Boolean = false
)

data class GameState(
    val cards: List<MyCard> = emptyList(),
    val score: Int = 0,
    val card1: MyCard? = null,
    val isBusy: Boolean = false
)

class MatchViewModel : ViewModel() {

    private val _gameState = MutableStateFlow(
        GameState(
            cards = CardDataSource.loadCards().shuffled(),
            score = 0,
            card1 = null,
            isBusy = false
        )
    )

    val gameState: StateFlow<GameState> = _gameState.asStateFlow()

    fun onButtonClick(myCard: MyCard) {
        val currentState = _gameState.value

        if (currentState.isBusy || myCard.isMatched || myCard.isFlipped) {
            return
        }

        _gameState.value = processButtonClick(
            gameState = currentState,
            myCard = myCard,
            scope = viewModelScope,
            onUpdate = { updatedState ->
                _gameState.value = updatedState
            }
        )
    }

    fun resetGame() {
        _gameState.value = GameState(
            cards = CardDataSource.loadCards().shuffled(),
            score = 0,
            card1 = null,
            isBusy = false
        )
    }
}

fun processButtonClick(
    gameState: GameState,
    myCard: MyCard,
    scope: CoroutineScope,
    onUpdate: (GameState) -> Unit
): GameState {

    val clickedCard = gameState.cards.find { card ->
        card.id == myCard.id
    } ?: return gameState

    if (gameState.card1 == null) {
        val updatedCards = gameState.cards.map { card ->
            if (card.id == clickedCard.id) {
                card.copy(isFlipped = true)
            } else {
                card
            }
        }

        return gameState.copy(
            cards = updatedCards,
            card1 = clickedCard.copy(isFlipped = true)
        )
    }

    val card1 = gameState.card1
    val card2 = clickedCard

    val cardsWithBothUp = gameState.cards.map { card ->
        if (card.id == card2.id) {
            card.copy(isFlipped = true)
        } else {
            card
        }
    }

    val tmpState = gameState.copy(
        cards = cardsWithBothUp,
        isBusy = true
    )

    if (card1.word == card2.word) {
        val matchedCards = cardsWithBothUp.map { card ->
            if (card.id == card1.id || card.id == card2.id) {
                card.copy(
                    isFlipped = true,
                    isMatched = true
                )
            } else {
                card
            }
        }

        return tmpState.copy(
            cards = matchedCards,
            score = gameState.score + 2,
            card1 = null,
            isBusy = false
        )
    }

    scope.launch {
        delay(1000)

        val finalCards = cardsWithBothUp.map { card ->
            if (card.id == card1.id || card.id == card2.id) {
                card.copy(
                    isFlipped = false,
                    isMatched = false
                )
            } else {
                card
            }
        }

        val finalState = tmpState.copy(
            cards = finalCards,
            score = gameState.score - 1,
            card1 = null,
            isBusy = false
        )

        onUpdate(finalState)
    }

    return tmpState
}