package com.example.matchgame.data

import com.example.matchgame.ui.MyCard

object CardDataSource {

    fun loadCards(): List<MyCard> {
        return listOf(
            MyCard(id = 1, word = "sun"),
            MyCard(id = 2, word = "sun"),

            MyCard(id = 3, word = "moon"),
            MyCard(id = 4, word = "moon"),

            MyCard(id = 5, word = "star"),
            MyCard(id = 6, word = "star"),

            MyCard(id = 7, word = "sky"),
            MyCard(id = 8, word = "sky"),

            MyCard(id = 9, word = "tree"),
            MyCard(id = 10, word = "tree"),

            MyCard(id = 11, word = "leaf"),
            MyCard(id = 12, word = "leaf"),

            MyCard(id = 13, word = "wave"),
            MyCard(id = 14, word = "wave"),

            MyCard(id = 15, word = "sand"),
            MyCard(id = 16, word = "sand")
        )
    }
}