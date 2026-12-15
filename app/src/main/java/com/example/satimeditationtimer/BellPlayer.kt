package com.example.satimeditationtimer

import android.content.Context
import android.media.MediaPlayer

fun playBell(context: Context) {
    val player = MediaPlayer.create(
        context,
        R.raw.meditation_bell
    ) ?: return

    player.setOnCompletionListener {
        it.release()
    }

    player.start()
}