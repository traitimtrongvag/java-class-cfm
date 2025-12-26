package com.android.support;

import android.content.Context;
import android.media.MediaPlayer;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
public class MusicManager {
    private Context context;
    private int currentSongIndex = -1;
    private boolean isPlaying;
    private MediaPlayer mediaPlayer;
    private List<String> songList;

    public MusicManager(Context context, String str) {
        this.context = context;
        this.songList = parseJson(str);
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.mediaPlayer = mediaPlayer;
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener(this) {
            private final MusicManager this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void onCompletion(MediaPlayer mediaPlayer2) {
                this.this$0.playNextSong();
            }
        });
    }

    private List<String> parseJson(String str) {
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            return arrayList;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public void addSong(String str) {
        this.songList.add(str);
    }

    public void playSong(int i) {
        if (i < 0 || i >= this.songList.size()) {
            return;
        }
        String str = this.songList.get(i);
        try {
            this.mediaPlayer.reset();
            if (!str.startsWith("http://") && !str.startsWith("https://")) {
                FileInputStream fileInputStream = new FileInputStream(new File(str));
                this.mediaPlayer.setDataSource(fileInputStream.getFD());
                fileInputStream.close();
                this.mediaPlayer.prepare();
                this.mediaPlayer.start();
                this.currentSongIndex = i;
                this.isPlaying = true;
            }
            this.mediaPlayer.setDataSource(str);
            this.mediaPlayer.prepare();
            this.mediaPlayer.start();
            this.currentSongIndex = i;
            this.isPlaying = true;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void pauseSong() {
        if (this.mediaPlayer.isPlaying()) {
            this.mediaPlayer.pause();
            this.isPlaying = false;
        }
    }

    public void playPausedSong() {
        if (!this.isPlaying && this.mediaPlayer.getCurrentPosition() > 0) {
            this.mediaPlayer.start();
            this.isPlaying = true;
            return;
        }
        pauseSong();
    }

    public void seekTo(int i) {
        this.mediaPlayer.seekTo(i);
    }

    public void stopSong() {
        if (this.mediaPlayer.isPlaying()) {
            this.mediaPlayer.stop();
        }
    }

    public void playNextSong() {
        int i = this.currentSongIndex + 1;
        if (i >= this.songList.size()) {
            i = 0;
        }
        playSong(i);
    }

    public void playPreviousSong() {
        int i = this.currentSongIndex - 1;
        if (i < 0) {
            i = this.songList.size() - 1;
        }
        playSong(i);
    }

    public void playRandomSong() {
        playSong(new Random().nextInt(this.songList.size()));
    }

    public String getCurrentSongUrl() {
        int i = this.currentSongIndex;
        if (i >= 0 && i < this.songList.size()) {
            return this.songList.get(this.currentSongIndex);
        }
        return null;
    }

    public int getCurrentPosition() {
        if (this.mediaPlayer.isPlaying()) {
            return this.mediaPlayer.getCurrentPosition();
        }
        return -1;
    }

    public int getCurrentSong() {
        return this.currentSongIndex;
    }

    public int getDuration() {
        if (this.mediaPlayer.isPlaying() || this.currentSongIndex >= 0) {
            return this.mediaPlayer.getDuration();
        }
        return -1;
    }

    public boolean isPlaying() {
        return this.mediaPlayer.isPlaying();
    }

    public List<String> getSongList() {
        return this.songList;
    }

    public void release() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.mediaPlayer = null;
        }
    }
}
