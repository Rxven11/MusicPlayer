package com.example.musicplayer

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var mediaPlayer: MediaPlayer? = null
    private var currentSongIndex = 0

    private val songList = arrayOf(
        R.raw.free_crush_40
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        mediaPlayer = MediaPlayer.create(this, songList[currentSongIndex])
        mediaPlayer?.start()



        val pausePlayButton = findViewById<ImageButton>(R.id.pausePlay)
        val nextButton = findViewById<ImageButton>(R.id.next)
        val previousButton = findViewById<ImageButton>(R.id.previous)
        val repeatPlaylistButton = findViewById<ImageButton>(R.id.repeatPlaylist)
        val repeatOneButton = findViewById<ImageButton>(R.id.repeatOne)


        pausePlayButton.setOnClickListener {
            if (mediaPlayer?.isPlaying == true) {
                mediaPlayer?.pause()
                 println("Paused")
            } else {
                mediaPlayer?.start()
                println("Started")
            }
        }


        nextButton.setOnClickListener {
            playNextSong()
        }

        previousButton.setOnClickListener {
            playPreviousSong()
        }

        repeatPlaylistButton.setOnClickListener {
            mediaPlayer?.isLooping = true
        }

        repeatOneButton.setOnClickListener {
            mediaPlayer?.isLooping = false
        }
    

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets


        }
    }

    private fun playNextSong() {
        currentSongIndex = (currentSongIndex + 1) % songList.size
        changeSong()
    }

    private fun playPreviousSong() {
        // Move to previous song, loop to end if at the beginning
        currentSongIndex = if (currentSongIndex - 1 < 0) {
            songList.size - 1
        } else {
            currentSongIndex - 1
        }
        changeSong()
    }

    private fun changeSong() {
        // Release current MediaPlayer
        mediaPlayer?.release()

        // Create new MediaPlayer with the new song
        mediaPlayer = MediaPlayer.create(this, songList[currentSongIndex])

        // Start playing the new song
        mediaPlayer?.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}

